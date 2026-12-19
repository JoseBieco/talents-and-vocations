package com.josebieco.talentsvocations.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerPlayer;
import com.josebieco.talentsvocations.server.TalentActions;
import net.minecraft.network.FriendlyByteBuf;

/** Pedido do cliente: converter XP em 1 PT, ou em todos os PT possíveis ({@code all}). */
public record C2SConvertXp(boolean all) implements CustomPacketPayload {

    public static final Type<C2SConvertXp> TYPE = ModPackets.type("convert_xp");
    public static final StreamCodec<FriendlyByteBuf, C2SConvertXp> STREAM_CODEC = StreamCodec.ofMember(C2SConvertXp::encode, C2SConvertXp::decode);


    public static void encode(C2SConvertXp msg, FriendlyByteBuf buf) {
        buf.writeBoolean(msg.all);
    }

    public static C2SConvertXp decode(FriendlyByteBuf buf) {
        return new C2SConvertXp(buf.readBoolean());
    }

    public static void handle(C2SConvertXp msg, ServerPlayer sender) {
        TalentActions.convertXp(sender, msg.all);
    }

    @Override
    public Type<C2SConvertXp> type() {
        return TYPE;
    }
}
