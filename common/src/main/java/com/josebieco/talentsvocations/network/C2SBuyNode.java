package com.josebieco.talentsvocations.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerPlayer;
import com.josebieco.talentsvocations.server.TalentActions;
import net.minecraft.network.FriendlyByteBuf;

/** Pedido do cliente: comprar 1 nível do nó. */
public record C2SBuyNode(String nodeId) implements CustomPacketPayload {

    public static final Type<C2SBuyNode> TYPE = ModPackets.type("buy_node");
    public static final StreamCodec<FriendlyByteBuf, C2SBuyNode> STREAM_CODEC = StreamCodec.ofMember(C2SBuyNode::encode, C2SBuyNode::decode);


    /** Limite de leitura do buffer; o limite lógico (64) é checado em TalentActions. */
    static final int MAX_WIRE_LENGTH = 256;

    public static void encode(C2SBuyNode msg, FriendlyByteBuf buf) {
        buf.writeUtf(msg.nodeId, MAX_WIRE_LENGTH);
    }

    public static C2SBuyNode decode(FriendlyByteBuf buf) {
        return new C2SBuyNode(buf.readUtf(MAX_WIRE_LENGTH));
    }

    public static void handle(C2SBuyNode msg, ServerPlayer sender) {
        TalentActions.buyNode(sender, msg.nodeId);
    }

    @Override
    public Type<C2SBuyNode> type() {
        return TYPE;
    }
}
