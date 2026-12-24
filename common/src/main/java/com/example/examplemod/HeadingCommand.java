package com.example.examplemod;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public final class HeadingCommand {
    private HeadingCommand() {}

    public static LiteralArgumentBuilder<CommandSourceStack> build() {
        return Commands.literal("heading").executes(context -> {
            CommandSourceStack source = context.getSource();
            source.sendSuccess(() -> ExampleMod.heading(source.getRotation().y), false);
            return Command.SINGLE_SUCCESS;
        });
    }
}
