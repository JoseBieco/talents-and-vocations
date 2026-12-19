package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.event.ModEvents;
import com.josebieco.talentsvocations.event.PlayerSpawnPhantomsEvent;
import com.josebieco.talentsvocations.event.Result;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.levelgen.PhantomSpawner;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** PlayerSpawnPhantomsEvent: um DENY faz o laço pular o jogador, como se fosse espectador. */
@Mixin(PhantomSpawner.class)
public abstract class PhantomSpawnerMixin {

    @WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;isSpectator()Z"))
    private boolean talentsvocations$spawnPhantoms(ServerPlayer player, Operation<Boolean> original) {
        if (original.call(player)) return true;
        PlayerSpawnPhantomsEvent event = new PlayerSpawnPhantomsEvent(player, Result.DEFAULT);
        ModEvents.post(event);
        return event.getResult().isDenied();
    }
}
