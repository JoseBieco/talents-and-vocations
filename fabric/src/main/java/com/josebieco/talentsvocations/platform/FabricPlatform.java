package com.josebieco.talentsvocations.platform;

import com.josebieco.talentsvocations.TalentsVocations;
import com.josebieco.talentsvocations.capability.PlayerSkillData;
import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public final class FabricPlatform implements Platform {

    // O provider não é usado na serialização de PlayerSkillData.
    private static final Codec<PlayerSkillData> SKILL_CODEC = CompoundTag.CODEC.xmap(tag -> {
        PlayerSkillData data = new PlayerSkillData();
        data.deserializeNBT(null, tag);
        return data;
    }, data -> data.serializeNBT(null));

    public static final AttachmentType<PlayerSkillData> SKILL_DATA = AttachmentRegistry.create(id("skill_data"),
            b -> b.initializer(PlayerSkillData::new).persistent(SKILL_CODEC));

    /** Equivalente ao getPersistentData do Forge/NeoForge, que o Fabric não tem. */
    public static final AttachmentType<CompoundTag> PERSISTENT_DATA = AttachmentRegistry.create(id("persistent_data"),
            b -> b.initializer(CompoundTag::new).persistent(CompoundTag.CODEC));

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(TalentsVocations.MODID, path);
    }

    @Override
    public Optional<PlayerSkillData> skillData(Player player) {
        return Optional.of(player.getAttachedOrCreate(SKILL_DATA));
    }

    @Override
    public void sendToPlayer(ServerPlayer player, Object message) {
        ServerPlayNetworking.send(player, (CustomPacketPayload) message);
    }

    @Override
    public void sendToServer(Object message) {
        ClientPlayNetworking.send((CustomPacketPayload) message);
    }

    /** O Fabric não tem atributo de velocidade de nado: os bônus de nado não se aplicam aqui. */
    @Override
    public @Nullable Holder<Attribute> swimSpeed() {
        return null;
    }

    @Override
    public CompoundTag persistentData(Entity entity) {
        return entity.getAttachedOrCreate(PERSISTENT_DATA);
    }

    @Override
    public boolean isScaffolding(BlockState state, LivingEntity entity) {
        return state.is(Blocks.SCAFFOLDING);
    }

    @Override
    public boolean isFishingRod(ItemStack stack) {
        return stack.getItem() instanceof FishingRodItem;
    }

    @Override
    public boolean isShears(ItemStack stack) {
        return stack.getItem() instanceof ShearsItem;
    }
}
