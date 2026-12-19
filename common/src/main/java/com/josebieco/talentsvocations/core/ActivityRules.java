package com.josebieco.talentsvocations.core;

/** Curva, marcos e escolhas das barras de atividade. Puro: testável sem Minecraft. */
public final class ActivityRules {

    public static final int MAX_LEVEL = 50;
    public static final int MILESTONE_STEP = 10;
    public static final int OPTION_FAST_XP = 0;
    public static final int OPTION_BONUS = 1;
    /** Custo, em níveis vanilla, para zerar uma barra (XP e escolhas). */
    public static final int RESET_COST_LEVELS = 30;

    private ActivityRules() {}

    /** Mais lenta que a vanilla: o triplo dos pontos por nível (as ações dão 2+ pontos). */
    public static int xpNeededForNextLevel(int level) {
        return XpCostRules.xpNeededForNextLevel(level) * 3;
    }

    public static int totalXpForLevel(int level) {
        int total = 0;
        for (int l = 0; l < Math.min(level, MAX_LEVEL); l++) total += xpNeededForNextLevel(l);
        return total;
    }

    public static int level(int totalXp) {
        int level = 0;
        while (level < MAX_LEVEL && totalXp >= xpNeededForNextLevel(level)) {
            totalXp -= xpNeededForNextLevel(level);
            level++;
        }
        return level;
    }

    /** Fração (0..1) do nível atual já preenchida; 1 no nível máximo. */
    public static float progress(int totalXp) {
        int level = level(totalXp);
        if (level >= MAX_LEVEL) return 1f;
        return (float) (totalXp - totalXpForLevel(level)) / xpNeededForNextLevel(level);
    }

    /** XP somado após uma ação, com o multiplicador dos bônus de XP (1 = sem bônus) e teto no nível máximo. */
    public static int addXp(int current, int base, double multiplier) {
        int gain = (int) Math.round(base * multiplier);
        return Math.min(totalXpForLevel(MAX_LEVEL), current + Math.max(0, gain));
    }

    public static boolean isMilestone(int milestone) {
        return milestone >= MILESTONE_STEP && milestone <= MAX_LEVEL && milestone % MILESTONE_STEP == 0;
    }

    /** Pode escolher se o marco existe, foi alcançado, ainda não tem escolha e a opção é 0 ou 1. */
    public static boolean canChoose(int level, int milestone, boolean alreadyChosen, int option) {
        return isMilestone(milestone) && level >= milestone && !alreadyChosen
                && (option == OPTION_FAST_XP || option == OPTION_BONUS);
    }

    /** Chave da escolha no PlayerSkillData, ex.: "mining_10". */
    public static String choiceKey(Activity activity, int milestone) {
        return activity.id() + "_" + milestone;
    }
}
