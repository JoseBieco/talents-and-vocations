package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.event.LivingDropsEvent;
import com.josebieco.talentsvocations.event.LivingEntityUseItemEvent;
import com.josebieco.talentsvocations.event.LivingFallEvent;
import com.josebieco.talentsvocations.event.LivingKnockBackEvent;
import com.josebieco.talentsvocations.event.ModEvents;
import com.josebieco.talentsvocations.event.ShieldBlockEvent;
import com.josebieco.talentsvocations.platform.FabricHooks;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalDoubleRef;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** LivingHurt, LivingFall, LivingKnockBack, ShieldBlock, LivingDrops e LivingEntityUseItem. */
@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @Shadow protected ItemStack useItem;
    @Shadow protected int useItemRemaining;

    @Inject(method = "actuallyHurt", at = @At("HEAD"), cancellable = true)
    private void talentsvocations$hurt(ServerLevel level, DamageSource source, float dmg, CallbackInfo ci,
                                       @Local(argsOnly = true) LocalFloatRef amount) {
        float result = FabricHooks.hurt((LivingEntity) (Object) this, source, amount.get());
        if (result < 0) ci.cancel();
        else amount.set(result);
    }

    @Inject(method = "causeFallDamage", at = @At("HEAD"))
    private void talentsvocations$fall(double fallDistance, float damageModifier, DamageSource source, CallbackInfoReturnable<Boolean> cir,
                                       @Local(argsOnly = true) LocalDoubleRef distance, @Local(argsOnly = true) LocalFloatRef multiplier) {
        LivingFallEvent event = new LivingFallEvent((LivingEntity) (Object) this, distance.get(), multiplier.get());
        ModEvents.post(event);
        distance.set(event.getDistance());
        multiplier.set(event.getDamageMultiplier());
    }

    @Inject(method = "knockback(DDDLnet/minecraft/world/damagesource/DamageSource;FZ)V", at = @At("HEAD"))
    private void talentsvocations$knockback(double power, double xd, double zd, DamageSource source, float damage, boolean fromEffect,
                                            CallbackInfo ci, @Local(argsOnly = true, ordinal = 0) LocalDoubleRef strength) {
        LivingKnockBackEvent event = new LivingKnockBackEvent((LivingEntity) (Object) this, (float) strength.get());
        ModEvents.post(event);
        strength.set(event.getStrength());
    }

    @ModifyReturnValue(method = "applyItemBlocking", at = @At("RETURN"))
    private float talentsvocations$shieldBlock(float blocked) {
        if (blocked > 0) ModEvents.post(new ShieldBlockEvent((LivingEntity) (Object) this, blocked));
        return blocked;
    }

    @Inject(method = "dropAllDeathLoot", at = @At("HEAD"))
    private void talentsvocations$dropsStart(ServerLevel level, DamageSource source, CallbackInfo ci) {
        FabricHooks.startDrops();
    }

    @Inject(method = "dropAllDeathLoot", at = @At("TAIL"))
    private void talentsvocations$dropsEnd(ServerLevel level, DamageSource source, CallbackInfo ci) {
        ModEvents.post(new LivingDropsEvent((LivingEntity) (Object) this, source, FabricHooks.endDrops()));
    }

    @ModifyExpressionValue(method = "startUsingItem", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;getUseDuration(Lnet/minecraft/world/entity/LivingEntity;)I"))
    private int talentsvocations$useStart(int duration, InteractionHand hand) {
        LivingEntity self = (LivingEntity) (Object) this;
        LivingEntityUseItemEvent.Start event = new LivingEntityUseItemEvent.Start(self, self.getItemInHand(hand), duration);
        ModEvents.post(event);
        return event.getDuration();
    }

    @Inject(method = "updateUsingItem", at = @At("HEAD"))
    private void talentsvocations$useTick(ItemStack stack, CallbackInfo ci) {
        if (stack.isEmpty()) return;
        LivingEntityUseItemEvent.Tick event = new LivingEntityUseItemEvent.Tick((LivingEntity) (Object) this, stack, useItemRemaining);
        ModEvents.post(event);
        useItemRemaining = event.getDuration();
    }

    @Inject(method = "completeUsingItem", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;finishUsingItem(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;"))
    private void talentsvocations$useFinish(CallbackInfo ci) {
        ModEvents.post(new LivingEntityUseItemEvent.Finish((LivingEntity) (Object) this, useItem.copy()));
    }
}
