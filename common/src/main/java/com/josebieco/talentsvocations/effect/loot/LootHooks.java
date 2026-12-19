package com.josebieco.talentsvocations.effect.loot;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;

import java.util.EnumMap;
import java.util.Map;

/**
 * Efeitos de loot do mod. Cada árvore registra o handler do seu tipo; cada loader chama {@link #apply} em todas as
 * tabelas de loot (Forge e NeoForge por um Global Loot Modifier por tipo, Fabric por LootTableEvents).
 */
public final class LootHooks {

    /** A ordem do enum é a ordem em que os efeitos rodam (a mesma do global_loot_modifiers.json). */
    public enum Kind {
        MINER_FORTUNE, MINER_SMELTER, MINER_GEODE, FARMER_HARVEST, FARMER_FORESTER, FARMER_REPLANT, FARMER_GATHERER,
        ANGLER_CATCH, BUILDER_GLASS
    }

    @FunctionalInterface
    public interface Handler {
        ObjectArrayList<ItemStack> apply(ObjectArrayList<ItemStack> loot, LootContext context);
    }

    private static final Map<Kind, Handler> HANDLERS = new EnumMap<>(Kind.class);

    private LootHooks() {}

    public static void register(Kind kind, Handler handler) {
        HANDLERS.put(kind, handler);
    }

    public static ObjectArrayList<ItemStack> apply(Kind kind, ObjectArrayList<ItemStack> loot, LootContext context) {
        Handler handler = HANDLERS.get(kind);
        return handler == null ? loot : handler.apply(loot, context);
    }
}
