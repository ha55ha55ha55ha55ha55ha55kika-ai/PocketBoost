package com.pocketboost.mixin;

import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Lightmap texture is recomputed and uploaded to the GPU every frame. Update it only every 4th frame. */
@Mixin(LightmapTextureManager.class)
public class LightmapThrottleMixin {
    private static int pb$frame = 0;

    @Inject(method = "update", at = @At("HEAD"), cancellable = true)
    private void pb$throttle(float delta, CallbackInfo ci) {
        if ((pb$frame++ & 3) != 0) ci.cancel();
    }
}
