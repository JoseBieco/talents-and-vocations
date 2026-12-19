package com.josebieco.talentsvocations.event;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class LivingDamageEvent {
    private final LivingEntity entity;
    private final DamageSource source;
    private final float amount;

    public LivingDamageEvent(LivingEntity entity, DamageSource source, float amount) {
        this.entity = entity;
        this.source = source;
        this.amount = amount;
    }

    public LivingEntity getEntity() { return entity; }

    public DamageSource getSource() { return source; }

    public float getAmount() { return amount; }
}
