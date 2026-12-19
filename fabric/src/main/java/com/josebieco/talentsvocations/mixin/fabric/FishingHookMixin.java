package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.event.ItemFishedEvent;
import com.josebieco.talentsvocations.event.ModEvents;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FishingHook.class)
public abstract class FishingHookMixin {

    @ModifyExpressionValue(method = "retrieve", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/storage/loot/LootTable;getRandomItems(Lnet/minecraft/world/level/storage/loot/LootParams;)Lit/unimi/dsi/fastutil/objects/ObjectArrayList;"))
    private ObjectArrayList<ItemStack> talentsvocations$fished(ObjectArrayList<ItemStack> items) {
        Player owner = ((FishingHook) (Object) this).getPlayerOwner();
        if (owner != null) ModEvents.post(new ItemFishedEvent(owner, items));
        return items;
    }
}
