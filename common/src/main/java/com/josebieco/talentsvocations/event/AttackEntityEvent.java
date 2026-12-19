package com.josebieco.talentsvocations.event;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class AttackEntityEvent {
    private final Player entity;
    private final Entity target;

    public AttackEntityEvent(Player entity, Entity target) {
        this.entity = entity;
        this.target = target;
    }

    public Player getEntity() { return entity; }

    public Entity getTarget() { return target; }
}
