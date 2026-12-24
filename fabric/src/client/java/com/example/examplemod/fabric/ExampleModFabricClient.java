package com.example.examplemod.fabric;

import com.example.examplemod.client.HeadingHud;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;

public final class ExampleModFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudElementRegistry.addLast(HeadingHud.ID, HeadingHud::render);
    }
}
