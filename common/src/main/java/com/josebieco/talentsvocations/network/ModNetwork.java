package com.josebieco.talentsvocations.network;

import com.josebieco.talentsvocations.platform.Platform;
import net.minecraft.server.level.ServerPlayer;

/** Envio de pacotes pelo canal do loader. */
public final class ModNetwork {

    private ModNetwork() {}

    public static void sendTo(ServerPlayer player, Object message) {
        Platform.INSTANCE.sendToPlayer(player, message);
    }

    public static void sendToServer(Object message) {
        Platform.INSTANCE.sendToServer(message);
    }
}
