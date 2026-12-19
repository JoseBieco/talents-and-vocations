package com.josebieco.talentsvocations.event;

import net.minecraft.world.entity.LivingEntity;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class ShieldBlockEvent {
    private final LivingEntity entity;
    private final float blockedDamage;

    public ShieldBlockEvent(LivingEntity entity, float blockedDamage) {
        this.entity = entity;
        this.blockedDamage = blockedDamage;
    }

    public LivingEntity getEntity() { return entity; }

    public float getBlockedDamage() { return blockedDamage; }
}
