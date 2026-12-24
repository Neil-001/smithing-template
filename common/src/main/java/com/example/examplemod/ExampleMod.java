package com.example.examplemod;

import com.example.examplemod.core.Heading;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class ExampleMod {
    public static final String MOD_ID = "examplemod";

    private ExampleMod() {}

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    public static Component heading(float yaw) {
        return Component.translatable(
                "heading.examplemod",
                Component.translatable(Heading.fromYaw(yaw).key()));
    }
}
