# Example Mod

Example Mod is a Fabric and NeoForge mod for Minecraft Java 26.4.1.

## Build and test

Use JDK 25 and run `./gradlew build` after every change. Findings from javac, Error Prone, NullAway, Checkstyle and Spotless fail the build. Fix a finding instead of turning its check off.

- `./gradlew :core:test` tests logic in seconds without the game. `./gradlew spotlessApply` formats Java with Palantir's formatter and removes unused imports.
- `./gradlew :fabric:startupTest` and `./gradlew :neoforge:startupTest` start the game with the built jar, play the steps in `StartupTest` and save a picture in `<loader>/build/startup/screenshots/`. CI runs both. Add a step when you add something a player sees or does, and look at the picture.
- On a machine without a display or a GPU, run them with `CI=true xvfb-run -a`, as `build.yml` does. Loom allows software rendering only when `CI` is set.
- `./gradlew :fabric:runClient` and `./gradlew :neoforge:runClient` start a development game.
- `.agents/hooks/check.sh` formats the code and runs `check` when an agent finishes with uncommitted changes. Claude Code calls it from `.claude/settings.json` and Codex from `.codex/hooks.json`. Codex skips it until you trust it with `/hooks`. In a linked worktree, Codex reads that file from the main checkout.

## Where code goes

Put code in the first of these that can hold it. Each compiles only against what it may use.

1. `core` is plain Java without Minecraft.
2. `common/src/main` uses Minecraft on both sides. It can't see client classes, so it can't crash a dedicated server.
3. `common/src/client` uses the client.
4. `fabric` and `neoforge` hold entrypoints, metadata and calls to their loader.

Loaders call `common`. When `common` needs something from a loader, declare an interface in `common` and have both entrypoints pass in an implementation.

## Rules

- Java and Gradle files have no comments. Put what the code can't say in the closest `AGENTS.md`, in a sentence or two that names the class.
- Read a module's `AGENTS.md` before editing it.
- Versions live in `gradle/libs.versions.toml`. The build copies them into both loaders' metadata.
- Put player-visible strings in `assets/examplemod/lang/en_us.json`.
- Prefer a loader event to a mixin. Mixins go in `com.example.examplemod.mixin` in `common` and are listed in `examplemod.mixins.json`. The start-up test loads every target class, so a mixin that no longer applies fails it.

## Other Minecraft versions

`main` follows the newest Minecraft version. Before moving it, branch the old one off as `<version>/stable`, then cherry-pick fixes to it and record what differs in that branch's `AGENTS.md`. CI builds those branches too.
