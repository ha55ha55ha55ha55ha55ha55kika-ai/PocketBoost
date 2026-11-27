package com.pocketboost.mixin;

import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Vanilla scans ~667 random blocks around the player EVERY tick just to spawn cosmetic particles. Skipped entirely. */
@Mixin(ClientWorld.class)
public class DisplayTickMixin {
    @Inject(method = "doRandomBlockDisplayTicks", at = @At("HEAD"), cancellable = true)
    private void pb$skip(int x, int y, int z, CallbackInfo ci) {
        ci.cancel();
    }
}
