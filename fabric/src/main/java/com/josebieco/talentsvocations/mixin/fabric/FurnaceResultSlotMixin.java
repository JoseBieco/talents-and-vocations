package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.event.ModEvents;
import com.josebieco.talentsvocations.event.PlayerEvent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.FurnaceResultSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FurnaceResultSlot.class)
public abstract class FurnaceResultSlotMixin {

    @Shadow @Final private Player player;

    @Inject(method = "checkTakeAchievements", at = @At("HEAD"))
    private void talentsvocations$smelted(ItemStack carried, CallbackInfo ci) {
        ModEvents.post(new PlayerEvent.ItemSmeltedEvent(player, carried));
    }
}
