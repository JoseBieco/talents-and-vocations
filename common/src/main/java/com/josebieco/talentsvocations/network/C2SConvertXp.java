package com.josebieco.talentsvocations.network;

import net.minecraft.server.level.ServerPlayer;
import com.josebieco.talentsvocations.server.TalentActions;
import net.minecraft.network.FriendlyByteBuf;

/** Pedido do cliente: converter XP em 1 PT, ou em todos os PT possíveis ({@code all}). */
public record C2SConvertXp(boolean all) {

    public static void encode(C2SConvertXp msg, FriendlyByteBuf buf) {
        buf.writeBoolean(msg.all);
    }

    public static C2SConvertXp decode(FriendlyByteBuf buf) {
        return new C2SConvertXp(buf.readBoolean());
    }

    public static void handle(C2SConvertXp msg, ServerPlayer sender) {
        TalentActions.convertXp(sender, msg.all);
    }
}
