package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.event.CriticalHitEvent;
import com.josebieco.talentsvocations.event.ModEvents;
import com.josebieco.talentsvocations.event.PlayerEvent;
import com.josebieco.talentsvocations.event.TickEvent;
import com.josebieco.talentsvocations.platform.FabricHooks;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** PlayerTickEvent, BreakSpeed, CriticalHitEvent e LivingHurtEvent (Player sobrescreve actuallyHurt sem chamar super). */
@Mixin(Player.class)
public abstract class PlayerMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void talentsvocations$tickPre(CallbackInfo ci) {
        ModEvents.post(new TickEvent.PlayerTickEvent.Pre((Player) (Object) this));
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void talentsvocations$tickPost(CallbackInfo ci) {
        Player self = (Player) (Object) this;
        TickEvent.PlayerTickEvent.Post event = new TickEvent.PlayerTickEvent.Post(self);
        ModEvents.post(event);
        if (self.level().isClientSide()) FabricHooks.clientPlayerTick.accept(event);
    }

    @ModifyReturnValue(method = "getDestroySpeed", at = @At("RETURN"))
    private float talentsvocations$breakSpeed(float speed, BlockState state) {
        PlayerEvent.BreakSpeed event = new PlayerEvent.BreakSpeed((Player) (Object) this, state, speed);
        ModEvents.post(event);
        return event.getNewSpeed();
    }

    // O 1.5F só é aplicado quando o golpe é crítico, como o isVanillaCritical que o handler exige.
    @ModifyConstant(method = "attack", constant = @Constant(floatValue = 1.5F))
    private float talentsvocations$critical(float multiplier, Entity target) {
        CriticalHitEvent event = new CriticalHitEvent((Player) (Object) this, target, multiplier, true);
        ModEvents.post(event);
        return event.getDamageModifier();
    }

    @Inject(method = "actuallyHurt", at = @At("HEAD"), cancellable = true)
    private void talentsvocations$hurt(ServerLevel level, DamageSource source, float dmg, CallbackInfo ci,
                                       @Local(argsOnly = true) LocalFloatRef amount) {
        float result = FabricHooks.hurt((Player) (Object) this, source, amount.get());
        if (result < 0) ci.cancel();
        else amount.set(result);
    }
}
