package com.josebieco.talentsvocations.event;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class PlayerEvent {
    private PlayerEvent() {}

    public static final class BreakSpeed {
        private final Player entity;
        private final BlockState state;
        private float newSpeed;

        public BreakSpeed(Player entity, BlockState state, float newSpeed) {
            this.entity = entity;
            this.state = state;
            this.newSpeed = newSpeed;
        }

        public Player getEntity() { return entity; }

        public BlockState getState() { return state; }

        public float getNewSpeed() { return newSpeed; }
        public void setNewSpeed(float newSpeed) { this.newSpeed = newSpeed; }
    }

    public static final class Clone {
        private final Player entity;
        private final Player original;

        public Clone(Player entity, Player original) {
            this.entity = entity;
            this.original = original;
        }

        public Player getEntity() { return entity; }

        public Player getOriginal() { return original; }
    }

    public static final class ItemCraftedEvent {
        private final Player entity;
        private final ItemStack crafting;

        public ItemCraftedEvent(Player entity, ItemStack crafting) {
            this.entity = entity;
            this.crafting = crafting;
        }

        public Player getEntity() { return entity; }

        public ItemStack getCrafting() { return crafting; }
    }

    public static final class ItemSmeltedEvent {
        private final Player entity;
        private final ItemStack smelting;

        public ItemSmeltedEvent(Player entity, ItemStack smelting) {
            this.entity = entity;
            this.smelting = smelting;
        }

        public Player getEntity() { return entity; }

        public ItemStack getSmelting() { return smelting; }
    }

    public static final class PlayerChangedDimensionEvent {
        private final Player entity;

        public PlayerChangedDimensionEvent(Player entity) {
            this.entity = entity;
        }

        public Player getEntity() { return entity; }
    }

    public static final class PlayerLoggedInEvent {
        private final Player entity;

        public PlayerLoggedInEvent(Player entity) {
            this.entity = entity;
        }

        public Player getEntity() { return entity; }
    }

    public static final class PlayerLoggedOutEvent {
        private final Player entity;

        public PlayerLoggedOutEvent(Player entity) {
            this.entity = entity;
        }

        public Player getEntity() { return entity; }
    }

    public static final class PlayerRespawnEvent {
        private final Player entity;
        private final boolean endConquered;

        public PlayerRespawnEvent(Player entity, boolean endConquered) {
            this.entity = entity;
            this.endConquered = endConquered;
        }

        public Player getEntity() { return entity; }

        public boolean isEndConquered() { return endConquered; }
    }
}
