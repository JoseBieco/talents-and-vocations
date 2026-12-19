package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.event.BlockEvent;
import com.josebieco.talentsvocations.event.ModEvents;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** EntityPlaceEvent depois que o bloco foi posto; blocos de duas alturas (portas, plantas altas) viram EntityMultiPlaceEvent, como no Forge. */
@Mixin(BlockItem.class)
public abstract class BlockItemMixin {

    @WrapOperation(method = "place", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/block/Block;setPlacedBy(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;)V"))
    private void talentsvocations$placed(Block block, Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack,
                                         Operation<Void> original) {
        original.call(block, level, pos, state, placer, stack);
        if (level.isClientSide()) return;
        Object self = this;
        if (self instanceof DoubleHighBlockItem) {
            ModEvents.post(new BlockEvent.EntityMultiPlaceEvent(placer, state));
        } else {
            ModEvents.post(new BlockEvent.EntityPlaceEvent(placer, state));
        }
    }
}
