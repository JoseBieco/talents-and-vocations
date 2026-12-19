package com.josebieco.talentsvocations.event;

import net.minecraft.world.entity.LivingEntity;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class LivingKnockBackEvent {
    private final LivingEntity entity;
    private float strength;

    public LivingKnockBackEvent(LivingEntity entity, float strength) {
        this.entity = entity;
        this.strength = strength;
    }

    public LivingEntity getEntity() { return entity; }

    public float getStrength() { return strength; }
    public void setStrength(float strength) { this.strength = strength; }
}
