package com.josebieco.talentsvocations.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerPlayer;
import com.josebieco.talentsvocations.server.TalentActions;
import net.minecraft.network.FriendlyByteBuf;

/** Pedido do cliente: escolher a opção {@code option} do marco {@code milestone} da atividade. */
public record C2SChooseActivityPerk(String activityId, int milestone, int option) implements CustomPacketPayload {

    public static final Type<C2SChooseActivityPerk> TYPE = ModPackets.type("choose_activity_perk");
    public static final StreamCodec<FriendlyByteBuf, C2SChooseActivityPerk> STREAM_CODEC = StreamCodec.ofMember(C2SChooseActivityPerk::encode, C2SChooseActivityPerk::decode);


    public static void encode(C2SChooseActivityPerk msg, FriendlyByteBuf buf) {
        buf.writeUtf(msg.activityId, C2SBuyNode.MAX_WIRE_LENGTH);
        buf.writeVarInt(msg.milestone);
        buf.writeVarInt(msg.option);
    }

    public static C2SChooseActivityPerk decode(FriendlyByteBuf buf) {
        return new C2SChooseActivityPerk(buf.readUtf(C2SBuyNode.MAX_WIRE_LENGTH), buf.readVarInt(), buf.readVarInt());
    }

    public static void handle(C2SChooseActivityPerk msg, ServerPlayer sender) {
        TalentActions.chooseActivityPerk(sender, msg.activityId, msg.milestone, msg.option);
    }

    @Override
    public Type<C2SChooseActivityPerk> type() {
        return TYPE;
    }
}
