package com.josebieco.talentsvocations.platform;

import com.josebieco.talentsvocations.event.LivingHurtEvent;
import com.josebieco.talentsvocations.event.ModEvents;
import com.josebieco.talentsvocations.event.TickEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.function.Consumer;

/** Estado e ajudantes compartilhados pelos mixins do Fabric (classes de mixin não podem ser referenciadas de fora). */
public final class FabricHooks {

    private FabricHooks() {}

    /** Preenchido pelo cliente: o mesmo PlayerTickEvent.Post que o Forge entrega ao ClientHooks. */
    public static Consumer<TickEvent.PlayerTickEvent.Post> clientPlayerTick = event -> {};

    /** LivingHurtEvent no início de actuallyHurt, como o Forge. Devolve o novo dano, ou -1 se cancelado. */
    public static float hurt(LivingEntity entity, DamageSource source, float amount) {
        LivingHurtEvent event = new LivingHurtEvent(entity, source, amount);
        return ModEvents.post(event) ? -1 : event.getAmount();
    }

    // ---- drops da morte: o Forge junta os ItemEntity de dropAllDeathLoot num LivingDropsEvent

    private static final Deque<List<ItemEntity>> DROPS = new ArrayDeque<>();

    public static void startDrops() {
        DROPS.push(new ArrayList<>());
    }

    public static void captureDrop(ItemEntity item) {
        List<ItemEntity> drops = DROPS.peek();
        if (drops != null) drops.add(item);
    }

    public static List<ItemEntity> endDrops() {
        return DROPS.pop();
    }

    // ---- XP do bloco quebrado: o Forge põe esse XP no BreakEvent, aqui vem de Block.popExperience

    public static ServerPlayer breaker;
    public static BlockState brokenState;
}
