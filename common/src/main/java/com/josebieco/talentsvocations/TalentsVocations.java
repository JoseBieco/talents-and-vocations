package com.josebieco.talentsvocations;

import com.josebieco.talentsvocations.effect.AnglerEffects;
import com.josebieco.talentsvocations.effect.BuilderEffects;
import com.josebieco.talentsvocations.effect.FarmerEffects;
import com.josebieco.talentsvocations.effect.MinerEffects;
import com.josebieco.talentsvocations.platform.Platform;
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.MixinEnvironment;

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

    private static boolean audited = !Boolean.getBoolean("talentsvocations.auditMixins");

    /**
     * Com {@code -Dtalentsvocations.auditMixins=true} (runs de game test), carrega no primeiro tick do servidor todas as
     * classes alvo dos mixins. Um mixin só é aplicado quando a classe dele carrega; sem isto, um alvo errado passaria
     * despercebido até o jogador encostar nele.
     */
    public static void auditMixinsOnce() {
        if (audited) return;
        audited = true;
        MixinEnvironment.getCurrentEnvironment().audit();
        LOGGER.info("Mixin audit OK");
    }
}
