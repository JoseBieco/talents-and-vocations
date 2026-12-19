package com.josebieco.talentsvocations.core;

import com.josebieco.talentsvocations.core.ActivityPerk.AttributeBonus;
import com.josebieco.talentsvocations.core.ActivityPerk.Effect;
import com.josebieco.talentsvocations.core.ActivityPerk.Flag;
import com.josebieco.talentsvocations.core.ActivityPerk.OrbsOnAction;
import com.josebieco.talentsvocations.core.ActivityPerk.PotionOnAction;
import com.josebieco.talentsvocations.core.ActivityPerk.Stat;
import com.josebieco.talentsvocations.core.ActivityPerk.StatBonus;
import com.josebieco.talentsvocations.core.AttributeBonuses.Attr;
import com.josebieco.talentsvocations.core.AttributeBonuses.Op;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.ToIntFunction;

/**
 * Todas as opções dos marcos de atividade (14 atividades × 5 marcos × 2 opções). Os textos ficam no lang em
 * {@code talentsvocations.perk.<chave>} e {@code .desc}; os números das descrições precisam bater com os daqui.
 */
public final class ActivityPerks {

    private static final List<ActivityPerk> ALL = new ArrayList<>();
    private static final Map<String, ActivityPerk> BY_KEY = new HashMap<>();

    private ActivityPerks() {}

    private static Effect stat(Stat stat, double value) {
        return new StatBonus(stat, value);
    }

    private static Effect attr(Attr attr, Op op, double value) {
        return new AttributeBonus(attr, op, value);
    }

    private static Effect potion(String effect, int seconds, int amplifier, double chance) {
        return new PotionOnAction(effect, seconds, amplifier, chance);
    }

    private static Effect orbs(double chance, int amount) {
        return new OrbsOnAction(chance, amount);
    }

    private static Effect flag() {
        return new Flag();
    }

    /** Um marco: opção 0 (de cima) e opção 1 (de baixo). */
    private static void add(Activity a, int milestone, String iconA, Effect effectA, String iconB, Effect effectB) {
        for (ActivityPerk p : List.of(new ActivityPerk(a, milestone, 0, "minecraft:" + iconA, effectA),
                new ActivityPerk(a, milestone, 1, "minecraft:" + iconB, effectB))) {
            ALL.add(p);
            BY_KEY.put(p.key(), p);
        }
    }

    private static final Effect FAST_XP = stat(Stat.XP_BOOST, 0.5);

    static {
        // ---- Lenhador: troncos ------------------------------------------------------------------------------------
        Activity a = Activity.WOODCUTTING;
        add(a, 10, "experience_bottle", FAST_XP, "oak_log", stat(Stat.DROP, 0.2));
        add(a, 20, "golden_axe", potion("haste", 6, 0, 1), "honey_bottle", orbs(0.25, 3));
        add(a, 30, "spruce_log", stat(Stat.DROP, 0.2), "leather_boots", attr(Attr.MOVEMENT_SPEED, Op.ADD_MULTIPLIED_BASE, 0.05));
        add(a, 40, "diamond_axe", flag(), "grindstone", stat(Stat.DURABILITY, 0.3));
        add(a, 50, "oak_sapling", attr(Attr.MAX_HEALTH, Op.ADD_VALUE, 4), "netherite_axe", stat(Stat.DROP, 0.3));

        // ---- Mineração: minérios ----------------------------------------------------------------------------------
        a = Activity.MINING;
        add(a, 10, "experience_bottle", FAST_XP, "golden_pickaxe", flag());
        add(a, 20, "lantern", potion("night_vision", 20, 0, 1), "gold_nugget", orbs(0.3, 4));
        add(a, 30, "raw_iron", stat(Stat.DROP, 0.15), "sugar", potion("haste", 5, 1, 0.3));
        add(a, 40, "grindstone", stat(Stat.DURABILITY, 0.3), "iron_chestplate", attr(Attr.ARMOR, Op.ADD_VALUE, 2));
        add(a, 50, "anvil", attr(Attr.KNOCKBACK_RESISTANCE, Op.ADD_VALUE, 0.25), "diamond", flag());

        // ---- Escavação: blocos de pá ------------------------------------------------------------------------------
        a = Activity.DIGGING;
        add(a, 10, "experience_bottle", FAST_XP, "flint", flag());
        add(a, 20, "golden_shovel", potion("haste", 5, 0, 1), "gold_nugget", flag());
        add(a, 30, "grindstone", stat(Stat.DURABILITY, 0.3), "sand", stat(Stat.DROP, 0.15));
        add(a, 40, "feather", attr(Attr.SAFE_FALL_DISTANCE, Op.ADD_VALUE, 3), "scaffolding", attr(Attr.STEP_HEIGHT, Op.ADD_VALUE, 0.5));
        add(a, 50, "brush", flag(), "netherite_shovel", stat(Stat.DROP, 0.3));

        // ---- Agricultura: plantas maduras -------------------------------------------------------------------------
        a = Activity.FARMING;
        add(a, 10, "experience_bottle", FAST_XP, "hay_block", stat(Stat.DROP, 0.2));
        add(a, 20, "experience_bottle", orbs(0.25, 2), "bread", flag());
        add(a, 30, "wheat", stat(Stat.DROP, 0.2), "grindstone", stat(Stat.DURABILITY, 0.3));
        add(a, 40, "sunflower", potion("regeneration", 3, 0, 0.2), "farmland", flag());
        add(a, 50, "wheat_seeds", flag(), "golden_carrot", attr(Attr.MAX_HEALTH, Op.ADD_VALUE, 4));

        // ---- Criação: procriar ------------------------------------------------------------------------------------
        a = Activity.HUSBANDRY;
        add(a, 10, "experience_bottle", FAST_XP, "egg", stat(Stat.DROP, 0.2));
        add(a, 20, "experience_bottle", orbs(1, 5), "poppy", potion("regeneration", 10, 0, 1));
        add(a, 30, "turtle_egg", stat(Stat.DROP, 0.15), "bone_meal", flag());
        add(a, 40, "rabbit_foot", attr(Attr.LUCK, Op.ADD_VALUE, 1), "milk_bucket", attr(Attr.MAX_HEALTH, Op.ADD_VALUE, 2));
        add(a, 50, "sniffer_egg", stat(Stat.DROP, 0.25), "golden_apple", flag());

        // ---- Pesca: pescar ----------------------------------------------------------------------------------------
        a = Activity.FISHING;
        add(a, 10, "experience_bottle", FAST_XP, "cod", stat(Stat.DROP, 0.2));
        add(a, 20, "experience_bottle", orbs(0.5, 3), "rabbit_foot", potion("luck", 60, 0, 1));
        add(a, 30, "salmon", stat(Stat.DROP, 0.15), "grindstone", stat(Stat.DURABILITY, 0.3));
        add(a, 40, "tropical_fish", attr(Attr.SWIM_SPEED, Op.ADD_MULTIPLIED_BASE, 0.2), "pufferfish", attr(Attr.OXYGEN_BONUS, Op.ADD_VALUE, 1));
        add(a, 50, "nautilus_shell", flag(), "heart_of_the_sea", potion("conduit_power", 60, 0, 1));

        // ---- Culinária: tirar comida da fornalha ------------------------------------------------------------------
        a = Activity.COOKING;
        add(a, 10, "experience_bottle", FAST_XP, "cooked_beef", flag());
        add(a, 20, "experience_bottle", orbs(0.25, 2), "smoker", stat(Stat.DROP, 0.1));
        add(a, 30, "cooked_porkchop", flag(), "blaze_powder", attr(Attr.BURNING_TIME, Op.ADD_MULTIPLIED_BASE, -0.3));
        add(a, 40, "mushroom_stew", flag(), "furnace", stat(Stat.DROP, 0.15));
        add(a, 50, "cake", flag(), "golden_apple", attr(Attr.MAX_HEALTH, Op.ADD_VALUE, 4));

        // ---- Alquimia: tirar poções do suporte --------------------------------------------------------------------
        a = Activity.ALCHEMY;
        add(a, 10, "experience_bottle", FAST_XP, "glass_bottle", stat(Stat.POTION_DURATION, 0.25));
        add(a, 20, "experience_bottle", orbs(0.3, 3), "clock", stat(Stat.POTION_DURATION, 0.25));
        add(a, 30, "brewing_stand", stat(Stat.DROP, 0.1), "glistering_melon_slice", flag());
        add(a, 40, "dragon_breath", flag(), "ghast_tear", attr(Attr.MAX_HEALTH, Op.ADD_VALUE, 2));
        add(a, 50, "totem_of_undying", flag(), "nether_star", flag());

        // ---- Encantamento: mesa e bigorna -------------------------------------------------------------------------
        a = Activity.ENCHANTING;
        add(a, 10, "experience_bottle", FAST_XP, "anvil", stat(Stat.ANVIL_DISCOUNT, 0.2));
        add(a, 20, "lapis_lazuli", stat(Stat.LAPIS_KEEP, 0.25), "experience_bottle", orbs(0.25, 5));
        add(a, 30, "chipped_anvil", stat(Stat.ANVIL_DISCOUNT, 0.1), "iron_block", flag());
        add(a, 40, "rabbit_foot", attr(Attr.LUCK, Op.ADD_VALUE, 1), "enchanted_book", flag());
        add(a, 50, "enchanting_table", flag(), "lapis_block", stat(Stat.LAPIS_KEEP, 0.5));

        // ---- Comércio: trocar com aldeões -------------------------------------------------------------------------
        a = Activity.TRADING;
        add(a, 10, "experience_bottle", FAST_XP, "bell", stat(Stat.TRADE_DISCOUNT, 0.1));
        add(a, 20, "experience_bottle", orbs(0.5, 3), "emerald", stat(Stat.TRADE_DISCOUNT, 0.1));
        add(a, 30, "emerald", flag(), "white_banner", potion("hero_of_the_village", 60, 0, 1));
        add(a, 40, "emerald_block", stat(Stat.TRADE_DISCOUNT, 0.1), "leather_boots", attr(Attr.MOVEMENT_SPEED, Op.ADD_MULTIPLIED_BASE, 0.05));
        add(a, 50, "chest", flag(), "bundle", stat(Stat.DROP, 0.15));

        // ---- Combate: matar monstros ------------------------------------------------------------------------------
        a = Activity.COMBAT;
        add(a, 10, "experience_bottle", FAST_XP, "spider_eye", flag());
        add(a, 20, "blaze_powder", potion("strength", 5, 0, 1), "experience_bottle", orbs(0.3, 3));
        add(a, 30, "grindstone", stat(Stat.DURABILITY, 0.3), "iron_chestplate", attr(Attr.ARMOR, Op.ADD_VALUE, 2));
        add(a, 40, "redstone", flag(), "shield", attr(Attr.KNOCKBACK_RESISTANCE, Op.ADD_VALUE, 0.2));
        add(a, 50, "netherite_sword", attr(Attr.ATTACK_DAMAGE, Op.ADD_VALUE, 1.5), "enchanted_golden_apple", attr(Attr.MAX_HEALTH, Op.ADD_VALUE, 6));

        // ---- Arqueirismo: matar com flecha ------------------------------------------------------------------------
        a = Activity.ARCHERY;
        add(a, 10, "experience_bottle", FAST_XP, "arrow", stat(Stat.ARROW_SAVE, 0.2));
        add(a, 20, "feather", potion("speed", 5, 0, 1), "experience_bottle", orbs(0.3, 3));
        add(a, 30, "grindstone", stat(Stat.DURABILITY, 0.3), "spectral_arrow", stat(Stat.ARROW_SAVE, 0.15));
        add(a, 40, "tipped_arrow", stat(Stat.ARROW_DAMAGE, 0.15), "leather_boots", attr(Attr.SNEAKING_SPEED, Op.ADD_MULTIPLIED_BASE, 0.3));
        add(a, 50, "crossbow", stat(Stat.ARROW_DAMAGE, 0.25), "fermented_spider_eye", potion("invisibility", 8, 0, 1));

        // ---- Exploração: andar e descobrir biomas -----------------------------------------------------------------
        a = Activity.EXPLORATION;
        add(a, 10, "experience_bottle", FAST_XP, "leather_boots", stat(Stat.SPRINT_SAVE, 0.25));
        add(a, 20, "sugar", attr(Attr.MOVEMENT_SPEED, Op.ADD_MULTIPLIED_BASE, 0.05), "gold_nugget", orbs(0.3, 2));
        add(a, 30, "feather", attr(Attr.SAFE_FALL_DISTANCE, Op.ADD_VALUE, 3), "turtle_helmet", attr(Attr.OXYGEN_BONUS, Op.ADD_VALUE, 1));
        add(a, 40, "bread", stat(Stat.SPRINT_SAVE, 0.25), "spyglass", potion("night_vision", 40, 0, 1));
        add(a, 50, "elytra", attr(Attr.MOVEMENT_SPEED, Op.ADD_MULTIPLIED_BASE, 0.1), "phantom_membrane", flag());

        // ---- Construção: colocar blocos ---------------------------------------------------------------------------
        a = Activity.BUILDING;
        add(a, 10, "experience_bottle", FAST_XP, "stone_bricks", stat(Stat.BLOCK_REFUND, 0.1));
        add(a, 20, "stick", attr(Attr.BLOCK_INTERACTION_RANGE, Op.ADD_VALUE, 1), "experience_bottle", orbs(0.1, 1));
        add(a, 30, "bricks", stat(Stat.BLOCK_REFUND, 0.1), "scaffolding", attr(Attr.SNEAKING_SPEED, Op.ADD_MULTIPLIED_BASE, 0.3));
        add(a, 40, "blaze_rod", attr(Attr.BLOCK_INTERACTION_RANGE, Op.ADD_VALUE, 1), "sugar", potion("speed", 3, 0, 1));
        add(a, 50, "end_rod", attr(Attr.BLOCK_INTERACTION_RANGE, Op.ADD_VALUE, 2), "chiseled_stone_bricks", stat(Stat.BLOCK_REFUND, 0.2));
    }

    public static List<ActivityPerk> all() {
        return Collections.unmodifiableList(ALL);
    }

    public static Optional<ActivityPerk> get(Activity activity, int milestone, int option) {
        return Optional.ofNullable(BY_KEY.get(activity.id() + "_" + milestone + "_" + option));
    }

    /** Chave de tradução do nome; ".desc" para a descrição. As opções "XP mais rápido" do marco 10 dividem o texto. */
    public static String nameKey(ActivityPerk perk) {
        return perk.effect().equals(FAST_XP) && perk.milestone() == ActivityRules.MILESTONE_STEP
                ? "talentsvocations.perk.fast_xp"
                : "talentsvocations.perk." + perk.key();
    }

    /** Opções escolhidas da atividade; {@code choice} lê a escolha de um marco (chave "atividade_marco", -1 = nenhuma). */
    public static List<ActivityPerk> chosen(Activity activity, ToIntFunction<String> choice) {
        List<ActivityPerk> result = new ArrayList<>();
        for (int m = ActivityRules.MILESTONE_STEP; m <= ActivityRules.MAX_LEVEL; m += ActivityRules.MILESTONE_STEP) {
            int option = choice.applyAsInt(ActivityRules.choiceKey(activity, m));
            if (option >= 0) get(activity, m, option).ifPresent(result::add);
        }
        return result;
    }

    /** Soma dos {@link StatBonus} escolhidos da atividade para {@code stat}. */
    public static double stat(Activity activity, Stat stat, ToIntFunction<String> choice) {
        double total = 0;
        for (ActivityPerk p : chosen(activity, choice)) {
            if (p.effect() instanceof StatBonus s && s.stat() == stat) total += s.value();
        }
        return total;
    }
}
