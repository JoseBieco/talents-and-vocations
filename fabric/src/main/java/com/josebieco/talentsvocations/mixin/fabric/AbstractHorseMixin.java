package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.event.AnimalTameEvent;
import com.josebieco.talentsvocations.event.ModEvents;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractHorse.class)
public abstract class AbstractHorseMixin {

    @ModifyReturnValue(method = "tameWithName", at = @At("RETURN"))
    private boolean talentsvocations$tame(boolean tamed, Player player) {
        if (tamed) ModEvents.post(new AnimalTameEvent((AbstractHorse) (Object) this, player));
        return tamed;
    }
}
