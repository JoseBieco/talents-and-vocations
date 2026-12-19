package com.josebieco.talentsvocations.event;

import java.util.List;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class ItemFishedEvent {
    private final Player entity;
    private final List<ItemStack> drops;

    public ItemFishedEvent(Player entity, List<ItemStack> drops) {
        this.entity = entity;
        this.drops = drops;
    }

    public Player getEntity() { return entity; }

    public List<ItemStack> getDrops() { return drops; }
}
