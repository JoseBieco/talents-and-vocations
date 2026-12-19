package com.josebieco.talentsvocations.event;

import java.util.List;
import net.minecraft.server.level.ServerPlayer;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class OnDatapackSyncEvent {
    private final List<ServerPlayer> players;
    private final ServerPlayer player;

    public OnDatapackSyncEvent(List<ServerPlayer> players, ServerPlayer player) {
        this.players = players;
        this.player = player;
    }

    public List<ServerPlayer> getPlayers() { return players; }

    public ServerPlayer getPlayer() { return player; }
}
