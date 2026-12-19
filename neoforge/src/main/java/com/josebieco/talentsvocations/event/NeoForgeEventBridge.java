package com.josebieco.talentsvocations.event;

import com.josebieco.talentsvocations.TalentsVocations;
import com.josebieco.talentsvocations.effect.MinerEffects;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

/**
 * Traduz os eventos do NeoForge para os eventos comuns ({@link ModEvents}) e devolve o que os handlers mudaram.
 * Mesmas prioridades do Forge. Diferenças de API do NeoForge:
 * LivingAttack + LivingHurt viram um só LivingIncomingDamageEvent (antes da armadura), o XP do minério sai no
 * BlockDropsEvent, e a chance de a bigorna quebrar vem do mixin AnvilMenuBreakMixin.
 */
@EventBusSubscriber(modid = TalentsVocations.MODID)
public final class NeoForgeEventBridge {

    private NeoForgeEventBridge() {}

    // ---- dano e morte

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onIncomingDamage(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (ModEvents.post(new LivingAttackEvent(event.getEntity(), event.getSource(), event.getAmount()))) {
            event.setCanceled(true);
            return;
        }
        LivingHurtEvent common = new LivingHurtEvent(event.getEntity(), event.getSource(), event.getAmount());
        if (ModEvents.post(common)) event.setCanceled(true);
        event.setAmount(common.getAmount());
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onDeath(net.neoforged.neoforge.event.entity.living.LivingDeathEvent event) {
        if (ModEvents.post(new LivingDeathEvent(event.getEntity(), event.getSource()))) event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onTrample(net.neoforged.neoforge.event.level.BlockEvent.FarmlandTrampleEvent event) {
        if (ModEvents.post(new BlockEvent.FarmlandTrampleEvent(event.getEntity()))) event.setCanceled(true);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onDamage(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Pre event) {
        ModEvents.post(new LivingDamageEvent(event.getEntity(), event.getSource(), event.getNewDamage()));
    }

    @SubscribeEvent
    public static void onFall(net.neoforged.neoforge.event.entity.living.LivingFallEvent event) {
        LivingFallEvent common = new LivingFallEvent(event.getEntity(), event.getDistance(), event.getDamageMultiplier());
        ModEvents.post(common);
        event.setDistance(common.getDistance());
        event.setDamageMultiplier(common.getDamageMultiplier());
    }

    @SubscribeEvent
    public static void onKnockBack(net.neoforged.neoforge.event.entity.living.LivingKnockBackEvent event) {
        LivingKnockBackEvent common = new LivingKnockBackEvent(event.getEntity(), event.getStrength());
        ModEvents.post(common);
        event.setStrength(common.getStrength());
    }

    @SubscribeEvent
    public static void onDrops(net.neoforged.neoforge.event.entity.living.LivingDropsEvent event) {
        ModEvents.post(new LivingDropsEvent(event.getEntity(), event.getSource(), event.getDrops()));
    }

    @SubscribeEvent
    public static void onShieldBlock(net.neoforged.neoforge.event.entity.living.LivingShieldBlockEvent event) {
        if (event.getBlocked()) ModEvents.post(new ShieldBlockEvent(event.getEntity(), event.getBlockedDamage()));
    }

    @SubscribeEvent
    public static void onCritical(net.neoforged.neoforge.event.entity.player.CriticalHitEvent event) {
        CriticalHitEvent common = new CriticalHitEvent(event.getEntity(), event.getTarget(), event.getDamageMultiplier(), event.isVanillaCritical());
        ModEvents.post(common);
        event.setDamageMultiplier(common.getDamageModifier());
    }

    @SubscribeEvent
    public static void onAttackEntity(net.neoforged.neoforge.event.entity.player.AttackEntityEvent event) {
        ModEvents.post(new AttackEntityEvent(event.getEntity(), event.getTarget()));
    }

    // ---- entidades

    @SubscribeEvent
    public static void onJoin(net.neoforged.neoforge.event.entity.EntityJoinLevelEvent event) {
        ModEvents.post(new EntityJoinLevelEvent(event.getEntity(), event.getLevel(), event.loadedFromDisk()));
    }

    @SubscribeEvent
    public static void onMount(net.neoforged.neoforge.event.entity.EntityMountEvent event) {
        ModEvents.post(new EntityMountEvent(event.getEntityMounting(), event.getEntityBeingMounted(), event.isMounting()));
    }

    @SubscribeEvent
    public static void onImpact(net.neoforged.neoforge.event.entity.ProjectileImpactEvent event) {
        ModEvents.post(new ProjectileImpactEvent(event.getProjectile(), event.getRayTraceResult()));
    }

    @SubscribeEvent
    public static void onEffectAdded(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Added event) {
        ModEvents.post(new MobEffectEvent.Added(event.getEntity(), event.getEffectInstance()));
    }

    @SubscribeEvent
    public static void onTame(net.neoforged.neoforge.event.entity.living.AnimalTameEvent event) {
        ModEvents.post(new AnimalTameEvent(event.getAnimal(), event.getTamer()));
    }

    @SubscribeEvent
    public static void onBabySpawn(net.neoforged.neoforge.event.entity.living.BabyEntitySpawnEvent event) {
        ModEvents.post(new BabyEntitySpawnEvent(event.getParentA(), event.getParentB(), event.getChild(), event.getCausedByPlayer()));
    }

    // ---- uso de itens

    @SubscribeEvent
    public static void onUseStart(net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent.Start event) {
        LivingEntityUseItemEvent.Start common = new LivingEntityUseItemEvent.Start(event.getEntity(), event.getItem(), event.getDuration());
        ModEvents.post(common);
        event.setDuration(common.getDuration());
    }

    @SubscribeEvent
    public static void onUseTick(net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent.Tick event) {
        LivingEntityUseItemEvent.Tick common = new LivingEntityUseItemEvent.Tick(event.getEntity(), event.getItem(), event.getDuration());
        ModEvents.post(common);
        event.setDuration(common.getDuration());
    }

    @SubscribeEvent
    public static void onUseFinish(net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent.Finish event) {
        ModEvents.post(new LivingEntityUseItemEvent.Finish(event.getEntity(), event.getItem()));
    }

    @SubscribeEvent
    public static void onLoose(net.neoforged.neoforge.event.entity.player.ArrowLooseEvent event) {
        ModEvents.post(new ArrowLooseEvent(event.getEntity(), event.getBow(), event.getLevel()));
    }

    // ---- blocos

    @SubscribeEvent
    public static void onBreak(net.neoforged.neoforge.event.level.block.BreakBlockEvent event) {
        ModEvents.post(new BlockEvent.BreakEvent((Level) event.getLevel(), event.getPos(), event.getState(), event.getPlayer(), 0,
                event.isCanceled() ? Result.DENY : Result.DEFAULT));
    }

    @SubscribeEvent
    public static void onBlockDrops(net.neoforged.neoforge.event.level.BlockDropsEvent event) {
        if (event.getBreaker() instanceof ServerPlayer player) {
            event.setDroppedExperience(MinerEffects.oreXp(player, event.getState(), event.getDroppedExperience()));
        }
    }

    @SubscribeEvent
    public static void onBreakSpeed(net.neoforged.neoforge.event.entity.player.PlayerEvent.BreakSpeed event) {
        PlayerEvent.BreakSpeed common = new PlayerEvent.BreakSpeed(event.getEntity(), event.getState(), event.getNewSpeed());
        ModEvents.post(common);
        event.setNewSpeed(common.getNewSpeed());
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onPlace(net.neoforged.neoforge.event.level.BlockEvent.EntityPlaceEvent event) {
        if (event.isCanceled()) return;
        if (event instanceof net.neoforged.neoforge.event.level.BlockEvent.EntityMultiPlaceEvent multi) {
            ModEvents.post(new BlockEvent.EntityMultiPlaceEvent(multi.getEntity(), multi.getPlacedBlock()));
        } else {
            ModEvents.post(new BlockEvent.EntityPlaceEvent(event.getEntity(), event.getPlacedBlock()));
        }
    }

    @SubscribeEvent
    public static void onBonemeal(net.neoforged.neoforge.event.entity.player.BonemealEvent event) {
        if (event.getPlayer() == null) return;
        ModEvents.post(new BonemealEvent(event.getPlayer(), event.getLevel(), event.getPos(), event.getState(), event.getStack()));
    }

    @SubscribeEvent
    public static void onRightClickBlock(net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.RightClickBlock event) {
        ModEvents.post(new PlayerInteractEvent.RightClickBlock(event.getEntity(), event.getHand(), event.getPos(), event.getItemStack()));
    }

    @SubscribeEvent
    public static void onEntityInteract(net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.EntityInteract event) {
        ModEvents.post(new PlayerInteractEvent.EntityInteractSpecific(event.getEntity(), event.getHand(), event.getTarget()));
    }

    // ---- profissões

    @SubscribeEvent
    public static void onFished(net.neoforged.neoforge.event.entity.player.ItemFishedEvent event) {
        ModEvents.post(new ItemFishedEvent(event.getEntity(), event.getDrops()));
    }

    @SubscribeEvent
    public static void onSmelted(net.neoforged.neoforge.event.entity.player.PlayerEvent.ItemSmeltedEvent event) {
        ModEvents.post(new PlayerEvent.ItemSmeltedEvent(event.getEntity(), event.getSmelting()));
    }

    @SubscribeEvent
    public static void onCrafted(net.neoforged.neoforge.event.entity.player.PlayerEvent.ItemCraftedEvent event) {
        ModEvents.post(new PlayerEvent.ItemCraftedEvent(event.getEntity(), event.getCrafting()));
    }

    @SubscribeEvent
    public static void onBrewed(net.neoforged.neoforge.event.brewing.PlayerBrewedPotionEvent event) {
        ModEvents.post(new PlayerBrewedPotionEvent(event.getEntity(), event.getStack()));
    }

    @SubscribeEvent
    public static void onEnchantLevel(net.neoforged.neoforge.event.enchanting.EnchantmentLevelSetEvent event) {
        EnchantmentLevelSetEvent common = new EnchantmentLevelSetEvent(event.getLevel(), event.getEnchantRow(), event.getPower(),
                event.getItem(), event.getOriginalLevel(), event.getEnchantLevel());
        ModEvents.post(common);
        event.setEnchantLevel(common.getEnchantLevel());
    }

    @SubscribeEvent
    public static void onTrade(net.neoforged.neoforge.event.entity.player.TradeWithVillagerEvent event) {
        ModEvents.post(new TradeWithVillagerEvent(event.getEntity(), event.getMerchantOffer(), event.getAbstractVillager()));
    }

    @SubscribeEvent
    public static void onSpawnPhantoms(net.neoforged.neoforge.event.entity.player.PlayerSpawnPhantomsEvent event) {
        PlayerSpawnPhantomsEvent common = new PlayerSpawnPhantomsEvent(event.getEntity(), Result.DEFAULT);
        ModEvents.post(common);
        if (common.getResult().isDenied()) {
            event.setResult(net.neoforged.neoforge.event.entity.player.PlayerSpawnPhantomsEvent.Result.DENY);
        }
    }

    // ---- jogador e servidor

    @SubscribeEvent
    public static void onClone(net.neoforged.neoforge.event.entity.player.PlayerEvent.Clone event) {
        ModEvents.post(new PlayerEvent.Clone(event.getEntity(), event.getOriginal()));
    }

    @SubscribeEvent
    public static void onLoggedIn(net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent event) {
        ModEvents.post(new PlayerEvent.PlayerLoggedInEvent(event.getEntity()));
    }

    @SubscribeEvent
    public static void onLoggedOut(net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent event) {
        ModEvents.post(new PlayerEvent.PlayerLoggedOutEvent(event.getEntity()));
    }

    @SubscribeEvent
    public static void onRespawn(net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerRespawnEvent event) {
        ModEvents.post(new PlayerEvent.PlayerRespawnEvent(event.getEntity(), event.isEndConquered()));
    }

    @SubscribeEvent
    public static void onChangedDimension(net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerChangedDimensionEvent event) {
        ModEvents.post(new PlayerEvent.PlayerChangedDimensionEvent(event.getEntity()));
    }

    @SubscribeEvent
    public static void onDatapackSync(net.neoforged.neoforge.event.OnDatapackSyncEvent event) {
        ModEvents.post(new OnDatapackSyncEvent(event.getRelevantPlayers().toList(), event.getPlayer()));
    }

    @SubscribeEvent
    public static void onPlayerTickPre(net.neoforged.neoforge.event.tick.PlayerTickEvent.Pre event) {
        ModEvents.post(new TickEvent.PlayerTickEvent.Pre(event.getEntity()));
    }

    @SubscribeEvent
    public static void onPlayerTickPost(net.neoforged.neoforge.event.tick.PlayerTickEvent.Post event) {
        ModEvents.post(new TickEvent.PlayerTickEvent.Post(event.getEntity()));
    }

    @SubscribeEvent
    public static void onServerTick(net.neoforged.neoforge.event.tick.ServerTickEvent.Post event) {
        ModEvents.post(new TickEvent.ServerTickEvent.Post(event.getServer()));
    }

    @SubscribeEvent
    public static void onServerStopped(net.neoforged.neoforge.event.server.ServerStoppedEvent event) {
        ModEvents.post(new ServerStoppedEvent(event.getServer()));
    }
}
