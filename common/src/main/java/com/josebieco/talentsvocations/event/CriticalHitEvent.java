package com.josebieco.talentsvocations.event;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class CriticalHitEvent {
    private final Player entity;
    private final Entity target;
    private float damageModifier;
    private final boolean vanillaCritical;

    public CriticalHitEvent(Player entity, Entity target, float damageModifier, boolean vanillaCritical) {
        this.entity = entity;
        this.target = target;
        this.damageModifier = damageModifier;
        this.vanillaCritical = vanillaCritical;
    }

    public Player getEntity() { return entity; }

    public Entity getTarget() { return target; }

    public float getDamageModifier() { return damageModifier; }
    public void setDamageModifier(float damageModifier) { this.damageModifier = damageModifier; }

    public boolean isVanillaCritical() { return vanillaCritical; }
}
