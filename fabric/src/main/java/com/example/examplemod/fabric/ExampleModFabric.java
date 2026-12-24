package com.example.examplemod.fabric;

import com.example.examplemod.HeadingCommand;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;

public final class ExampleModFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, _, _) -> dispatcher.register(HeadingCommand.build()));
    }
}
