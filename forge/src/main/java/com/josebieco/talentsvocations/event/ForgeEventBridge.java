package com.josebieco.talentsvocations.event;

import com.josebieco.talentsvocations.TalentsVocations;
import com.josebieco.talentsvocations.capability.PlayerSkillProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.listener.Priority;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Traduz os eventos do Forge para os eventos comuns ({@link ModEvents}) e devolve ao Forge o que os handlers mudaram.
 * As prioridades seguem as que os handlers tinham quando eram listeners do Forge.
 */
@Mod.EventBusSubscriber(modid = TalentsVocations.MODID)
public final class ForgeEventBridge {

    private static final Identifier SKILL_DATA = Identifier.fromNamespaceAndPath(TalentsVocations.MODID, "skill_data");

    private ForgeEventBridge() {}

    @SubscribeEvent
    public static void onAttachCapabilities(AttachCapabilitiesEvent.Entities event) {
        if (event.getObject() instanceof Player && !event.getObject().getCapability(PlayerSkillProvider.PLAYER_SKILL).isPresent()) {
            event.addCapability(SKILL_DATA, new PlayerSkillProvider());
        }
    }

    // ---- dano e morte (canceláveis: retornar true cancela)

    @SubscribeEvent(priority = Priority.HIGH)
    public static boolean onHurt(net.minecraftforge.event.entity.living.LivingHurtEvent event) {
        LivingHurtEvent common = new LivingHurtEvent(event.getEntity(), event.getSource(), event.getAmount());
        boolean cancel = ModEvents.post(common);
        event.setAmount(common.getAmount());
        return cancel;
    }

    @SubscribeEvent
    public static boolean onAttacked(net.minecraftforge.event.entity.living.LivingAttackEvent event) {
        return ModEvents.post(new LivingAttackEvent(event.getEntity(), event.getSource(), event.getAmount()));
    }

    @SubscribeEvent(priority = Priority.HIGHEST)
    public static boolean onDeath(net.minecraftforge.event.entity.living.LivingDeathEvent event) {
        return ModEvents.post(new LivingDeathEvent(event.getEntity(), event.getSource()));
    }

    @SubscribeEvent
    public static boolean onTrample(net.minecraftforge.event.level.BlockEvent.FarmlandTrampleEvent event) {
        return ModEvents.post(new BlockEvent.FarmlandTrampleEvent(event.getEntity()));
    }

    @SubscribeEvent(priority = Priority.LOWEST)
    public static void onDamage(net.minecraftforge.event.entity.living.LivingDamageEvent event) {
        ModEvents.post(new LivingDamageEvent(event.getEntity(), event.getSource(), event.getAmount()));
    }

    @SubscribeEvent
    public static void onFall(net.minecraftforge.event.entity.living.LivingFallEvent event) {
        LivingFallEvent common = new LivingFallEvent(event.getEntity(), event.getDistance(), event.getDamageMultiplier());
        ModEvents.post(common);
        event.setDistance(common.getDistance());
        event.setDamageMultiplier(common.getDamageMultiplier());
    }

    @SubscribeEvent
    public static void onKnockBack(net.minecraftforge.event.entity.living.LivingKnockBackEvent event) {
        LivingKnockBackEvent common = new LivingKnockBackEvent(event.getEntity(), event.getStrength());
        ModEvents.post(common);
        event.setStrength(common.getStrength());
    }

    @SubscribeEvent
    public static void onDrops(net.minecraftforge.event.entity.living.LivingDropsEvent event) {
        ModEvents.post(new LivingDropsEvent(event.getEntity(), event.getSource(), event.getDrops()));
    }

    @SubscribeEvent
    public static void onShieldBlock(net.minecraftforge.event.entity.living.ShieldBlockEvent event) {
        ModEvents.post(new ShieldBlockEvent(event.getEntity(), event.getBlockedDamage()));
    }

    @SubscribeEvent
    public static void onCritical(net.minecraftforge.event.entity.player.CriticalHitEvent event) {
        CriticalHitEvent common = new CriticalHitEvent(event.getEntity(), event.getTarget(), event.getDamageModifier(), event.isVanillaCritical());
        ModEvents.post(common);
        event.setDamageModifier(common.getDamageModifier());
    }

    @SubscribeEvent
    public static void onAttackEntity(net.minecraftforge.event.entity.player.AttackEntityEvent event) {
        ModEvents.post(new AttackEntityEvent(event.getEntity(), event.getTarget()));
    }

    // ---- entidades

    @SubscribeEvent
    public static void onJoin(net.minecraftforge.event.entity.EntityJoinLevelEvent event) {
        ModEvents.post(new EntityJoinLevelEvent(event.getEntity(), event.getLevel(), event.loadedFromDisk()));
    }

    @SubscribeEvent
    public static void onMount(net.minecraftforge.event.entity.EntityMountEvent event) {
        ModEvents.post(new EntityMountEvent(event.getEntityMounting(), event.getEntityBeingMounted(), event.isMounting()));
    }

    @SubscribeEvent
    public static void onImpact(net.minecraftforge.event.entity.ProjectileImpactEvent event) {
        ModEvents.post(new ProjectileImpactEvent(event.getProjectile(), event.getRayTraceResult()));
    }

    @SubscribeEvent
    public static void onEffectAdded(net.minecraftforge.event.entity.living.MobEffectEvent.Added event) {
        ModEvents.post(new MobEffectEvent.Added(event.getEntity(), event.getEffectInstance()));
    }

    @SubscribeEvent
    public static void onTame(net.minecraftforge.event.entity.living.AnimalTameEvent event) {
        ModEvents.post(new AnimalTameEvent(event.getAnimal(), event.getTamer()));
    }

    @SubscribeEvent
    public static void onBabySpawn(net.minecraftforge.event.entity.living.BabyEntitySpawnEvent event) {
        ModEvents.post(new BabyEntitySpawnEvent(event.getParentA(), event.getParentB(), event.getChild(), event.getCausedByPlayer()));
    }

    // ---- uso de itens

    @SubscribeEvent
    public static void onUseStart(net.minecraftforge.event.entity.living.LivingEntityUseItemEvent.Start event) {
        LivingEntityUseItemEvent.Start common = new LivingEntityUseItemEvent.Start(event.getEntity(), event.getItem(), event.getDuration());
        ModEvents.post(common);
        event.setDuration(common.getDuration());
    }

    @SubscribeEvent
    public static void onUseTick(net.minecraftforge.event.entity.living.LivingEntityUseItemEvent.Tick event) {
        LivingEntityUseItemEvent.Tick common = new LivingEntityUseItemEvent.Tick(event.getEntity(), event.getItem(), event.getDuration());
        ModEvents.post(common);
        event.setDuration(common.getDuration());
    }

    @SubscribeEvent
    public static void onUseFinish(net.minecraftforge.event.entity.living.LivingEntityUseItemEvent.Finish event) {
        ModEvents.post(new LivingEntityUseItemEvent.Finish(event.getEntity(), event.getItem()));
    }

    @SubscribeEvent
    public static void onLoose(net.minecraftforge.event.entity.player.ArrowLooseEvent event) {
        ModEvents.post(new ArrowLooseEvent(event.getEntity(), event.getBow(), event.getLevel()));
    }

    // ---- blocos

    @SubscribeEvent
    public static void onBreak(net.minecraftforge.event.level.BlockEvent.BreakEvent event) {
        BlockEvent.BreakEvent common = new BlockEvent.BreakEvent((net.minecraft.world.level.Level) event.getLevel(),
                event.getPos(), event.getState(), event.getPlayer(), event.getExpToDrop(),
                event.getResult().isDenied() ? Result.DENY : Result.DEFAULT);
        ModEvents.post(common);
        event.setExpToDrop(common.getExpToDrop());
    }

    @SubscribeEvent
    public static void onBreakSpeed(net.minecraftforge.event.entity.player.PlayerEvent.BreakSpeed event) {
        PlayerEvent.BreakSpeed common = new PlayerEvent.BreakSpeed(event.getEntity(), event.getState(), event.getNewSpeed());
        ModEvents.post(common);
        event.setNewSpeed(common.getNewSpeed());
    }

    @SubscribeEvent(priority = Priority.LOWEST)
    public static void onPlace(net.minecraftforge.event.level.BlockEvent.EntityPlaceEvent event) {
        // EntityMultiPlaceEvent é subclasse: no Forge os dois listeners só viam o tipo exato que declaravam.
        if (event instanceof net.minecraftforge.event.level.BlockEvent.EntityMultiPlaceEvent multi) {
            ModEvents.post(new BlockEvent.EntityMultiPlaceEvent(multi.getEntity(), multi.getPlacedBlock()));
        } else {
            ModEvents.post(new BlockEvent.EntityPlaceEvent(event.getEntity(), event.getPlacedBlock()));
        }
    }

    @SubscribeEvent
    public static void onBonemeal(net.minecraftforge.event.entity.player.BonemealEvent event) {
        ModEvents.post(new BonemealEvent(event.getEntity(), event.getLevel(), event.getPos(), event.getBlock(), event.getStack()));
    }

    @SubscribeEvent
    public static void onRightClickBlock(net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickBlock event) {
        ModEvents.post(new PlayerInteractEvent.RightClickBlock(event.getEntity(), event.getHand(), event.getPos(), event.getItemStack()));
    }

    @SubscribeEvent
    public static void onEntityInteract(net.minecraftforge.event.entity.player.PlayerInteractEvent.EntityInteractSpecific event) {
        ModEvents.post(new PlayerInteractEvent.EntityInteractSpecific(event.getEntity(), event.getHand(), event.getTarget()));
    }

    // ---- profissões

    @SubscribeEvent
    public static void onFished(net.minecraftforge.event.entity.player.ItemFishedEvent event) {
        ModEvents.post(new ItemFishedEvent(event.getEntity(), event.getDrops()));
    }

    @SubscribeEvent
    public static void onSmelted(net.minecraftforge.event.entity.player.PlayerEvent.ItemSmeltedEvent event) {
        ModEvents.post(new PlayerEvent.ItemSmeltedEvent(event.getEntity(), event.getSmelting()));
    }

    @SubscribeEvent
    public static void onCrafted(net.minecraftforge.event.entity.player.PlayerEvent.ItemCraftedEvent event) {
        ModEvents.post(new PlayerEvent.ItemCraftedEvent(event.getEntity(), event.getCrafting()));
    }

    @SubscribeEvent
    public static void onBrewed(net.minecraftforge.event.brewing.PlayerBrewedPotionEvent event) {
        ModEvents.post(new PlayerBrewedPotionEvent(event.getEntity(), event.getStack()));
    }

    @SubscribeEvent
    public static void onAnvilRepair(net.minecraftforge.event.entity.player.AnvilRepairEvent event) {
        AnvilRepairEvent common = new AnvilRepairEvent(event.getEntity(), event.getBreakChance());
        ModEvents.post(common);
        event.setBreakChance(common.getBreakChance());
    }

    @SubscribeEvent
    public static void onEnchantLevel(net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent event) {
        EnchantmentLevelSetEvent common = new EnchantmentLevelSetEvent(event.getLevel(), event.getEnchantRow(), event.getPower(),
                event.getItem(), event.getOriginalLevel(), event.getEnchantLevel());
        ModEvents.post(common);
        event.setEnchantLevel(common.getEnchantLevel());
    }

    @SubscribeEvent
    public static void onTrade(net.minecraftforge.event.entity.player.TradeWithVillagerEvent event) {
        ModEvents.post(new TradeWithVillagerEvent(event.getEntity(), event.getMerchantOffer(), event.getAbstractVillager()));
    }

    @SubscribeEvent
    public static void onSpawnPhantoms(net.minecraftforge.event.entity.player.PlayerSpawnPhantomsEvent event) {
        PlayerSpawnPhantomsEvent common = new PlayerSpawnPhantomsEvent(event.getEntity(), Result.DEFAULT);
        ModEvents.post(common);
        if (common.getResult().isDenied()) event.setResult(net.minecraftforge.common.util.Result.DENY);
    }

    // ---- jogador e servidor

    @SubscribeEvent
    public static void onClone(net.minecraftforge.event.entity.player.PlayerEvent.Clone event) {
        Player original = event.getOriginal();
        original.reviveCaps();
        ModEvents.post(new PlayerEvent.Clone(event.getEntity(), original));
        original.invalidateCaps();
    }

    @SubscribeEvent
    public static void onLoggedIn(net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent event) {
        ModEvents.post(new PlayerEvent.PlayerLoggedInEvent(event.getEntity()));
    }

    @SubscribeEvent
    public static void onLoggedOut(net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent event) {
        ModEvents.post(new PlayerEvent.PlayerLoggedOutEvent(event.getEntity()));
    }

    @SubscribeEvent
    public static void onRespawn(net.minecraftforge.event.entity.player.PlayerEvent.PlayerRespawnEvent event) {
        ModEvents.post(new PlayerEvent.PlayerRespawnEvent(event.getEntity(), event.isEndConquered()));
    }

    @SubscribeEvent
    public static void onChangedDimension(net.minecraftforge.event.entity.player.PlayerEvent.PlayerChangedDimensionEvent event) {
        ModEvents.post(new PlayerEvent.PlayerChangedDimensionEvent(event.getEntity()));
    }

    @SubscribeEvent
    public static void onDatapackSync(net.minecraftforge.event.OnDatapackSyncEvent event) {
        ModEvents.post(new OnDatapackSyncEvent(event.getPlayers(), event.getPlayer()));
    }

    @SubscribeEvent
    public static void onPlayerTickPre(net.minecraftforge.event.TickEvent.PlayerTickEvent.Pre event) {
        ModEvents.post(new TickEvent.PlayerTickEvent.Pre(event.player()));
    }

    @SubscribeEvent
    public static void onPlayerTickPost(net.minecraftforge.event.TickEvent.PlayerTickEvent.Post event) {
        ModEvents.post(new TickEvent.PlayerTickEvent.Post(event.player()));
    }

    @SubscribeEvent
    public static void onServerTick(net.minecraftforge.event.TickEvent.ServerTickEvent.Post event) {
        ModEvents.post(new TickEvent.ServerTickEvent.Post(event.server()));
    }

    @SubscribeEvent
    public static void onServerStopped(net.minecraftforge.event.server.ServerStoppedEvent event) {
        ModEvents.post(new ServerStoppedEvent(event.getServer()));
    }
}
