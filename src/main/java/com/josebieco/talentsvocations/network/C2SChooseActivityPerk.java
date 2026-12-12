package com.josebieco.talentsvocations.network;

import com.josebieco.talentsvocations.server.TalentActions;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.event.network.CustomPayloadEvent;

/** Pedido do cliente: escolher a opção {@code option} do marco {@code milestone} da atividade. */
public record C2SChooseActivityPerk(String activityId, int milestone, int option) {

    public static void encode(C2SChooseActivityPerk msg, FriendlyByteBuf buf) {
        buf.writeUtf(msg.activityId, C2SBuyNode.MAX_WIRE_LENGTH);
        buf.writeVarInt(msg.milestone);
        buf.writeVarInt(msg.option);
    }

    public static C2SChooseActivityPerk decode(FriendlyByteBuf buf) {
        return new C2SChooseActivityPerk(buf.readUtf(C2SBuyNode.MAX_WIRE_LENGTH), buf.readVarInt(), buf.readVarInt());
    }

    public static void handle(C2SChooseActivityPerk msg, CustomPayloadEvent.Context ctx) {
        if (ctx.getSender() != null) TalentActions.chooseActivityPerk(ctx.getSender(), msg.activityId, msg.milestone, msg.option);
    }
}
