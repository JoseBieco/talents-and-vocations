package com.josebieco.talentsvocations.event;

import java.util.Collection;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class LivingDropsEvent {
    private final LivingEntity entity;
    private final DamageSource source;
    private final Collection<ItemEntity> drops;

    public LivingDropsEvent(LivingEntity entity, DamageSource source, Collection<ItemEntity> drops) {
        this.entity = entity;
        this.source = source;
        this.drops = drops;
    }

    public LivingEntity getEntity() { return entity; }

    public DamageSource getSource() { return source; }

    public Collection<ItemEntity> getDrops() { return drops; }
}
