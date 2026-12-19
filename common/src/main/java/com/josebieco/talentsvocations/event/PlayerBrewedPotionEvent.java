package com.josebieco.talentsvocations.event;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class PlayerBrewedPotionEvent {
    private final Player entity;
    private final ItemStack stack;

    public PlayerBrewedPotionEvent(Player entity, ItemStack stack) {
        this.entity = entity;
        this.stack = stack;
    }

    public Player getEntity() { return entity; }

    public ItemStack getStack() { return stack; }
}
