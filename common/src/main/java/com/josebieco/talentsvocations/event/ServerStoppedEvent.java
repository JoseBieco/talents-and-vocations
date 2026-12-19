package com.josebieco.talentsvocations.event;

import net.minecraft.server.MinecraftServer;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class ServerStoppedEvent {
    private final MinecraftServer server;

    public ServerStoppedEvent(MinecraftServer server) {
        this.server = server;
    }

    public MinecraftServer getServer() { return server; }
}
