package com.josebieco.talentsvocations;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

/** Tags de convenção (namespace c), as mesmas que Forge, NeoForge e Fabric preenchem. */
public final class CommonTags {

    public static final TagKey<Block> ORES = block("ores");
    public static final TagKey<Block> GLASS_BLOCKS = block("glass_blocks");
    public static final TagKey<Block> GLASS_PANES = block("glass_panes");
    public static final TagKey<Item> FOODS_COOKED_MEAT = item("foods/cooked_meat");
    public static final TagKey<Item> FOODS_COOKED_FISH = item("foods/cooked_fish");

    private CommonTags() {}

    private static TagKey<Block> block(String path) {
        return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("c", path));
    }

    private static TagKey<Item> item(String path) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", path));
    }
}
