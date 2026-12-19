package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.event.ModEvents;
import com.josebieco.talentsvocations.event.TradeWithVillagerEvent;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.item.trading.MerchantOffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractVillager.class)
public abstract class AbstractVillagerMixin {

    @Inject(method = "notifyTrade", at = @At("TAIL"))
    private void talentsvocations$trade(MerchantOffer offer, CallbackInfo ci) {
        AbstractVillager self = (AbstractVillager) (Object) this;
        if (self.getTradingPlayer() != null) ModEvents.post(new TradeWithVillagerEvent(self.getTradingPlayer(), offer, self));
    }
}
