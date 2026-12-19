package com.josebieco.talentsvocations.event;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class BonemealEvent {
    private final Player entity;
    private final Level level;
    private final BlockPos pos;
    private final BlockState block;
    private final ItemStack stack;

    public BonemealEvent(Player entity, Level level, BlockPos pos, BlockState block, ItemStack stack) {
        this.entity = entity;
        this.level = level;
        this.pos = pos;
        this.block = block;
        this.stack = stack;
    }

    public Player getEntity() { return entity; }

    public Level getLevel() { return level; }

    public BlockPos getPos() { return pos; }

    public BlockState getBlock() { return block; }

    public ItemStack getStack() { return stack; }
}
