package com.josebieco.talentsvocations.client;

import com.josebieco.talentsvocations.effect.Talents;
import net.minecraftforge.client.event.MovementInputUpdateEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;

/** Inicialização exclusiva do cliente; só é carregada quando {@code FMLEnvironment.dist.isClient()}. */
public final class ClientSetup {

    private ClientSetup() {}

    public static void init() {
        RegisterKeyMappingsEvent.BUS.addListener(event -> event.register(KeyBindings.OPEN_TALENTS));
        TickEvent.ClientTickEvent.Post.BUS.addListener(event -> ClientHooks.clientTickPost());
        TickEvent.PlayerTickEvent.Post.BUS.addListener(event ->
                ClientHooks.playerTickPost(new com.josebieco.talentsvocations.event.TickEvent.PlayerTickEvent.Post(event.player())));
        MovementInputUpdateEvent.BUS.addListener(event -> ClientEffects.onMovementInput(event.getEntity(), event.getInput()));
        ViewportEvent.RenderFog.BUS.addListener(event -> {
            ClientEffects.onRenderFog(event.getType(), event.getCamera().entity(), event.getData());
        });
        Talents.setClientView(ClientTalentState::data);
    }
}
