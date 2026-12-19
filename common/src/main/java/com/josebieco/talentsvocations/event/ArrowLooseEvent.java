package com.josebieco.talentsvocations.event;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class ArrowLooseEvent {
    private final Player entity;
    private final ItemStack bow;
    private final Level level;

    public ArrowLooseEvent(Player entity, ItemStack bow, Level level) {
        this.entity = entity;
        this.bow = bow;
        this.level = level;
    }

    public Player getEntity() { return entity; }

    public ItemStack getBow() { return bow; }

    public Level getLevel() { return level; }
}
