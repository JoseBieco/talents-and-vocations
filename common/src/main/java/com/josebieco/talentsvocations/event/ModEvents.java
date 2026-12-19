package com.josebieco.talentsvocations.event;

import com.josebieco.talentsvocations.effect.ActivityEffects;
import com.josebieco.talentsvocations.effect.ActivityTracker;
import com.josebieco.talentsvocations.effect.AnglerEffects;
import com.josebieco.talentsvocations.effect.ArcherEffects;
import com.josebieco.talentsvocations.effect.ArtisanEffects;
import com.josebieco.talentsvocations.effect.BuilderEffects;
import com.josebieco.talentsvocations.effect.CombatReduction;
import com.josebieco.talentsvocations.effect.CommonEffects;
import com.josebieco.talentsvocations.effect.ExplorerEffects;
import com.josebieco.talentsvocations.effect.FarmerEffects;
import com.josebieco.talentsvocations.effect.MinerEffects;
import com.josebieco.talentsvocations.effect.NextTick;
import com.josebieco.talentsvocations.effect.StillTracker;
import com.josebieco.talentsvocations.effect.TamerEffects;
import com.josebieco.talentsvocations.effect.WarriorEffects;
import com.josebieco.talentsvocations.effect.pet.GolemBuilders;
import com.josebieco.talentsvocations.effect.pet.PetScan;
import com.josebieco.talentsvocations.effect.pet.PetSync;
import com.josebieco.talentsvocations.event.PlayerEvents;

/**
 * Chama os handlers de cada evento comum, na mesma ordem de prioridade que o Forge usava. Cada loader traduz o evento
 * nativo, chama {@code post} e devolve ao jogo o que os handlers mudaram (dano, velocidade, duração...).
 */
public final class ModEvents {

    private ModEvents() {}

    public static void post(AnimalTameEvent event) {
        PetSync.onTame(event);
    }

    public static void post(AnvilRepairEvent event) {
        ActivityEffects.onAnvilRepair(event);
        ArtisanEffects.onAnvilRepair(event);
    }

    public static void post(ArrowLooseEvent event) {
        ArcherEffects.onLoose(event);
    }

    public static void post(AttackEntityEvent event) {
        WarriorEffects.onAttack(event);
    }

    public static void post(BabyEntitySpawnEvent event) {
        ActivityEffects.onBabySpawn(event);
        FarmerEffects.onBabySpawn(event);
    }

    public static void post(BlockEvent.BreakEvent event) {
        ActivityEffects.onBlockBreak(event);
        BuilderEffects.onBlockBreak(event);
        FarmerEffects.onBlockBreak(event);
        MinerEffects.onBlockBreak(event);
    }

    public static void post(BlockEvent.EntityMultiPlaceEvent event) {
        BuilderEffects.onMultiBlockPlace(event); // prioridade LOWEST no Forge
    }

    public static void post(BlockEvent.EntityPlaceEvent event) {
        ActivityEffects.onBlockPlace(event);
        BuilderEffects.onBlockPlace(event); // prioridade LOWEST no Forge
    }

    public static void post(BonemealEvent event) {
        FarmerEffects.onBonemeal(event);
    }

    public static void post(CriticalHitEvent event) {
        WarriorEffects.onCritical(event);
    }

    public static void post(EnchantmentLevelSetEvent event) {
        ArtisanEffects.onEnchantmentLevelSet(event);
    }

    public static void post(EntityJoinLevelEvent event) {
        ActivityEffects.onArrowJoin(event);
        ArcherEffects.onJoin(event);
        ExplorerEffects.onRocketJoin(event);
        GolemBuilders.onJoin(event);
        PetSync.onJoin(event);
    }

    public static void post(EntityMountEvent event) {
        ExplorerEffects.onMount(event);
    }

    public static void post(ItemFishedEvent event) {
        ActivityEffects.onFished(event);
    }

    public static void post(LivingDamageEvent event) {
        CommonEffects.onDamage(event);
        PetScan.onDamage(event); // prioridade LOWEST no Forge
    }

    /** Retorna true se a morte foi cancelada (o loader deve impedir a morte). */
    public static boolean post(LivingDeathEvent event) {
        if (TamerEffects.onDeath(event)) return true; // prioridade HIGHEST no Forge
        ActivityEffects.onDeath(event);
        ArcherEffects.onDeath(event);
        WarriorEffects.onDeath(event);
        return false;
    }

    public static void post(LivingDropsEvent event) {
        FarmerEffects.onDrops(event);
    }

    public static void post(LivingEntityUseItemEvent.Finish event) {
        ActivityEffects.onFinishUsing(event);
        ArtisanEffects.onFinishUsing(event);
        CommonEffects.onFinishUsing(event);
    }

    public static void post(LivingEntityUseItemEvent.Start event) {
        ArcherEffects.onUseStart(event);
    }

    public static void post(LivingEntityUseItemEvent.Tick event) {
        ArcherEffects.onUseTick(event);
    }

    public static void post(LivingFallEvent event) {
        ExplorerEffects.onFall(event);
        TamerEffects.onMountFall(event);
    }

    /** Retorna true se o dano foi cancelado. Quem cancela interrompe os handlers seguintes, como no Forge. */
    public static boolean post(LivingHurtEvent event) {
        CombatReduction.onHurt(event); // prioridade HIGH no Forge
        if (CommonEffects.onHurt(event)) return true;
        ActivityEffects.onHurt(event);
        AnglerEffects.onHurt(event);
        ArcherEffects.onHurt(event);
        BuilderEffects.onHurt(event);
        MinerEffects.onHurt(event);
        WarriorEffects.onHurt(event);
        return false;
    }

    /** Retorna true se o ataque foi cancelado (o alvo não recebe o golpe). */
    public static boolean post(LivingAttackEvent event) {
        return TamerEffects.onAttacked(event) || WarriorEffects.onAttacked(event);
    }

    /** Retorna true se o pisoteio da terra arada foi cancelado. */
    public static boolean post(BlockEvent.FarmlandTrampleEvent event) {
        return FarmerEffects.onTrample(event);
    }

    public static void post(LivingKnockBackEvent event) {
        WarriorEffects.onKnockBack(event);
    }

    public static void post(MobEffectEvent.Added event) {
        AnglerEffects.onEffectAdded(event);
        CommonEffects.onEffectAdded(event);
    }

    public static void post(OnDatapackSyncEvent event) {
        PlayerEvents.onDatapackSync(event);
    }

    public static void post(PlayerBrewedPotionEvent event) {
        ActivityEffects.onBrewed(event);
    }

    public static void post(PlayerEvent.BreakSpeed event) {
        ActivityEffects.onBreakSpeed(event);
        BuilderEffects.onBreakSpeed(event);
        MinerEffects.onBreakSpeed(event);
        WarriorEffects.onBreakSpeed(event);
    }

    public static void post(PlayerEvent.Clone event) {
        PlayerEvents.onPlayerCloned(event);
    }

    public static void post(PlayerEvent.ItemCraftedEvent event) {
        BuilderEffects.onItemCrafted(event);
    }

    public static void post(PlayerEvent.ItemSmeltedEvent event) {
        ActivityEffects.onSmelted(event);
    }

    public static void post(PlayerEvent.PlayerChangedDimensionEvent event) {
        PlayerEvents.onChangedDimension(event);
    }

    public static void post(PlayerEvent.PlayerLoggedInEvent event) {
        PlayerEvents.onLoggedIn(event);
    }

    public static void post(PlayerEvent.PlayerLoggedOutEvent event) {
        ActivityEffects.onLoggedOut(event);
        PlayerEvents.onLoggedOut(event);
    }

    public static void post(PlayerEvent.PlayerRespawnEvent event) {
        PlayerEvents.onRespawn(event);
    }

    public static void post(PlayerInteractEvent.EntityInteractSpecific event) {
        FarmerEffects.onEntityInteract(event);
        PetSync.onInteract(event);
    }

    public static void post(PlayerInteractEvent.RightClickBlock event) {
        BuilderEffects.onRightClickBlock(event);
        FarmerEffects.onRightClickBlock(event);
        GolemBuilders.onRightClickBlock(event);
    }

    public static void post(PlayerSpawnPhantomsEvent event) {
        ExplorerEffects.onSpawnPhantoms(event);
    }

    public static void post(ProjectileImpactEvent event) {
        ArcherEffects.onImpact(event);
    }

    public static void post(ServerStoppedEvent event) {
        ActivityTracker.onServerStopped(event);
        BuilderEffects.onServerStopped(event);
        FarmerEffects.onServerStopped(event);
        NextTick.onServerStopped(event);
        GolemBuilders.onServerStopped(event);
        PetScan.onServerStopped(event);
    }

    public static void post(ShieldBlockEvent event) {
        WarriorEffects.onShieldBlock(event);
    }

    public static void post(TickEvent.PlayerTickEvent.Post event) {
        ActivityEffects.onPlayerTick(event);
        ActivityTracker.onPlayerTick(event);
        AnglerEffects.onPlayerTick(event);
        ArtisanEffects.onPlayerTick(event);
        CommonEffects.onPlayerTick(event);
        FarmerEffects.onPlayerTick(event);
        MinerEffects.onPlayerTick(event);
        PetScan.onPlayerTick(event);
        PlayerEvents.onPlayerTick(event);
    }

    public static void post(TickEvent.PlayerTickEvent.Pre event) {
        StillTracker.onPlayerTick(event);
    }

    public static void post(TickEvent.ServerTickEvent.Post event) {
        com.josebieco.talentsvocations.TalentsVocations.auditMixinsOnce();
        NextTick.onServerTick(event);
    }

    public static void post(TradeWithVillagerEvent event) {
        ActivityEffects.onTrade(event);
        ArtisanEffects.onTrade(event);
    }
}
