package com.josebieco.talentsvocations.network;

import com.josebieco.talentsvocations.TalentsVocations;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.SimpleChannel;

public final class ForgeNetwork {

    public static final SimpleChannel CHANNEL = ChannelBuilder
            .named(Identifier.fromNamespaceAndPath(TalentsVocations.MODID, "main"))
            .networkProtocolVersion(4)
            .simpleChannel();

    private ForgeNetwork() {}

    public static void register() {
        CHANNEL.messageBuilder(C2SConvertXp.class, NetworkDirection.PLAY_TO_SERVER)
                .encoder(C2SConvertXp::encode).decoder(C2SConvertXp::decode)
                .consumerMainThread((msg, ctx) -> { if (ctx.getSender() != null) C2SConvertXp.handle(msg, ctx.getSender()); }).add();
        CHANNEL.messageBuilder(C2SBuyNode.class, NetworkDirection.PLAY_TO_SERVER)
                .encoder(C2SBuyNode::encode).decoder(C2SBuyNode::decode)
                .consumerMainThread((msg, ctx) -> { if (ctx.getSender() != null) C2SBuyNode.handle(msg, ctx.getSender()); }).add();
        CHANNEL.messageBuilder(C2SChangeClass.class, NetworkDirection.PLAY_TO_SERVER)
                .encoder(C2SChangeClass::encode).decoder(C2SChangeClass::decode)
                .consumerMainThread((msg, ctx) -> { if (ctx.getSender() != null) C2SChangeClass.handle(msg, ctx.getSender()); }).add();
        CHANNEL.messageBuilder(C2SChooseActivityPerk.class, NetworkDirection.PLAY_TO_SERVER)
                .encoder(C2SChooseActivityPerk::encode).decoder(C2SChooseActivityPerk::decode)
                .consumerMainThread((msg, ctx) -> { if (ctx.getSender() != null) C2SChooseActivityPerk.handle(msg, ctx.getSender()); }).add();
        CHANNEL.messageBuilder(C2SResetActivity.class, NetworkDirection.PLAY_TO_SERVER)
                .encoder(C2SResetActivity::encode).decoder(C2SResetActivity::decode)
                .consumerMainThread((msg, ctx) -> { if (ctx.getSender() != null) C2SResetActivity.handle(msg, ctx.getSender()); }).add();
        CHANNEL.messageBuilder(S2CSyncPlayer.class, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(S2CSyncPlayer::encode).decoder(S2CSyncPlayer::decode)
                .consumerMainThread((msg, ctx) -> S2CSyncPlayer.handle(msg)).add();
        CHANNEL.messageBuilder(S2CSyncDefinitions.class, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(S2CSyncDefinitions::encode).decoder(S2CSyncDefinitions::decode)
                .consumerMainThread((msg, ctx) -> S2CSyncDefinitions.handle(msg)).add();
        CHANNEL.messageBuilder(S2CProspectorHighlight.class, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(S2CProspectorHighlight::encode).decoder(S2CProspectorHighlight::decode)
                .consumerMainThread((msg, ctx) -> S2CProspectorHighlight.handle(msg)).add();
        CHANNEL.messageBuilder(S2CEnchantInsight.class, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(S2CEnchantInsight::encode).decoder(S2CEnchantInsight::decode)
                .consumerMainThread((msg, ctx) -> S2CEnchantInsight.handle(msg)).add();
        CHANNEL.build();
    }

    public static void sendTo(ServerPlayer player, Object message) {
        CHANNEL.send(message, PacketDistributor.PLAYER.with(player));
    }

    public static void sendToServer(Object message) {
        CHANNEL.send(message, PacketDistributor.SERVER.noArg());
    }
}
