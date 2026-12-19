package com.josebieco.talentsvocations.event;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class EntityJoinLevelEvent {
    private final Entity entity;
    private final Level level;
    private final boolean loadedFromDisk;

    public EntityJoinLevelEvent(Entity entity, Level level, boolean loadedFromDisk) {
        this.entity = entity;
        this.level = level;
        this.loadedFromDisk = loadedFromDisk;
    }

    public Entity getEntity() { return entity; }

    public Level getLevel() { return level; }

    public boolean loadedFromDisk() { return loadedFromDisk; }
}
