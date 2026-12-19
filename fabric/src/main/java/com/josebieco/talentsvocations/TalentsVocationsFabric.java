package com.josebieco.talentsvocations;

import com.josebieco.talentsvocations.data.TalentDataLoader;
import com.josebieco.talentsvocations.effect.loot.LootHooks;
import com.josebieco.talentsvocations.event.AttackEntityEvent;
import com.josebieco.talentsvocations.event.BlockEvent;
import com.josebieco.talentsvocations.event.EntityJoinLevelEvent;
import com.josebieco.talentsvocations.event.LivingAttackEvent;
import com.josebieco.talentsvocations.event.LivingDamageEvent;
import com.josebieco.talentsvocations.event.LivingDeathEvent;
import com.josebieco.talentsvocations.event.MobEffectEvent;
import com.josebieco.talentsvocations.event.ModEvents;
import com.josebieco.talentsvocations.event.OnDatapackSyncEvent;
import com.josebieco.talentsvocations.event.PlayerEvent;
import com.josebieco.talentsvocations.event.PlayerInteractEvent;
import com.josebieco.talentsvocations.event.Result;
import com.josebieco.talentsvocations.event.ServerStoppedEvent;
import com.josebieco.talentsvocations.event.TickEvent;
import com.josebieco.talentsvocations.network.ModPackets;
import com.josebieco.talentsvocations.server.DebugCommands;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityLevelChangeEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.entity.event.v1.effect.ServerMobEffectEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.EntityLoadData;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;

import java.util.List;

/**
 * Entrada do Fabric. Os eventos que a Fabric API oferece são traduzidos aqui para os eventos comuns ({@link ModEvents});
 * os demais vêm dos mixins de {@code mixin.fabric}.
 */
public final class TalentsVocationsFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        FabricConfig.load();
        TalentsVocations.init();
        registerPayloads();
        ResourceLoader.get(PackType.SERVER_DATA).registerReloadListener(
                Identifier.fromNamespaceAndPath(TalentsVocations.MODID, "talents"), new TalentDataLoader());
        if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
            CommandRegistrationCallback.EVENT.register((dispatcher, context, selection) -> DebugCommands.register(dispatcher));
        }
        // Mesma ordem dos JSONs do Forge (global_loot_modifiers.json): a enum segue essa lista.
        LootTableEvents.MODIFY_DROPS.register((table, context, drops) -> {
            ObjectArrayList<ItemStack> loot = new ObjectArrayList<>(drops);
            for (LootHooks.Kind kind : LootHooks.Kind.values()) loot = LootHooks.apply(kind, loot, context);
            drops.clear();
            drops.addAll(loot);
        });
        registerEvents();
    }

    private static void registerEvents() {
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) ->
                !ModEvents.post(new LivingAttackEvent(entity, source, amount)));
        ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, source, base, taken, blocked) -> {
            if (taken > 0) ModEvents.post(new LivingDamageEvent(entity, source, taken));
        });
        ServerLivingEntityEvents.ALLOW_DEATH.register((entity, source, amount) ->
                !ModEvents.post(new LivingDeathEvent(entity, source)));
        ServerEntityEvents.ENTITY_LOAD.register((entity, level) ->
                ModEvents.post(new EntityJoinLevelEvent(entity, level, ((EntityLoadData) entity).isLoadedFromDisk())));
        ServerMobEffectEvents.AFTER_ADD.register((effect, entity, context) -> ModEvents.post(new MobEffectEvent.Added(entity, effect)));

        AttackEntityCallback.EVENT.register((player, level, hand, entity, hit) -> {
            ModEvents.post(new AttackEntityEvent(player, entity));
            return InteractionResult.PASS;
        });
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            ModEvents.post(new PlayerInteractEvent.RightClickBlock(player, hand, hit.getBlockPos(), player.getItemInHand(hand)));
            return InteractionResult.PASS;
        });
        // Chamado uma vez sem hit (interact) e, se houver, outra com hit (interactAt): usa só a primeira.
        UseEntityCallback.EVENT.register((player, level, hand, entity, hit) -> {
            if (hit == null) ModEvents.post(new PlayerInteractEvent.EntityInteractSpecific(player, hand, entity));
            return InteractionResult.PASS;
        });
        PlayerBlockBreakEvents.BEFORE.register((level, player, pos, state, blockEntity) -> {
            ModEvents.post(new BlockEvent.BreakEvent(level, pos, state, player, 0, Result.DEFAULT));
            return true;
        });

        ServerPlayerEvents.COPY_FROM.register((oldPlayer, newPlayer, alive) -> ModEvents.post(new PlayerEvent.Clone(newPlayer, oldPlayer)));
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) ->
                ModEvents.post(new PlayerEvent.PlayerRespawnEvent(newPlayer, alive)));
        ServerPlayerEvents.JOIN.register(player -> ModEvents.post(new PlayerEvent.PlayerLoggedInEvent(player)));
        ServerPlayerEvents.LEAVE.register(player -> ModEvents.post(new PlayerEvent.PlayerLoggedOutEvent(player)));
        ServerEntityLevelChangeEvents.AFTER_PLAYER_CHANGE_LEVEL.register((player, from, to) ->
                ModEvents.post(new PlayerEvent.PlayerChangedDimensionEvent(player)));
        // joined = false é um /reload: o Forge manda player null nesse caso.
        ServerLifecycleEvents.SYNC_DATA_PACK_CONTENTS.register((player, joined) ->
                ModEvents.post(new OnDatapackSyncEvent(List.of(player), joined ? player : null)));
        ServerTickEvents.END_SERVER_TICK.register(server -> ModEvents.post(new TickEvent.ServerTickEvent.Post(server)));
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> ModEvents.post(new ServerStoppedEvent(server)));
    }

    private static void registerPayloads() {
        for (ModPackets.ToServer<?> p : ModPackets.TO_SERVER) toServer(p);
        for (ModPackets.ToClient<?> p : ModPackets.TO_CLIENT) toClient(p);
    }

    private static <T extends CustomPacketPayload> void toClient(ModPackets.ToClient<T> p) {
        PayloadTypeRegistry.clientboundPlay().register(p.type(), p.codec());
    }

    private static <T extends CustomPacketPayload> void toServer(ModPackets.ToServer<T> p) {
        PayloadTypeRegistry.serverboundPlay().register(p.type(), p.codec());
        ServerPlayNetworking.registerGlobalReceiver(p.type(), (msg, ctx) -> p.handler().accept(msg, ctx.player()));
    }

}
