package com.josebieco.talentsvocations;

import com.josebieco.talentsvocations.client.ClientSetup;
import com.josebieco.talentsvocations.data.TalentDataLoader;
import com.josebieco.talentsvocations.effect.loot.TalentLootModifier;
import com.josebieco.talentsvocations.network.ForgeNetwork;
import com.josebieco.talentsvocations.server.DebugCommands;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(TalentsVocations.MODID)
public final class TalentsVocationsForge {

    public TalentsVocationsForge(FMLJavaModLoadingContext context) {
        context.registerConfig(ModConfig.Type.COMMON, ForgeConfig.SPEC);
        ForgeConfig.bind();
        TalentsVocations.init();
        AddReloadListenerEvent.BUS.addListener(event -> event.addListener(new TalentDataLoader()));
        TalentLootModifier.registerSerializer(context.getModBusGroup());
        ForgeNetwork.register();
        if (!FMLEnvironment.production) {
            RegisterCommandsEvent.BUS.addListener(event -> DebugCommands.register(event.getDispatcher()));
        }
        if (FMLEnvironment.dist.isClient()) ClientSetup.init();
    }
}
