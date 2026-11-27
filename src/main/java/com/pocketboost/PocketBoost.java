package com.pocketboost;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.GraphicsMode;

public class PocketBoost implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
            GameOptions o = client.options;
            o.getViewDistance().setValue(6);
            o.getSimulationDistance().setValue(5);
            var particles = o.getParticles();
            var modes = particles.getValue().getDeclaringClass().getEnumConstants();
            particles.setValue(modes[modes.length - 1]); // MINIMAL (last)
            o.getGraphicsMode().setValue(GraphicsMode.FAST);
            o.getCloudRenderMode().setValue(CloudRenderMode.OFF);
            o.getEntityShadows().setValue(false);
            o.getBiomeBlendRadius().setValue(0);
            o.getAo().setValue(false);
            o.getEntityDistanceScaling().setValue(0.5);
            o.write();
        });
    }
}
