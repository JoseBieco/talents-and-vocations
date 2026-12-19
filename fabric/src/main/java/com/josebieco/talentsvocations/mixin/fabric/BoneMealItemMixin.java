package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.event.BonemealEvent;
import com.josebieco.talentsvocations.event.ModEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.context.UseOnContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BoneMealItem.class)
public abstract class BoneMealItemMixin {

    @Inject(method = "useOn", at = @At("HEAD"))
    private void talentsvocations$bonemeal(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
        if (context.getPlayer() == null) return;
        ModEvents.post(new BonemealEvent(context.getPlayer(), context.getLevel(), context.getClickedPos(),
                context.getLevel().getBlockState(context.getClickedPos()), context.getItemInHand()));
    }
}
