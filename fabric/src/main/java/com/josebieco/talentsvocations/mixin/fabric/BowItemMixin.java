package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.event.ArrowLooseEvent;
import com.josebieco.talentsvocations.event.ModEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BowItem.class)
public abstract class BowItemMixin {

    @Inject(method = "releaseUsing", at = @At("HEAD"))
    private void talentsvocations$loose(ItemStack bow, Level level, LivingEntity entity, int remaining, CallbackInfoReturnable<Boolean> cir) {
        if (entity instanceof Player player) ModEvents.post(new ArrowLooseEvent(player, bow, level));
    }
}
