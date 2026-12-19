package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.event.BabyEntitySpawnEvent;
import com.josebieco.talentsvocations.event.ModEvents;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.animal.Animal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Animal.class)
public abstract class AnimalMixin {

    @ModifyExpressionValue(method = "spawnChildFromBreeding", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/animal/Animal;getBreedOffspring(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/AgeableMob;)Lnet/minecraft/world/entity/AgeableMob;"))
    private AgeableMob talentsvocations$babySpawn(AgeableMob child, ServerLevel level, Animal partner) {
        Animal self = (Animal) (Object) this;
        ServerPlayer cause = self.getLoveCause() != null ? self.getLoveCause() : partner.getLoveCause();
        ModEvents.post(new BabyEntitySpawnEvent(self, partner, child, cause));
        return child;
    }
}
