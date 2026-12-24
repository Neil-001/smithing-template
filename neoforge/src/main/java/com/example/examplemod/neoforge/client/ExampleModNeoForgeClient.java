package com.example.examplemod.neoforge.client;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.client.HeadingHud;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterHudLayersEvent;

@Mod(value = ExampleMod.MOD_ID, dist = Dist.CLIENT)
public final class ExampleModNeoForgeClient {
    public ExampleModNeoForgeClient(IEventBus modBus) {
        modBus.addListener(
                RegisterHudLayersEvent.class, event -> event.registerAboveAll(HeadingHud.ID, HeadingHud::render));
    }
}
