package com.josebieco.talentsvocations.event;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class PlayerInteractEvent {
    private PlayerInteractEvent() {}

    public static final class EntityInteractSpecific {
        private final Player entity;
        private final InteractionHand hand;
        private final Entity target;

        public EntityInteractSpecific(Player entity, InteractionHand hand, Entity target) {
            this.entity = entity;
            this.hand = hand;
            this.target = target;
        }

        public Player getEntity() { return entity; }

        public InteractionHand getHand() { return hand; }

        public Entity getTarget() { return target; }
    }

    public static final class RightClickBlock {
        private final Player entity;
        private final InteractionHand hand;
        private final BlockPos pos;
        private final ItemStack itemStack;

        public RightClickBlock(Player entity, InteractionHand hand, BlockPos pos, ItemStack itemStack) {
            this.entity = entity;
            this.hand = hand;
            this.pos = pos;
            this.itemStack = itemStack;
        }

        public Player getEntity() { return entity; }

        public InteractionHand getHand() { return hand; }

        public BlockPos getPos() { return pos; }

        public ItemStack getItemStack() { return itemStack; }
    }
}
