package com.josebieco.talentsvocations.platform;

import com.josebieco.talentsvocations.capability.PlayerSkillData;
import com.josebieco.talentsvocations.capability.PlayerSkillProvider;
import com.josebieco.talentsvocations.network.ForgeNetwork;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.common.ToolActions;

import java.util.Optional;

public final class ForgePlatform implements Platform {

    @Override
    public Optional<PlayerSkillData> skillData(Player player) {
        return player.getCapability(PlayerSkillProvider.PLAYER_SKILL).resolve().map(d -> d);
    }

    @Override
    public void sendToPlayer(ServerPlayer player, Object message) {
        ForgeNetwork.sendTo(player, message);
    }

    @Override
    public void sendToServer(Object message) {
        ForgeNetwork.sendToServer(message);
    }

    @Override
    public Holder<Attribute> swimSpeed() {
        return ForgeMod.SWIM_SPEED.getHolder().orElseThrow();
    }

    @Override
    public CompoundTag persistentData(Entity entity) {
        return entity.getPersistentData();
    }

    @Override
    public boolean isScaffolding(BlockState state, LivingEntity entity) {
        return state.isScaffolding(entity);
    }

    @Override
    public boolean isFishingRod(ItemStack stack) {
        return stack.canPerformAction(ToolActions.FISHING_ROD_CAST);
    }

    @Override
    public boolean isShears(ItemStack stack) {
        return stack.canPerformAction(ToolActions.SHEARS_HARVEST);
    }
}
