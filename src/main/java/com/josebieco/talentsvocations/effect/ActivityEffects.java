package com.josebieco.talentsvocations.effect;

import com.josebieco.talentsvocations.TalentsVocations;
import com.josebieco.talentsvocations.capability.SkillAccess;
import com.josebieco.talentsvocations.core.Activity;
import com.josebieco.talentsvocations.core.ActivityPerk;
import com.josebieco.talentsvocations.core.ActivityPerk.Stat;
import com.josebieco.talentsvocations.core.ActivityPerks;
import com.josebieco.talentsvocations.server.TalentActions;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.Tags;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.brewing.PlayerBrewedPotionEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.BabyEntitySpawnEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.AnvilRepairEvent;
import net.minecraftforge.event.entity.player.ItemFishedEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.TradeWithVillagerEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Ganho de XP das barras de atividade e efeitos das opções dos marcos ({@link ActivityPerks}). Sem anti-farm por
 * enquanto. Bônus que mexem em código vanilla ficam nos hooks: Exploração (ExhaustionHooks), Encantamento
 * (AnvilHooks, EnchantmentMenuMixin), Comércio (TradeHooks), Construção (BuilderEffects.maybeRefund) e durabilidade
 * (DurabilityHooks).
 */
@Mod.EventBusSubscriber(modid = TalentsVocations.MODID)
public final class ActivityEffects {

    private static final int XP_LOG = 2;
    private static final int XP_ORE = 6;
    private static final int XP_DIG = 1;
    private static final int XP_CROP = 2;
    private static final int XP_BREED = 10;
    private static final int XP_FISH = 8;
    private static final int XP_COOK = 2;
    private static final int XP_BREW = 4;
    private static final int XP_ANVIL = 4;
    private static final int XP_ENCHANT_PER_LAPIS = 4;
    private static final int XP_TRADE = 3;
    private static final int XP_PLACE = 1;
    private static final int XP_NEW_BIOME = 20;
    private static final int XP_PER_WALK = 2;
    /** Blocos andados (na horizontal) para cada {@link #XP_PER_WALK}. */
    private static final double WALK_STEP = 64;
    /** Acima disso em 1 s é teleporte/portal: não conta. */
    private static final double MAX_WALK_PER_SECOND = 40;

    /** Último ponto e distância acumulada por jogador (só em memória; perder no logout é aceitável). */
    private static final Map<UUID, Vec3> LAST_POS = new HashMap<>();
    private static final Map<UUID, Double> WALKED = new HashMap<>();

    private ActivityEffects() {}

    // ---- Leitura das escolhas ----------------------------------------------------------------------------------

    /** Se o jogador escolheu a opção do marco. Funciona nos dois lados. */
    public static boolean has(Player player, Activity activity, int milestone, int option) {
        return Talents.perk(player, activity, milestone, option);
    }

    /** Soma de um {@link Stat} nas opções escolhidas da atividade. Funciona nos dois lados. */
    public static double stat(Player player, Activity activity, Stat stat) {
        return ActivityPerks.stat(activity, stat, key -> Talents.activityChoice(player, key));
    }

    private static boolean roll(Player player, double chance) {
        return chance > 0 && player.getRandom().nextDouble() < chance;
    }

    private static void give(ServerPlayer player, ItemStack stack) {
        if (!player.addItem(stack)) player.spawnAtLocation(player.level(), stack);
    }

    /** XP de combate/arqueirismo: metade da vida máxima, mínimo 2. */
    private static int killXp(LivingEntity dead) {
        return Math.max(2, Math.round(dead.getMaxHealth() / 2));
    }

    /**
     * Chamado a cada ação que dá XP na atividade (por TalentActions.gainActivityXp): efeitos de poção e orbes de XP
     * vanilla das opções escolhidas.
     */
    public static void onAction(ServerPlayer player, Activity activity) {
        for (ActivityPerk perk : ActivityPerks.chosen(activity, key -> Talents.activityChoice(player, key))) {
            if (perk.effect() instanceof ActivityPerk.PotionOnAction p && roll(player, p.chance())) {
                BuiltInRegistries.MOB_EFFECT.get(Identifier.withDefaultNamespace(p.effectId())).ifPresent(effect ->
                        player.addEffect(new MobEffectInstance(effect, p.seconds() * 20, p.amplifier())));
            } else if (perk.effect() instanceof ActivityPerk.OrbsOnAction o && roll(player, o.chance())) {
                ExperienceOrb.award(player.level(), player.position(), o.amount());
            }
        }
    }

    // ---- Blocos ------------------------------------------------------------------------------------------------

    /** Lenhador (troncos), Mineração (minérios), Agricultura (plantas maduras) e Escavação (blocos de pá, com pá). */
    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        if (!(event.getPlayer() instanceof ServerPlayer player) || event.getResult().isDenied()) return;
        BlockState state = event.getState();
        BlockPos pos = event.getPos();
        ServerLevel level = player.level();
        Activity activity;
        if (state.is(BlockTags.LOGS)) {
            activity = Activity.WOODCUTTING;
            TalentActions.gainActivityXp(player, activity, XP_LOG);
        } else if (state.is(Tags.Blocks.ORES)) {
            activity = Activity.MINING;
            TalentActions.gainActivityXp(player, activity, XP_ORE);
            // Sorte de Garimpeiro: 3% de diamante.
            if (has(player, activity, 50, 1) && roll(player, 0.03)) Block.popResource(level, pos, new ItemStack(Items.DIAMOND));
        } else if (FarmerEffects.isMatureCrop(state)) {
            activity = Activity.FARMING;
            TalentActions.gainActivityXp(player, activity, XP_CROP);
            harvestPerks(player, level, pos);
        } else if (state.is(BlockTags.MINEABLE_WITH_SHOVEL) && player.getMainHandItem().is(ItemTags.SHOVELS)) {
            activity = Activity.DIGGING;
            TalentActions.gainActivityXp(player, activity, XP_DIG);
            // Peneira (10), Garimpo (20) e Arqueólogo (50).
            if (state.is(Blocks.GRAVEL) && has(player, activity, 10, 1) && roll(player, 0.2)) Block.popResource(level, pos, new ItemStack(Items.FLINT));
            if (has(player, activity, 20, 1) && roll(player, 0.04)) Block.popResource(level, pos, new ItemStack(Items.GOLD_NUGGET));
            if (has(player, activity, 50, 0) && roll(player, 0.02)) Block.popResource(level, pos, new ItemStack(Items.EMERALD));
        } else {
            return;
        }
        if (roll(player, stat(player, activity, Stat.DROP))) {
            List<ItemStack> drops = Block.getDrops(state, level, pos, level.getBlockEntity(pos), player, player.getMainHandItem());
            if (!drops.isEmpty()) Block.popResource(level, pos, drops.get(player.getRandom().nextInt(drops.size())).copyWithCount(1));
        }
    }

    /** Agricultura: Colheita Farta (20), Celeiro (40) e Toque Verde (50). */
    private static void harvestPerks(ServerPlayer player, ServerLevel level, BlockPos pos) {
        Activity a = Activity.FARMING;
        if (has(player, a, 20, 1)) {
            FoodData food = player.getFoodData();
            food.setFoodLevel(Math.min(20, food.getFoodLevel() + 1));
        }
        if (has(player, a, 40, 1) && roll(player, 0.3)) Block.popResource(level, pos, new ItemStack(Items.BONE_MEAL));
        if (has(player, a, 50, 0)) {
            for (BlockPos near : BlockPos.betweenClosed(pos.offset(-1, 0, -1), pos.offset(1, 0, 1))) {
                if (near.equals(pos)) continue;
                BlockState s = level.getBlockState(near);
                if (s.getBlock() instanceof CropBlock crop && !crop.isMaxAge(s)) {
                    level.setBlockAndUpdate(near, crop.getStateForAge(crop.getAge(s) + 1));
                }
            }
        }
    }

    /** Mineração (picareta +15%) e Machado Afiado (machado +30% em troncos). Roda nos dois lados. */
    @SubscribeEvent
    public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        Player player = event.getEntity();
        ItemStack tool = player.getMainHandItem();
        if (tool.is(ItemTags.PICKAXES) && has(player, Activity.MINING, 10, 1)) {
            event.setNewSpeed(event.getNewSpeed() * 1.15f);
        }
        if (tool.is(ItemTags.AXES) && event.getState().is(BlockTags.LOGS) && has(player, Activity.WOODCUTTING, 40, 0)) {
            event.setNewSpeed(event.getNewSpeed() * 1.3f);
        }
    }

    /** Construção: cada bloco colocado. O bônus (bloco devolvido) fica em BuilderEffects.maybeRefund. */
    @SubscribeEvent
    public static void onBlockPlace(BlockEvent.EntityPlaceEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) TalentActions.gainActivityXp(player, Activity.BUILDING, XP_PLACE);
    }

    /** Chance de não gastar durabilidade da ferramenta da atividade (DurabilityHooks). */
    public static double toolSave(ServerPlayer player, ItemStack stack) {
        Activity activity;
        if (stack.is(ItemTags.AXES)) activity = Activity.WOODCUTTING;
        else if (stack.is(ItemTags.PICKAXES)) activity = Activity.MINING;
        else if (stack.is(ItemTags.SHOVELS)) activity = Activity.DIGGING;
        else if (stack.is(ItemTags.HOES)) activity = Activity.FARMING;
        else if (stack.is(ItemTags.SWORDS)) activity = Activity.COMBAT;
        else if (stack.is(Items.FISHING_ROD)) activity = Activity.FISHING;
        else if (stack.getItem() instanceof BowItem || stack.getItem() instanceof CrossbowItem) activity = Activity.ARCHERY;
        else return 0;
        return stat(player, activity, Stat.DURABILITY);
    }

    // ---- Criaturas ---------------------------------------------------------------------------------------------

    /** Criação: filhote extra, Crescimento Rápido (30) e Amor em Dobro (50). */
    @SubscribeEvent
    public static void onBabySpawn(BabyEntitySpawnEvent event) {
        if (!(event.getCausedByPlayer() instanceof ServerPlayer player)) return;
        Activity a = Activity.HUSBANDRY;
        TalentActions.gainActivityXp(player, a, XP_BREED);
        if (!(event.getParentA() instanceof Animal pa) || !(event.getParentB() instanceof Animal pb)) return;
        AgeableMob child = event.getChild();
        if (child != null && roll(player, stat(player, a, Stat.DROP))) FarmerEffects.spawnExtraBaby(player.level(), pa, pb);
        if (child != null && has(player, a, 30, 1)) child.setAge(child.getAge() / 2);
        if (has(player, a, 50, 1)) {
            // O vanilla só põe a espera dos pais depois do evento.
            NextTick.schedule(() -> {
                pa.setAge(pa.getAge() / 2);
                pb.setAge(pb.getAge() / 2);
            });
        }
    }

    /** Combate: monstros mortos pelo jogador (Sede de Sangue cura). Arqueirismo: criatura morta por flecha dele. */
    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        if (!(event.getSource().getEntity() instanceof ServerPlayer player)) return;
        LivingEntity dead = event.getEntity();
        if (dead instanceof Enemy) {
            TalentActions.gainActivityXp(player, Activity.COMBAT, killXp(dead));
            if (has(player, Activity.COMBAT, 40, 0)) player.heal(2);
        }
        if (dead instanceof Mob && event.getSource().getDirectEntity() instanceof AbstractArrow) {
            TalentActions.gainActivityXp(player, Activity.ARCHERY, killXp(dead));
        }
    }

    /** Arqueirismo: dano extra das flechas do jogador. */
    @SubscribeEvent
    public static void onHurt(LivingHurtEvent event) {
        if (!(event.getSource().getDirectEntity() instanceof AbstractArrow arrow) || arrow instanceof ThrownTrident) return;
        if (!(arrow.getOwner() instanceof ServerPlayer player)) return;
        double bonus = stat(player, Activity.ARCHERY, Stat.ARROW_DAMAGE);
        if (bonus > 0) event.setAmount((float) (event.getAmount() * (1 + bonus)));
    }

    /** Arqueirismo: chance de devolver a flecha atirada com arco ou besta. */
    @SubscribeEvent
    public static void onArrowJoin(EntityJoinLevelEvent event) {
        if (event.loadedFromDisk() || event.getLevel().isClientSide()) return;
        if (!(event.getEntity() instanceof AbstractArrow arrow) || arrow instanceof ThrownTrident) return;
        if (!(arrow.getOwner() instanceof ServerPlayer player) || player.hasInfiniteMaterials()) return;
        // Pickup ALLOWED: a flecha foi gasta de verdade (Infinidade, criativo e a Aljava Econômica do Arqueiro mudam isso).
        if (arrow.pickup != AbstractArrow.Pickup.ALLOWED) return;
        ItemStack weapon = arrow.getWeaponItem();
        if (weapon == null || !(weapon.getItem() instanceof BowItem || weapon.getItem() instanceof CrossbowItem)) return;
        if (!roll(player, stat(player, Activity.ARCHERY, Stat.ARROW_SAVE))) return;
        give(player, arrow.getPickupItemStackOrigin().copyWithCount(1));
        arrow.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
    }

    // ---- Itens -------------------------------------------------------------------------------------------------

    private static final List<Item> SEA_TREASURE = List.of(Items.NAUTILUS_SHELL, Items.NAME_TAG, Items.SADDLE, Items.HEART_OF_THE_SEA);

    /** Pesca: cópia extra do primeiro item e Maré da Sorte (50). */
    @SubscribeEvent
    public static void onFished(ItemFishedEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        Activity a = Activity.FISHING;
        TalentActions.gainActivityXp(player, a, XP_FISH);
        if (!event.getDrops().isEmpty() && roll(player, stat(player, a, Stat.DROP))) give(player, event.getDrops().get(0).copy());
        if (has(player, a, 50, 0) && roll(player, 0.05)) {
            give(player, new ItemStack(SEA_TREASURE.get(player.getRandom().nextInt(SEA_TREASURE.size()))));
        }
    }

    /** Culinária: comida tirada da fornalha/defumador/fogueira (por unidade); chance de uma unidade extra. */
    @SubscribeEvent
    public static void onSmelted(PlayerEvent.ItemSmeltedEvent event) {
        ItemStack stack = event.getSmelting();
        if (!(event.getEntity() instanceof ServerPlayer player) || !stack.has(DataComponents.FOOD)) return;
        TalentActions.gainActivityXp(player, Activity.COOKING, XP_COOK * stack.getCount());
        if (roll(player, stat(player, Activity.COOKING, Stat.DROP))) give(player, stack.copyWithCount(1));
    }

    /** Alquimia: cada poção tirada do suporte de poções; chance de uma poção extra. */
    @SubscribeEvent
    public static void onBrewed(PlayerBrewedPotionEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        TalentActions.gainActivityXp(player, Activity.ALCHEMY, XP_BREW);
        if (roll(player, stat(player, Activity.ALCHEMY, Stat.DROP))) give(player, event.getStack().copyWithCount(1));
    }

    /** Encantamento: usar a bigorna; Bigorna Resistente (30) não deixa a bigorna estragar. */
    @SubscribeEvent
    public static void onAnvilRepair(AnvilRepairEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        TalentActions.gainActivityXp(player, Activity.ENCHANTING, XP_ANVIL);
        if (has(player, Activity.ENCHANTING, 30, 1)) event.setBreakChance(0);
    }

    /** Chamado pelo EnchantmentMenuMixin ao encantar na mesa, com o lápis gasto (1 a 3, igual aos níveis cobrados). */
    public static void enchanted(ServerPlayer player, int lapis) {
        Activity a = Activity.ENCHANTING;
        TalentActions.gainActivityXp(player, a, XP_ENCHANT_PER_LAPIS * lapis);
        // Arcanista (50): 25% de devolver todos os níveis; Erudito (40): 50% de devolver 1 nível.
        if (has(player, a, 50, 0) && roll(player, 0.25)) player.giveExperienceLevels(lapis);
        else if (has(player, a, 40, 1) && roll(player, 0.5)) player.giveExperienceLevels(1);
    }

    /** EnchantmentMenuMixin: se o lápis deste encantamento não é gasto. */
    public static boolean keepLapis(ServerPlayer player) {
        return roll(player, stat(player, Activity.ENCHANTING, Stat.LAPIS_KEEP));
    }

    /** Comércio: cada troca; item em dobro, Reabastecer (30) e Mercador Nato (50). */
    @SubscribeEvent
    public static void onTrade(TradeWithVillagerEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        Activity a = Activity.TRADING;
        TalentActions.gainActivityXp(player, a, XP_TRADE);
        MerchantOffer offer = event.getMerchantOffer();
        if (roll(player, stat(player, a, Stat.DROP))) give(player, offer.getResult().copy());
        if (has(player, a, 30, 0) && roll(player, 0.1)) offer.resetUses();
        if (has(player, a, 50, 0) && roll(player, 0.1)) give(player, new ItemStack(Items.EMERALD));
    }

    private static boolean isStew(ItemStack item) {
        return item.is(Items.MUSHROOM_STEW) || item.is(Items.RABBIT_STEW) || item.is(Items.BEETROOT_SOUP) || item.is(Items.SUSPICIOUS_STEW);
    }

    /** Bônus ao terminar de consumir: Combate (olho de aranha), Culinária e Alquimia. */
    @SubscribeEvent
    public static void onFinishUsing(LivingEntityUseItemEvent.Finish event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        ItemStack item = event.getItem();
        if (item.is(Items.SPIDER_EYE) && has(player, Activity.COMBAT, 10, 1)) player.removeEffect(MobEffects.POISON);

        FoodProperties food = item.get(DataComponents.FOOD);
        if (food != null) {
            Activity c = Activity.COOKING;
            boolean cooked = item.is(Tags.Items.FOODS_COOKED_MEAT) || item.is(Tags.Items.FOODS_COOKED_FISH);
            // Tempero Caseiro (10): assados +25% de saturação; Chef (50): qualquer comida +20%.
            double extra = (cooked && has(player, c, 10, 1) ? 0.25 : 0) + (has(player, c, 50, 0) ? 0.2 : 0);
            if (extra > 0) {
                FoodData data = player.getFoodData();
                data.setSaturation((float) Math.min(data.getSaturationLevel() + food.saturation() * extra, data.getFoodLevel()));
            }
            if (cooked && has(player, c, 30, 0)) player.heal(2);
            if (isStew(item) && has(player, c, 40, 0)) player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 0));
        }

        PotionContents potion = item.get(DataComponents.POTION_CONTENTS);
        if (potion != null && item.is(Items.POTION)) {
            Activity a = Activity.ALCHEMY;
            double duration = 1 + stat(player, a, Stat.POTION_DURATION);
            boolean master = has(player, a, 50, 0);
            for (MobEffectInstance drunk : potion.getAllEffects()) boostJustApplied(player, drunk, duration, master);
            if (has(player, a, 30, 1)) player.heal(4);
            if (has(player, a, 50, 1) && roll(player, 0.15)) give(player, item.copyWithCount(1));
        }
    }

    /**
     * Alquimia: estende a duração e, com Fórmula Mestra, sobe o nível de efeitos nível I. Só mexe no efeito ativo se
     * ele é o que a poção acabou de aplicar (não um mais longo que já existia).
     */
    private static void boostJustApplied(ServerPlayer player, MobEffectInstance drunk, double duration, boolean master) {
        MobEffectInstance current = player.getEffect(drunk.getEffect());
        if (current == null || current.isInfiniteDuration() || drunk.getDuration() <= 1) return;
        if (current.getAmplifier() != drunk.getAmplifier() || Math.abs(current.getDuration() - drunk.getDuration()) > 2) return;
        int amplifier = master && current.getAmplifier() == 0 ? 1 : current.getAmplifier();
        if (duration <= 1 && amplifier == current.getAmplifier()) return;
        player.removeEffect(drunk.getEffect());
        player.addEffect(new MobEffectInstance(drunk.getEffect(), (int) Math.round(drunk.getDuration() * duration),
                amplifier, current.isAmbient(), current.isVisible(), current.showIcon()));
    }

    // ---- Exploração e efeitos contínuos ------------------------------------------------------------------------

    /** Uma vez por segundo: distância andada, primeira visita a cada bioma e efeitos contínuos. */
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent.Post event) {
        if (!(event.player() instanceof ServerPlayer player) || player.tickCount % 20 != 0 || player.isSpectator()) return;
        // Sangue Alquímico (Alquimia 40): imune a veneno. Noites Tranquilas (Exploração 50): sem fantasmas.
        if (has(player, Activity.ALCHEMY, 40, 0)) player.removeEffect(MobEffects.POISON);
        if (has(player, Activity.EXPLORATION, 50, 1)) player.resetStat(Stats.CUSTOM.get(Stats.TIME_SINCE_REST));

        UUID id = player.getUUID();
        Vec3 now = player.position();
        Vec3 last = LAST_POS.put(id, now);
        if (last != null) {
            double dx = now.x - last.x, dz = now.z - last.z;
            double moved = Math.sqrt(dx * dx + dz * dz);
            if (moved <= MAX_WALK_PER_SECOND) {
                double total = WALKED.getOrDefault(id, 0.0) + moved;
                int steps = (int) (total / WALK_STEP);
                WALKED.put(id, total - steps * WALK_STEP);
                if (steps > 0) TalentActions.gainActivityXp(player, Activity.EXPLORATION, steps * XP_PER_WALK);
            }
        }
        player.level().getBiome(player.blockPosition()).unwrapKey().ifPresent(key -> {
            boolean first = SkillAccess.get(player).map(data -> data.visitBiome(key.identifier().toString())).orElse(false);
            if (first) TalentActions.gainActivityXp(player, Activity.EXPLORATION, XP_NEW_BIOME);
        });
    }

    @SubscribeEvent
    public static void onLoggedOut(PlayerEvent.PlayerLoggedOutEvent event) {
        LAST_POS.remove(event.getEntity().getUUID());
        WALKED.remove(event.getEntity().getUUID());
    }
}
