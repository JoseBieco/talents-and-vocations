package com.josebieco.talentsvocations.capability;

import com.josebieco.talentsvocations.Config;
import com.josebieco.talentsvocations.platform.Platform;
import net.minecraft.world.entity.player.Player;

import java.util.Optional;

public final class SkillAccess {

    private SkillAccess() {}

    /** Dados do jogador (capability/attachment do loader), com {@code maxClasses} vindo da config (não é salvo no NBT). */
    public static Optional<PlayerSkillData> get(Player player) {
        Optional<PlayerSkillData> data = Platform.INSTANCE.skillData(player);
        data.ifPresent(d -> d.setMaxClasses(Config.MAX_CLASSES.get()));
        return data;
    }
}
