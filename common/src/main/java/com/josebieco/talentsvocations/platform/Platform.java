package com.josebieco.talentsvocations.platform;

import com.josebieco.talentsvocations.capability.PlayerSkillData;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.ServiceLoader;

/** O que o código comum pede ao loader. Cada loader registra uma implementação em META-INF/services. */
public interface Platform {

    Platform INSTANCE = ServiceLoader.load(Platform.class, Platform.class.getClassLoader()).findFirst()
            .orElseThrow(() -> new IllegalStateException("nenhuma implementação de Platform no loader"));

    /** Dados salvos no jogador (capability no Forge, attachment nos outros). */
    Optional<PlayerSkillData> skillData(Player player);

    void sendToPlayer(ServerPlayer player, Object message);

    void sendToServer(Object message);

    /** Atributo de velocidade de nado do loader; null se o loader não tiver um. */
    @Nullable Holder<Attribute> swimSpeed();

    /** Tag livre salva com a entidade (getPersistentData no Forge). Alterações nela são salvas. */
    CompoundTag persistentData(Entity entity);

    /** Se o bloco conta como andaime para a entidade (o Forge deixa blocos de mods responderem). */
    boolean isScaffolding(BlockState state, LivingEntity entity);

    /** Vara de pesca de outro mod (o Forge pergunta ao item); a vara vanilla é checada à parte. */
    boolean isFishingRod(ItemStack stack);

    /** Tesoura de outro mod (o Forge pergunta ao item); a tesoura vanilla é checada à parte. */
    boolean isShears(ItemStack stack);
}
