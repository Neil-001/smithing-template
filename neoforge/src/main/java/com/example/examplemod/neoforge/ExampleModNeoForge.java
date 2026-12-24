package com.example.examplemod.neoforge;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.HeadingCommand;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@Mod(ExampleMod.MOD_ID)
public final class ExampleModNeoForge {
    public ExampleModNeoForge() {
        NeoForge.EVENT_BUS.addListener(
                RegisterCommandsEvent.class, event -> event.getDispatcher().register(HeadingCommand.build()));
    }
}
