package com.josebieco.talentsvocations.client;

import com.josebieco.talentsvocations.event.TickEvent;

/** Ganchos do cliente que cada loader chama a partir dos seus eventos de tick. */
public final class ClientHooks {

    private ClientHooks() {}

    /** Fim de cada tick do cliente. */
    public static void clientTickPost() {
        KeyBindings.onClientTick();
        ClientEffects.onQuickHandsTick();
        OreHighlights.tick();
        EnchantInsightClient.tick();
    }

    /** Fim do tick de cada jogador no mundo do cliente. */
    public static void playerTickPost(TickEvent.PlayerTickEvent.Post event) {
        ClientEffects.onPlayerTick(event);
        ClientEffects.onScaffoldTick(event);
    }
}
