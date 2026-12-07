package com.example.tridentdrowned.client;

import com.example.tridentdrowned.TridentDrownedMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class TridentDrownedClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(TridentDrownedMod.TRIDENT_DROWNED, TridentDrownedRenderer::new);
    }
}
