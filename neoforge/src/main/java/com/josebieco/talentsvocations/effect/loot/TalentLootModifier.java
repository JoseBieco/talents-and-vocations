package com.josebieco.talentsvocations.effect.loot;

import com.josebieco.talentsvocations.TalentsVocations;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Locale;
import java.util.Optional;

/** GLM único do mod no NeoForge; mesmo JSON do Forge (o campo {@code kind} escolhe o efeito de {@link LootHooks}). */
public class TalentLootModifier extends LootModifier {

    private static final Codec<LootHooks.Kind> KIND_CODEC = Codec.STRING.xmap(s -> LootHooks.Kind.valueOf(s.toUpperCase(Locale.ROOT)),
            k -> k.name().toLowerCase(Locale.ROOT));

    public static final MapCodec<TalentLootModifier> CODEC = RecordCodecBuilder.mapCodec(i -> codecStart(i)
            .and(KIND_CODEC.fieldOf("kind").forGetter(m -> m.kind))
            .apply(i, TalentLootModifier::new));

    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, TalentsVocations.MODID);

    static {
        SERIALIZERS.register("talent", () -> CODEC);
    }

    private final LootHooks.Kind kind;

    public TalentLootModifier(Optional<Holder<LootItemCondition>> condition, int priority, LootHooks.Kind kind) {
        super(condition, priority);
        this.kind = kind;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> loot, LootContext context) {
        return LootHooks.apply(kind, loot, context);
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
