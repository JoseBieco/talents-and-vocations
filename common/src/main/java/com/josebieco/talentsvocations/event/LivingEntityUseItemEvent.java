package com.josebieco.talentsvocations.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class LivingEntityUseItemEvent {
    private LivingEntityUseItemEvent() {}

    public static final class Start {
        private final LivingEntity entity;
        private final ItemStack item;
        private int duration;

        public Start(LivingEntity entity, ItemStack item, int duration) {
            this.entity = entity;
            this.item = item;
            this.duration = duration;
        }

        public LivingEntity getEntity() { return entity; }

        public ItemStack getItem() { return item; }

        public int getDuration() { return duration; }
        public void setDuration(int duration) { this.duration = duration; }
    }

    public static final class Tick {
        private final LivingEntity entity;
        private final ItemStack item;
        private int duration;

        public Tick(LivingEntity entity, ItemStack item, int duration) {
            this.entity = entity;
            this.item = item;
            this.duration = duration;
        }

        public LivingEntity getEntity() { return entity; }

        public ItemStack getItem() { return item; }

        public int getDuration() { return duration; }
        public void setDuration(int duration) { this.duration = duration; }
    }

    public static final class Finish {
        private final LivingEntity entity;
        private final ItemStack item;

        public Finish(LivingEntity entity, ItemStack item) {
            this.entity = entity;
            this.item = item;
        }

        public LivingEntity getEntity() { return entity; }

        public ItemStack getItem() { return item; }
    }
}
