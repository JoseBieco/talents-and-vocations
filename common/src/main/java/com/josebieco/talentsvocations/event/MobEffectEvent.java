package com.josebieco.talentsvocations.event;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class MobEffectEvent {
    private MobEffectEvent() {}

    public static final class Added {
        private final LivingEntity entity;
        private final MobEffectInstance effectInstance;

        public Added(LivingEntity entity, MobEffectInstance effectInstance) {
            this.entity = entity;
            this.effectInstance = effectInstance;
        }

        public LivingEntity getEntity() { return entity; }

        public MobEffectInstance getEffectInstance() { return effectInstance; }
    }
}
