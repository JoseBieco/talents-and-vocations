package com.josebieco.talentsvocations;

import com.josebieco.talentsvocations.core.CostMode;

import java.util.function.Supplier;

/**
 * Valores de config lidos pelo código comum. Os padrões abaixo valem até o loader ligar sua própria config
 * (no Forge, {@code ForgeConfig.bind()}); os limites e comentários ficam na config de cada loader.
 */
public final class Config {
    public static Supplier<CostMode> COST_MODE = () -> CostMode.LEVELS;
    public static Supplier<Integer> COST_LEVELS = () -> 5;
    public static Supplier<Integer> COST_POINTS = () -> 100;
    public static Supplier<Integer> RESPEC_FEE_LEVELS = () -> 10;
    public static Supplier<Integer> RESPEC_REFUND_PERCENT = () -> 25;
    public static Supplier<Integer> AURA_MAX_PER_PULSE = () -> 32;
    public static Supplier<Integer> AURA_IDLE_TICKS = () -> 1200;
    public static Supplier<Double> FALL_REDUCTION_CAP = () -> 0.6;
    public static Supplier<Integer> CROSSBOW_MIN_TICKS = () -> 8;
    public static Supplier<Boolean> VEIN_REQUIRES_SNEAK = () -> true;
    public static Supplier<Double> PVP_DAMAGE_MULTIPLIER = () -> 1.0;
    public static Supplier<Integer> MAX_CLASSES = () -> 2;
    public static Supplier<Double> COMBAT_REDUCTION_CAP = () -> 0.5;
    public static Supplier<Double> DURABILITY_SAVE_CAP = () -> 0.5;
    public static Supplier<Integer> ANGLER_IDLE_TICKS = () -> 1200;

    private Config() {}
}
