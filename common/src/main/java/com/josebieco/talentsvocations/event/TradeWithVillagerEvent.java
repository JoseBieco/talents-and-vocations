package com.josebieco.talentsvocations.event;

import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.trading.MerchantOffer;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class TradeWithVillagerEvent {
    private final Player entity;
    private final MerchantOffer merchantOffer;
    private final AbstractVillager abstractVillager;

    public TradeWithVillagerEvent(Player entity, MerchantOffer merchantOffer, AbstractVillager abstractVillager) {
        this.entity = entity;
        this.merchantOffer = merchantOffer;
        this.abstractVillager = abstractVillager;
    }

    public Player getEntity() { return entity; }

    public MerchantOffer getMerchantOffer() { return merchantOffer; }

    public AbstractVillager getAbstractVillager() { return abstractVillager; }
}
