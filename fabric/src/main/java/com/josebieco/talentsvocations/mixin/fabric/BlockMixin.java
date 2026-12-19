package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.effect.MinerEffects;
import com.josebieco.talentsvocations.platform.FabricHooks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** miner_ore_xp: o XP que o bloco solta durante playerDestroy passa por MinerEffects.oreXp. */
@Mixin(Block.class)
public abstract class BlockMixin {

    @Inject(method = "playerDestroy", at = @At("HEAD"))
    private void talentsvocations$destroyStart(ServerLevel level, ServerPlayer player, BlockPos pos, BlockState state,
                                               BlockEntity blockEntity, ItemStack tool, CallbackInfo ci) {
        FabricHooks.breaker = player;
        FabricHooks.brokenState = state;
    }

    @Inject(method = "playerDestroy", at = @At("RETURN"))
    private void talentsvocations$destroyEnd(ServerLevel level, ServerPlayer player, BlockPos pos, BlockState state,
                                             BlockEntity blockEntity, ItemStack tool, CallbackInfo ci) {
        FabricHooks.breaker = null;
        FabricHooks.brokenState = null;
    }

    @ModifyVariable(method = "popExperience", at = @At("HEAD"), argsOnly = true)
    private int talentsvocations$oreXp(int amount) {
        ServerPlayer player = FabricHooks.breaker;
        return player == null ? amount : MinerEffects.oreXp(player, FabricHooks.brokenState, amount);
    }
}
