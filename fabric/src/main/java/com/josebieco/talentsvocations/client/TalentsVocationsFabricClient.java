package com.josebieco.talentsvocations.client;

import com.josebieco.talentsvocations.effect.Talents;
import com.josebieco.talentsvocations.platform.FabricHooks;
import com.josebieco.talentsvocations.network.ModPackets;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public final class TalentsVocationsFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        for (ModPackets.ToClient<?> p : ModPackets.TO_CLIENT) register(p);
        KeyMappingHelper.registerKeyMapping(KeyBindings.OPEN_TALENTS);
        ClientTickEvents.END_CLIENT_TICK.register(minecraft -> ClientHooks.clientTickPost());
        FabricHooks.clientPlayerTick = ClientHooks::playerTickPost;
        Talents.setClientView(ClientTalentState::data);
    }

    private static <T extends CustomPacketPayload> void register(ModPackets.ToClient<T> p) {
        ClientPlayNetworking.registerGlobalReceiver(p.type(), (msg, ctx) -> p.handler().accept(msg));
    }
}
