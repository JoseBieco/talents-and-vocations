package com.josebieco.talentsvocations.event;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class EnchantmentLevelSetEvent {
    private final Level level;
    private final int enchantRow;
    private final int power;
    private final ItemStack item;
    private final int originalLevel;
    private int enchantLevel;

    public EnchantmentLevelSetEvent(Level level, int enchantRow, int power, ItemStack item, int originalLevel, int enchantLevel) {
        this.level = level;
        this.enchantRow = enchantRow;
        this.power = power;
        this.item = item;
        this.originalLevel = originalLevel;
        this.enchantLevel = enchantLevel;
    }

    public Level getLevel() { return level; }

    public int getEnchantRow() { return enchantRow; }

    public int getPower() { return power; }

    public ItemStack getItem() { return item; }

    public int getOriginalLevel() { return originalLevel; }

    public int getEnchantLevel() { return enchantLevel; }
    public void setEnchantLevel(int enchantLevel) { this.enchantLevel = enchantLevel; }
}
