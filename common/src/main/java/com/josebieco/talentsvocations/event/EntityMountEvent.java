package com.josebieco.talentsvocations.event;

import net.minecraft.world.entity.Entity;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class EntityMountEvent {
    private final Entity entityMounting;
    private final Entity entityBeingMounted;
    private final boolean mounting;

    public EntityMountEvent(Entity entityMounting, Entity entityBeingMounted, boolean mounting) {
        this.entityMounting = entityMounting;
        this.entityBeingMounted = entityBeingMounted;
        this.mounting = mounting;
    }

    public Entity getEntityMounting() { return entityMounting; }

    public Entity getEntityBeingMounted() { return entityBeingMounted; }

    public boolean isMounting() { return mounting; }
}
