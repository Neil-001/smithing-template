package com.example.examplemod.startup;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.client.tutorial.TutorialSteps;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.world.Difficulty;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.presets.WorldPresets;
import org.spongepowered.asm.mixin.MixinEnvironment;

public final class StartupTest {
    private static final int LIMIT = 2400;
    private static final int SETTLE = 40;
    private static final String PICTURE = "heading.png";

    private record Step(String waitingFor, BooleanSupplier ready, Runnable then) {}

    private final Minecraft mc = Minecraft.getInstance();
    private final Deque<Step> steps = new ArrayDeque<>();
    private volatile boolean answered;
    private int waited;

    public StartupTest() {
        steps.add(new Step(
                "the title screen", () -> mc.gui.screen() != null && mc.gui.overlay() == null, this::createWorld));
        steps.add(new Step("the world", () -> mc.player != null && mc.gui.screen() == null, () -> {
            MixinEnvironment.getCurrentEnvironment().audit();
            command("give @s compass");
        }));
        steps.add(new Step("the compass", this::holdingCompass, this::askHeading));
        steps.add(new Step("/heading to succeed", () -> answered, () -> {}));
        steps.add(new Step("the reply", () -> waited > SETTLE, this::capture));
        steps.add(new Step(
                "the picture", () -> waited > SETTLE && Files.exists(Path.of("screenshots", PICTURE)), this::pass));
    }

    public void tick() {
        Step step = steps.peek();
        if (step == null) return;
        if (++waited > LIMIT)
            throw new IllegalStateException("Gave up waiting for " + step.waitingFor() + " on " + mc.gui.screen());
        if (!step.ready().getAsBoolean()) return;
        steps.remove();
        waited = 0;
        step.then().run();
    }

    private boolean holdingCompass() {
        LocalPlayer player = mc.player;
        return player != null && player.isHolding(Items.COMPASS);
    }

    private void askHeading() {
        IntegratedServer server = Objects.requireNonNull(mc.getSingleplayerServer());
        server.execute(() -> {
            CommandSourceStack player =
                    server.getPlayerList().getPlayers().getFirst().createCommandSourceStack();
            server.getCommands()
                    .performPrefixedCommand(player.withCallback((success, _) -> answered = success), "heading");
        });
    }

    private void command(String command) {
        LocalPlayer player = mc.player;
        if (player != null) player.connection.sendCommand(command);
    }

    private void createWorld() {
        mc.options.pauseOnLostFocus = false;
        mc.options.tutorialStep = TutorialSteps.NONE;
        LevelSettings settings = new LevelSettings(
                "startup",
                GameType.CREATIVE,
                new LevelSettings.DifficultySettings(Difficulty.PEACEFUL, false, false),
                true,
                WorldDataConfiguration.DEFAULT);
        mc.createWorldOpenFlows()
                .createFreshLevel(
                        "startup",
                        settings,
                        new WorldOptions(0, false, false),
                        WorldPresets::createTestWorldDimensions,
                        new TitleScreen());
    }

    private void capture() {
        Screenshot.grab(mc.gameDirectory, PICTURE, mc.gameRenderer.mainRenderTarget(), 1, _ -> {});
    }

    private void pass() {
        try {
            Files.writeString(Path.of("passed"), "");
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        mc.stop();
    }
}
