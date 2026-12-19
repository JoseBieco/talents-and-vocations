package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.event.AnimalTameEvent;
import com.josebieco.talentsvocations.event.ModEvents;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TamableAnimal.class)
public abstract class TamableAnimalMixin {

    @Inject(method = "tame", at = @At("TAIL"))
    private void talentsvocations$tame(Player player, CallbackInfo ci) {
        ModEvents.post(new AnimalTameEvent((TamableAnimal) (Object) this, player));
    }
}
