package com.josebieco.talentsvocations.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerPlayer;
import com.josebieco.talentsvocations.core.ClassSlot;
import com.josebieco.talentsvocations.server.TalentActions;
import net.minecraft.network.FriendlyByteBuf;

/** Pedido do cliente: escolher ou trocar a classe de um espaço (principal ou secundário). */
public record C2SChangeClass(ClassSlot slot, String classId) implements CustomPacketPayload {

    public static final Type<C2SChangeClass> TYPE = ModPackets.type("change_class");
    public static final StreamCodec<FriendlyByteBuf, C2SChangeClass> STREAM_CODEC = StreamCodec.ofMember(C2SChangeClass::encode, C2SChangeClass::decode);


    public static void encode(C2SChangeClass msg, FriendlyByteBuf buf) {
        buf.writeEnum(msg.slot);
        buf.writeUtf(msg.classId, C2SBuyNode.MAX_WIRE_LENGTH);
    }

    public static C2SChangeClass decode(FriendlyByteBuf buf) {
        ClassSlot slot = buf.readEnum(ClassSlot.class);
        return new C2SChangeClass(slot, buf.readUtf(C2SBuyNode.MAX_WIRE_LENGTH));
    }

    public static void handle(C2SChangeClass msg, ServerPlayer sender) {
        TalentActions.changeClass(sender, msg.slot, msg.classId);
    }

    @Override
    public Type<C2SChangeClass> type() {
        return TYPE;
    }
}
