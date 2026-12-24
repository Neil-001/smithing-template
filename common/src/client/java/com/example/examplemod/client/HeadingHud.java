package com.example.examplemod.client;

import com.example.examplemod.ExampleMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;

public final class HeadingHud {
    public static final Identifier ID = ExampleMod.id("heading");

    private static final int ABOVE_HOTBAR = 70;

    private HeadingHud() {}

    public static void render(GuiGraphicsExtractor g) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null || mc.gui.hud.isHidden() || !player.isHolding(Items.COMPASS)) return;
        g.centeredText(
                mc.font,
                ExampleMod.heading(player.getYRot()),
                g.guiWidth() / 2,
                g.guiHeight() - ABOVE_HOTBAR,
                0xFFFFFFFF);
    }
}
