package com.pocketboost.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Far mobs are already invisible (culled beyond 20 blocks), so ticking them on the client
 * (movement interpolation, animations, particles) is wasted CPU. Beyond 24 blocks they are
 * ticked only every 4th tick. Players, vehicles and riders are never touched.
 */
@Mixin(ClientWorld.class)
public class FarEntityTickMixin {
    @Inject(method = "tickEntity", at = @At("HEAD"), cancellable = true)
    private void pb$farTick(Entity entity, CallbackInfo ci) {
        if (!(entity instanceof LivingEntity) || entity instanceof PlayerEntity) return;
        if (entity.hasVehicle() || entity.hasPassengers()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        if (mc.player.squaredDistanceTo(entity) > 576.0 && ((entity.getId() + (int) (mc.world != null ? mc.world.getTime() : 0)) & 3) != 0) {
            ci.cancel();
        }
    }
}
