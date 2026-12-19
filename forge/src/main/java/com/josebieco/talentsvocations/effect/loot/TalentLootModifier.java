package com.josebieco.talentsvocations.effect.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.josebieco.talentsvocations.TalentsVocations;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;

import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;

/**
 * GLM único do mod no Forge. O campo {@code kind} escolhe o efeito de {@link LootHooks}. Um JSON por kind em {@code data/talentsvocations/loot_modifiers/}.
 */
public class TalentLootModifier extends LootModifier {

    private static final Codec<LootHooks.Kind> KIND_CODEC = Codec.STRING.xmap(s -> LootHooks.Kind.valueOf(s.toUpperCase(Locale.ROOT)),
            k -> k.name().toLowerCase(Locale.ROOT));

    public static final MapCodec<TalentLootModifier> CODEC = RecordCodecBuilder.mapCodec(i -> codecStart(i)
            .and(KIND_CODEC.fieldOf("kind").forGetter(m -> m.kind))
            .apply(i, TalentLootModifier::new));

    private static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, TalentsVocations.MODID);

    static {
        SERIALIZERS.register("talent", () -> CODEC);
    }

    private final LootHooks.Kind kind;

    public TalentLootModifier(LootItemCondition[] conditions, LootHooks.Kind kind) {
        super(conditions);
        this.kind = kind;
    }

    public static void registerSerializer(BusGroup modBusGroup) {
        SERIALIZERS.register(modBusGroup);
    }

    @Override
    protected @NotNull ObjectArrayList<ItemStack> doApply(LootTable table, ObjectArrayList<ItemStack> loot, LootContext context) {
        return LootHooks.apply(kind, loot, context);
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
