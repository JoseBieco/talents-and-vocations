package com.josebieco.talentsvocations;

import com.josebieco.talentsvocations.effect.AnglerEffects;
import com.josebieco.talentsvocations.effect.BuilderEffects;
import com.josebieco.talentsvocations.effect.FarmerEffects;
import com.josebieco.talentsvocations.effect.MinerEffects;
import com.josebieco.talentsvocations.platform.Platform;
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

/** Constantes e inicialização comuns a todos os loaders; a classe de entrada de cada loader fica no módulo dele. */
public final class TalentsVocations {
    public static final String MODID = "talentsvocations";
    public static final Logger LOGGER = LogUtils.getLogger();

    private TalentsVocations() {}

    /** Chamado uma vez pela entrada de cada loader, depois de ligar a config. */
    public static void init() {
        // Falha no carregamento, e não no primeiro login, se META-INF/services não achar a Platform do loader.
        LOGGER.info("Platform: {}", Platform.INSTANCE.getClass().getSimpleName());
        MinerEffects.registerLoot();
        FarmerEffects.registerLoot();
        AnglerEffects.registerLoot();
        BuilderEffects.registerLoot();
    }
}
