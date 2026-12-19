package com.josebieco.talentsvocations;

import com.josebieco.talentsvocations.client.NeoForgeClientSetup;
import com.josebieco.talentsvocations.data.TalentDataLoader;
import com.josebieco.talentsvocations.effect.loot.TalentLootModifier;
import com.josebieco.talentsvocations.network.ModPackets;
import com.josebieco.talentsvocations.platform.NeoForgePlatform;
import com.josebieco.talentsvocations.server.DebugCommands;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@Mod(TalentsVocations.MODID)
public final class TalentsVocationsNeoForge {

    public TalentsVocationsNeoForge(IEventBus modBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.LOCAL, NeoForgeConfig.SPEC);
        NeoForgeConfig.bind();
        TalentsVocations.init();
        NeoForgePlatform.ATTACHMENTS.register(modBus);
        TalentLootModifier.SERIALIZERS.register(modBus);
        modBus.addListener(TalentsVocationsNeoForge::registerPayloads);
        NeoForge.EVENT_BUS.addListener((AddServerReloadListenersEvent event) -> event.addListener(
                Identifier.fromNamespaceAndPath(TalentsVocations.MODID, "talents"), new TalentDataLoader()));
        if (!FMLEnvironment.isProduction()) {
            NeoForge.EVENT_BUS.addListener((RegisterCommandsEvent event) -> DebugCommands.register(event.getDispatcher()));
        }
        if (FMLEnvironment.getDist().isClient()) NeoForgeClientSetup.init(modBus);
    }

    private static void registerPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("4");
        for (ModPackets.ToServer<?> p : ModPackets.TO_SERVER) toServer(registrar, p);
        for (ModPackets.ToClient<?> p : ModPackets.TO_CLIENT) toClient(registrar, p);
    }

    private static <T extends CustomPacketPayload> void toServer(PayloadRegistrar registrar, ModPackets.ToServer<T> p) {
        registrar.playToServer(p.type(), codec(p.codec()), (msg, ctx) -> p.handler().accept(msg, (ServerPlayer) ctx.player()));
    }

    private static <T extends CustomPacketPayload> void toClient(PayloadRegistrar registrar, ModPackets.ToClient<T> p) {
        registrar.playToClient(p.type(), codec(p.codec()), (msg, ctx) -> p.handler().accept(msg));
    }

    @SuppressWarnings("unchecked")
    private static <T> StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, T> codec(StreamCodec<FriendlyByteBuf, T> codec) {
        return (StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, T>) (StreamCodec<?, T>) codec;
    }
}
