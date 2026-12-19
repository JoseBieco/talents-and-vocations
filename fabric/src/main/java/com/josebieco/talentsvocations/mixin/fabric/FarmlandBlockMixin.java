package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.event.BlockEvent;
import com.josebieco.talentsvocations.event.ModEvents;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FarmlandBlock.class)
public abstract class FarmlandBlockMixin {

    @WrapWithCondition(method = "fallOn", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/block/FarmlandBlock;turnToBaseBlock(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)V"))
    private boolean talentsvocations$trample(FarmlandBlock self, Entity entity, BlockState state, Level level, BlockPos pos) {
        return !ModEvents.post(new BlockEvent.FarmlandTrampleEvent(entity));
    }
}
