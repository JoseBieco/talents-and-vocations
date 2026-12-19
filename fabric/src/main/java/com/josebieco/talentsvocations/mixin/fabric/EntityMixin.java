package com.josebieco.talentsvocations.mixin.fabric;

import com.josebieco.talentsvocations.event.EntityMountEvent;
import com.josebieco.talentsvocations.event.ModEvents;
import com.josebieco.talentsvocations.platform.FabricHooks;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** EntityMountEvent e a captura dos drops da morte (as outras sobrecargas de spawnAtLocation chamam esta). */
@Mixin(Entity.class)
public abstract class EntityMixin {

    @Shadow private Entity vehicle;

    @ModifyReturnValue(method = "spawnAtLocation(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/entity/item/ItemEntity;",
            at = @At("RETURN"))
    private ItemEntity talentsvocations$captureDrop(ItemEntity item, ServerLevel level, ItemStack stack, Vec3 offset) {
        if (item != null) FabricHooks.captureDrop(item);
        return item;
    }

    @ModifyReturnValue(method = "startRiding(Lnet/minecraft/world/entity/Entity;ZZ)Z", at = @At("RETURN"))
    private boolean talentsvocations$mount(boolean mounted, Entity vehicle) {
        if (mounted) ModEvents.post(new EntityMountEvent((Entity) (Object) this, vehicle, true));
        return mounted;
    }

    @Inject(method = "removeVehicle", at = @At("HEAD"))
    private void talentsvocations$dismount(CallbackInfo ci) {
        if (vehicle != null) ModEvents.post(new EntityMountEvent((Entity) (Object) this, vehicle, false));
    }
}
