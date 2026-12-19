package com.josebieco.talentsvocations.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import com.josebieco.talentsvocations.client.ClientPacketHandlers;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;

/** Estado completo do PlayerSkillData do jogador, enviado pelo servidor. */
public record S2CSyncPlayer(CompoundTag data) implements CustomPacketPayload {

    public static final Type<S2CSyncPlayer> TYPE = ModPackets.type("sync_player");
    public static final StreamCodec<FriendlyByteBuf, S2CSyncPlayer> STREAM_CODEC = StreamCodec.ofMember(S2CSyncPlayer::encode, S2CSyncPlayer::decode);


    /** Sub-tag com EconomySettings; ignorada por PlayerSkillData.deserializeNBT. */
    public static final String SETTINGS_KEY = "Settings";

    public static void encode(S2CSyncPlayer msg, FriendlyByteBuf buf) {
        buf.writeNbt(msg.data);
    }

    public static S2CSyncPlayer decode(FriendlyByteBuf buf) {
        CompoundTag tag = buf.readNbt();
        return new S2CSyncPlayer(tag == null ? new CompoundTag() : tag);
    }

    public static void handle(S2CSyncPlayer msg) {
        ClientPacketHandlers.syncPlayer(msg);
    }

    @Override
    public Type<S2CSyncPlayer> type() {
        return TYPE;
    }
}
