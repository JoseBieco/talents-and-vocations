package com.josebieco.talentsvocations.mixin.fabric.client;

import com.josebieco.talentsvocations.client.ClientEffects;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.world.level.material.FogType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** ViewportEvent.RenderFog: ajusta o FogData antes de setupFog devolvê-lo. */
@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {

    @ModifyReturnValue(method = "setupFog", at = @At("RETURN"))
    private FogData talentsvocations$renderFog(FogData fog, Camera camera, @Local FogType fogType) {
        ClientEffects.onRenderFog(fogType, camera.entity(), fog);
        return fog;
    }
}
