package com.josebieco.talentsvocations.event;

import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class BabyEntitySpawnEvent {
    private final Mob parentA;
    private final Mob parentB;
    private final AgeableMob child;
    private final Player causedByPlayer;

    public BabyEntitySpawnEvent(Mob parentA, Mob parentB, AgeableMob child, Player causedByPlayer) {
        this.parentA = parentA;
        this.parentB = parentB;
        this.child = child;
        this.causedByPlayer = causedByPlayer;
    }

    public Mob getParentA() { return parentA; }

    public Mob getParentB() { return parentB; }

    public AgeableMob getChild() { return child; }

    public Player getCausedByPlayer() { return causedByPlayer; }
}
