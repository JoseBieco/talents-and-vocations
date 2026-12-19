package com.josebieco.talentsvocations.network;

import com.josebieco.talentsvocations.TalentsVocations;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/** Todos os pacotes do mod, para os loaders que registram payloads (NeoForge e Fabric). O Forge usa o próprio canal. */
public final class ModPackets {

    /** Pacote do cliente para o servidor; o handler roda na thread do servidor. */
    public record ToServer<T extends CustomPacketPayload>(CustomPacketPayload.Type<T> type, StreamCodec<FriendlyByteBuf, T> codec,
                                                         BiConsumer<T, ServerPlayer> handler) {}

    /** Pacote do servidor para o cliente; o handler roda na thread do cliente. */
    public record ToClient<T extends CustomPacketPayload>(CustomPacketPayload.Type<T> type, StreamCodec<FriendlyByteBuf, T> codec,
                                                         Consumer<T> handler) {}

    public static final List<ToServer<?>> TO_SERVER = List.of(
            new ToServer<>(C2SConvertXp.TYPE, C2SConvertXp.STREAM_CODEC, C2SConvertXp::handle),
            new ToServer<>(C2SBuyNode.TYPE, C2SBuyNode.STREAM_CODEC, C2SBuyNode::handle),
            new ToServer<>(C2SChangeClass.TYPE, C2SChangeClass.STREAM_CODEC, C2SChangeClass::handle),
            new ToServer<>(C2SChooseActivityPerk.TYPE, C2SChooseActivityPerk.STREAM_CODEC, C2SChooseActivityPerk::handle),
            new ToServer<>(C2SResetActivity.TYPE, C2SResetActivity.STREAM_CODEC, C2SResetActivity::handle));

    public static final List<ToClient<?>> TO_CLIENT = List.of(
            new ToClient<>(S2CSyncPlayer.TYPE, S2CSyncPlayer.STREAM_CODEC, S2CSyncPlayer::handle),
            new ToClient<>(S2CSyncDefinitions.TYPE, S2CSyncDefinitions.STREAM_CODEC, S2CSyncDefinitions::handle),
            new ToClient<>(S2CProspectorHighlight.TYPE, S2CProspectorHighlight.STREAM_CODEC, S2CProspectorHighlight::handle),
            new ToClient<>(S2CEnchantInsight.TYPE, S2CEnchantInsight.STREAM_CODEC, S2CEnchantInsight::handle));

    private ModPackets() {}

    static <T extends CustomPacketPayload> CustomPacketPayload.Type<T> type(String path) {
        return new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath(TalentsVocations.MODID, path));
    }
}
