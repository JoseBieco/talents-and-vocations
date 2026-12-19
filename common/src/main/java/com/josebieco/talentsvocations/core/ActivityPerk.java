package com.josebieco.talentsvocations.core;

/**
 * Uma opção de um marco de atividade. A maioria é genérica (o {@link Effect} diz o que faz); {@link Flag} marca as que
 * têm código próprio, achado pela chave ({@link #key()}).
 */
public record ActivityPerk(Activity activity, int milestone, int option, String icon, Effect effect) {

    /** Bônus que somam entre si dentro da mesma atividade (ex.: 0.2 + 0.15 de chance de item extra). */
    public enum Stat {
        /** XP da própria barra: +valor (0.5 = +50%). */
        XP_BOOST,
        /** Chance de rendimento extra na ação da atividade (tronco, minério, peixe, filhote...). */
        DROP,
        /** Chance de não gastar durabilidade da ferramenta da atividade. */
        DURABILITY,
        POTION_DURATION, ANVIL_DISCOUNT, LAPIS_KEEP, TRADE_DISCOUNT, ARROW_SAVE, ARROW_DAMAGE, SPRINT_SAVE, BLOCK_REFUND
    }

    public sealed interface Effect permits StatBonus, AttributeBonus, PotionOnAction, OrbsOnAction, Flag {}

    public record StatBonus(Stat stat, double value) implements Effect {}

    /** Modificador de atributo permanente enquanto a opção estiver escolhida. */
    public record AttributeBonus(AttributeBonuses.Attr attribute, AttributeBonuses.Op op, double value) implements Effect {}

    /** A cada ação que dá XP na atividade, com {@code chance}, aplica o efeito (id vanilla) por {@code seconds}. */
    public record PotionOnAction(String effectId, int seconds, int amplifier, double chance) implements Effect {}

    /** A cada ação que dá XP na atividade, com {@code chance}, solta {@code amount} de XP vanilla em orbes. */
    public record OrbsOnAction(double chance, int amount) implements Effect {}

    /** Comportamento próprio, implementado onde a atividade acontece. */
    public record Flag() implements Effect {}

    /** Chave de tradução e de escolha: "mining_20_1". O nome traduzido é a chave com prefixo "talentsvocations.perk.". */
    public String key() {
        return activity.id() + "_" + milestone + "_" + option;
    }
}
