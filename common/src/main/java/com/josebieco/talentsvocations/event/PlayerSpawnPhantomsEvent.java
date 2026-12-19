package com.josebieco.talentsvocations.event;

import net.minecraft.world.entity.player.Player;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class PlayerSpawnPhantomsEvent {
    private final Player entity;
    private Result result;

    public PlayerSpawnPhantomsEvent(Player entity, Result result) {
        this.entity = entity;
        this.result = result;
    }

    public Player getEntity() { return entity; }

    public Result getResult() { return result; }
    public void setResult(Result result) { this.result = result; }
}
