package com.josebieco.talentsvocations.core;

import java.util.Optional;

/** Atividades com barra de XP própria (separada do XP vanilla). As opções dos marcos ficam em {@link ActivityPerks}. */
public enum Activity {
    WOODCUTTING("woodcutting", "minecraft:iron_axe", "stripped_oak_log"),
    MINING("mining", "minecraft:iron_pickaxe", "cobbled_deepslate"),
    DIGGING("digging", "minecraft:iron_shovel", "gravel"),
    FARMING("farming", "minecraft:wheat", "farmland"),
    HUSBANDRY("husbandry", "minecraft:lead", "hay_block_side"),
    FISHING("fishing", "minecraft:fishing_rod", "prismarine_bricks"),
    COOKING("cooking", "minecraft:furnace", "bricks"),
    ALCHEMY("alchemy", "minecraft:brewing_stand", "nether_bricks"),
    ENCHANTING("enchanting", "minecraft:enchanting_table", "amethyst_block"),
    TRADING("trading", "minecraft:emerald", "spruce_planks"),
    COMBAT("combat", "minecraft:iron_sword", "polished_blackstone_bricks"),
    ARCHERY("archery", "minecraft:bow", "stripped_dark_oak_log"),
    EXPLORATION("exploration", "minecraft:compass", "mossy_cobblestone"),
    BUILDING("building", "minecraft:bricks", "stone_bricks");

    private final String id;
    private final String icon;
    private final String background;

    Activity(String id, String icon, String backgroundBlock) {
        this.id = id;
        this.icon = icon;
        this.background = "textures/block/" + backgroundBlock + ".png";
    }

    /** Textura vanilla (16×16, sem animação) ladrilhada no fundo da atividade. */
    public String background() {
        return background;
    }

    public String id() {
        return id;
    }

    /** Item (id) que representa a atividade. */
    public String icon() {
        return icon;
    }

    public String nameKey() {
        return "talentsvocations.activity." + id;
    }

    public static Optional<Activity> byId(String id) {
        for (Activity a : values()) {
            if (a.id.equals(id)) return Optional.of(a);
        }
        return Optional.empty();
    }
}
