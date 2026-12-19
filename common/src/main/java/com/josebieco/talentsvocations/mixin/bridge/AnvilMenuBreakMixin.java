package com.josebieco.talentsvocations.mixin.bridge;

import com.josebieco.talentsvocations.event.AnvilRepairEvent;
import com.josebieco.talentsvocations.event.ModEvents;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AnvilMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/** AnvilRepairEvent (chance de a bigorna se danificar) nos loaders sem esse evento: NeoForge e Fabric. */
@Mixin(AnvilMenu.class)
public abstract class AnvilMenuBreakMixin {

    // A chance fica num lambda dentro de onTake; o lambda é estático, então o handler também.
    @ModifyConstant(method = "/^lambda\\$onTake\\$\\d+$/", constant = @Constant(floatValue = 0.12F))
    private static float talentsvocations$breakChance(float chance, @Local(argsOnly = true) Player player) {
        AnvilRepairEvent event = new AnvilRepairEvent(player, chance);
        ModEvents.post(event);
        return event.getBreakChance();
    }
}
