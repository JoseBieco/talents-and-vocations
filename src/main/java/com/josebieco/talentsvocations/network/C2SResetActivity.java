package com.josebieco.talentsvocations.network;

import com.josebieco.talentsvocations.server.TalentActions;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.event.network.CustomPayloadEvent;

/** Pedido do cliente: pagar níveis vanilla para zerar a barra (XP e escolhas) de uma atividade. */
public record C2SResetActivity(String activityId) {

    public static void encode(C2SResetActivity msg, FriendlyByteBuf buf) {
        buf.writeUtf(msg.activityId, C2SBuyNode.MAX_WIRE_LENGTH);
    }

    public static C2SResetActivity decode(FriendlyByteBuf buf) {
        return new C2SResetActivity(buf.readUtf(C2SBuyNode.MAX_WIRE_LENGTH));
    }

    public static void handle(C2SResetActivity msg, CustomPayloadEvent.Context ctx) {
        if (ctx.getSender() != null) TalentActions.resetActivity(ctx.getSender(), msg.activityId);
    }
}
