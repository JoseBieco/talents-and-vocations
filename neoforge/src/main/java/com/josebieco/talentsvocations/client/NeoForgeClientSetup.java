package com.josebieco.talentsvocations.client;

import com.josebieco.talentsvocations.effect.Talents;
import com.josebieco.talentsvocations.event.TickEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

/** Inicialização exclusiva do cliente; só é carregada no cliente físico. */
public final class NeoForgeClientSetup {

    private NeoForgeClientSetup() {}

    public static void init(IEventBus modBus) {
        modBus.addListener((RegisterKeyMappingsEvent event) -> event.register(KeyBindings.OPEN_TALENTS));
        NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> ClientHooks.clientTickPost());
        NeoForge.EVENT_BUS.addListener((PlayerTickEvent.Post event) -> {
            if (event.getEntity().level().isClientSide()) ClientHooks.playerTickPost(new TickEvent.PlayerTickEvent.Post(event.getEntity()));
        });
        NeoForge.EVENT_BUS.addListener((MovementInputUpdateEvent event) -> ClientEffects.onMovementInput(event.getEntity(), event.getInput()));
        NeoForge.EVENT_BUS.addListener((ViewportEvent.RenderFog event) ->
                ClientEffects.onRenderFog(event.getType(), event.getCamera().entity(), event.getFogData()));
        Talents.setClientView(ClientTalentState::data);
    }
}
