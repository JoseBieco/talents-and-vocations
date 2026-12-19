package com.josebieco.talentsvocations.platform;

import com.josebieco.talentsvocations.TalentsVocations;
import com.josebieco.talentsvocations.capability.PlayerSkillData;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.attachment.IAttachmentHolder;
import net.neoforged.neoforge.attachment.IAttachmentSerializer;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Optional;
import java.util.function.Supplier;

public final class NeoForgePlatform implements Platform {

    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, TalentsVocations.MODID);

    // Mesmo nome do capability do Forge ("skill_data"); o formato salvo é o NBT de PlayerSkillData.
    public static final Supplier<AttachmentType<PlayerSkillData>> SKILL_DATA = ATTACHMENTS.register("skill_data",
            () -> AttachmentType.builder(PlayerSkillData::new).serialize(new IAttachmentSerializer<>() {
                @Override
                public PlayerSkillData read(IAttachmentHolder holder, ValueInput input) {
                    PlayerSkillData data = new PlayerSkillData();
                    input.read("data", CompoundTag.CODEC).ifPresent(tag -> data.deserializeNBT(input.lookup(), tag));
                    return data;
                }

                @Override
                public boolean write(PlayerSkillData data, ValueOutput output) {
                    output.store("data", CompoundTag.CODEC, data.serializeNBT(null)); // o provider não é usado na serialização
                    return true;
                }
            }).build());

    @Override
    public Optional<PlayerSkillData> skillData(Player player) {
        return Optional.of(player.getData(SKILL_DATA));
    }

    @Override
    public void sendToPlayer(ServerPlayer player, Object message) {
        PacketDistributor.sendToPlayer(player, (CustomPacketPayload) message);
    }

    @Override
    public void sendToServer(Object message) {
        ClientPacketDistributor.sendToServer((CustomPacketPayload) message);
    }

    @Override
    public Holder<Attribute> swimSpeed() {
        return NeoForgeMod.SWIM_SPEED;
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
        return stack.canPerformAction(ItemAbilities.FISHING_ROD_CAST);
    }

    @Override
    public boolean isShears(ItemStack stack) {
        return stack.canPerformAction(ItemAbilities.SHEARS_HARVEST);
    }
}
