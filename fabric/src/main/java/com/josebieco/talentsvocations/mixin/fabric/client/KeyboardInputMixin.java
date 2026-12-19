package com.josebieco.talentsvocations.mixin.fabric.client;

import com.josebieco.talentsvocations.client.ClientEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** MovementInputUpdateEvent: logo depois de o teclado atualizar o movimento do jogador local. */
@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin {

    @Inject(method = "tick", at = @At("TAIL"))
    private void talentsvocations$movementInput(CallbackInfo ci) {
        var player = Minecraft.getInstance().player;
        if (player != null) ClientEffects.onMovementInput(player, (ClientInput) (Object) this);
    }
}
