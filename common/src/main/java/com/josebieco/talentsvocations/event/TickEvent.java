package com.josebieco.talentsvocations.event;

import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.player.Player;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class TickEvent {
    private TickEvent() {}

    public static final class PlayerTickEvent {
        private PlayerTickEvent() {}

        public static final class Pre {
            private final Player player;

            public Pre(Player player) {
                this.player = player;
            }

            public Player player() { return player; }
        }

        public static final class Post {
            private final Player player;

            public Post(Player player) {
                this.player = player;
            }

            public Player player() { return player; }
        }
    }

    public static final class ServerTickEvent {
        private ServerTickEvent() {}

        public static final class Post {
            private final MinecraftServer server;

            public Post(MinecraftServer server) {
                this.server = server;
            }

            public MinecraftServer server() { return server; }
        }
    }
}
