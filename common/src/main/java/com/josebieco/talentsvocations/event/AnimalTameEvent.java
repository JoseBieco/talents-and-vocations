package com.josebieco.talentsvocations.event;

import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class AnimalTameEvent {
    private final Animal animal;
    private final Player tamer;

    public AnimalTameEvent(Animal animal, Player tamer) {
        this.animal = animal;
        this.tamer = tamer;
    }

    public Animal getAnimal() { return animal; }

    public Player getTamer() { return tamer; }
}
