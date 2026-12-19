package com.josebieco.talentsvocations.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import com.josebieco.talentsvocations.client.ClientPacketHandlers;
import com.josebieco.talentsvocations.core.TalentNode;
import com.josebieco.talentsvocations.data.TalentNodeCodec;
import net.minecraft.network.FriendlyByteBuf;

import java.util.ArrayList;
import java.util.List;

/** Definições dos nós carregadas pelo servidor (login e /reload). */
public record S2CSyncDefinitions(List<TalentNode> nodes) implements CustomPacketPayload {

    public static final Type<S2CSyncDefinitions> TYPE = ModPackets.type("sync_definitions");
    public static final StreamCodec<FriendlyByteBuf, S2CSyncDefinitions> STREAM_CODEC = StreamCodec.ofMember(S2CSyncDefinitions::encode, S2CSyncDefinitions::decode);


    public static void encode(S2CSyncDefinitions msg, FriendlyByteBuf buf) {
        buf.writeVarInt(msg.nodes.size());
        for (TalentNode node : msg.nodes) buf.writeJsonWithCodec(TalentNodeCodec.CODEC, node);
    }

    public static S2CSyncDefinitions decode(FriendlyByteBuf buf) {
        int size = buf.readVarInt();
        List<TalentNode> nodes = new ArrayList<>(size);
        for (int i = 0; i < size; i++) nodes.add(buf.readLenientJsonWithCodec(TalentNodeCodec.CODEC));
        return new S2CSyncDefinitions(nodes);
    }

    public static void handle(S2CSyncDefinitions msg) {
        ClientPacketHandlers.syncDefinitions(msg);
    }

    @Override
    public Type<S2CSyncDefinitions> type() {
        return TYPE;
    }
}
