package com.josebieco.talentsvocations.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerPlayer;
import com.josebieco.talentsvocations.server.TalentActions;
import net.minecraft.network.FriendlyByteBuf;

/** Pedido do cliente: pagar níveis vanilla para zerar a barra (XP e escolhas) de uma atividade. */
public record C2SResetActivity(String activityId) implements CustomPacketPayload {

    public static final Type<C2SResetActivity> TYPE = ModPackets.type("reset_activity");
    public static final StreamCodec<FriendlyByteBuf, C2SResetActivity> STREAM_CODEC = StreamCodec.ofMember(C2SResetActivity::encode, C2SResetActivity::decode);


    public static void encode(C2SResetActivity msg, FriendlyByteBuf buf) {
        buf.writeUtf(msg.activityId, C2SBuyNode.MAX_WIRE_LENGTH);
    }

    public static C2SResetActivity decode(FriendlyByteBuf buf) {
        return new C2SResetActivity(buf.readUtf(C2SBuyNode.MAX_WIRE_LENGTH));
    }

    public static void handle(C2SResetActivity msg, ServerPlayer sender) {
        TalentActions.resetActivity(sender, msg.activityId);
    }

    @Override
    public Type<C2SResetActivity> type() {
        return TYPE;
    }
}
