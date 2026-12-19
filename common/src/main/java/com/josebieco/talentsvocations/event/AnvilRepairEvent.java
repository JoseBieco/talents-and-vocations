package com.josebieco.talentsvocations.event;

import net.minecraft.world.entity.player.Player;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class AnvilRepairEvent {
    private final Player entity;
    private float breakChance;

    public AnvilRepairEvent(Player entity, float breakChance) {
        this.entity = entity;
        this.breakChance = breakChance;
    }

    public Player getEntity() { return entity; }

    public float getBreakChance() { return breakChance; }
    public void setBreakChance(float breakChance) { this.breakChance = breakChance; }
}
