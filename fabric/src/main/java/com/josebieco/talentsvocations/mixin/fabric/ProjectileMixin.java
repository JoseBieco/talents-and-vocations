package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.event.ModEvents;
import com.josebieco.talentsvocations.event.ProjectileImpactEvent;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Projectile.class)
public abstract class ProjectileMixin {

    @Inject(method = "onHit", at = @At("HEAD"))
    private void talentsvocations$impact(HitResult hit, CallbackInfo ci) {
        ModEvents.post(new ProjectileImpactEvent((Projectile) (Object) this, hit));
    }
}
