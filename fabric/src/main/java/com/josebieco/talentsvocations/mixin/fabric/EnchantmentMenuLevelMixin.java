package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.event.EnchantmentLevelSetEvent;
import com.josebieco.talentsvocations.event.ModEvents;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.util.RandomSource;
import net.minecraft.world.inventory.EnchantmentMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** EnchantmentLevelSetEvent para cada custo calculado em slotsChanged (dentro do lambda passado a access.execute). */
@Mixin(EnchantmentMenu.class)
public abstract class EnchantmentMenuLevelMixin {

    @WrapOperation(method = "/^lambda\\$slotsChanged\\$\\d+$/", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;getEnchantmentCost(Lnet/minecraft/util/RandomSource;IILnet/minecraft/world/item/ItemStack;)I"))
    private int talentsvocations$enchantLevel(RandomSource random, int row, int power, ItemStack item, Operation<Integer> original,
                                             @Local(argsOnly = true) Level level) {
        int cost = original.call(random, row, power, item);
        EnchantmentLevelSetEvent event = new EnchantmentLevelSetEvent(level, row, power, item, cost, cost);
        ModEvents.post(event);
        return event.getEnchantLevel();
    }
}
