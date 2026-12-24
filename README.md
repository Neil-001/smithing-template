# Smithing Template

A template for Minecraft mods that run on Fabric and NeoForge. The build turns as many mistakes as it can into errors, so people and coding agents find out in seconds instead of in the game.

It targets Minecraft 26.4.1 and needs JDK 25.

## Start a mod

1. Choose **Use this template** on GitHub and clone your repository.
2. Fill in your mod's ID, package, name and author:

   ```
   java Setup.java coolmod dev.me.coolmod "Cool Mod" "Me"
   ./gradlew spotlessApply build
   ```

3. Choose your own licence in `LICENSE`, `fabric.mod.json` and `neoforge.mods.toml`.

The jars are in `fabric/build/libs` and `neoforge/build/libs`. `Setup.java` deletes itself. The sample mod shows which way you face while you hold a compass, and adds a `/heading` command.

## Layout

| Module | Compiles against |
|---|---|
| `core` | Java only |
| `common/src/main` | Minecraft, without client classes |
| `common/src/client` | Minecraft's client |
| `fabric`, `neoforge` | their own loader |

Code in the wrong module doesn't compile. Both loaders use the same compiled `core` and `common` classes and copy them into their jars, so the mod needs no library mod such as Architectury.

## What fails the build

| Mistake | Caught by |
|---|---|
| Minecraft in `core`, loader classes in `common` | the compiler |
| Client classes in code a dedicated server loads | the compiler, and Checkstyle in `neoforge` |
| Nulls | NullAway |
| Common bugs and all compiler warnings | Error Prone and javac |
| Comments and star imports | Checkstyle |
| Formatting and unused imports | Spotless with Palantir's formatter |
| A crash at launch, or a mixin that no longer applies | the start-up tests |

The start-up tests start the real game with the built jar on each loader, create a world, take the steps in [`StartupTest`](common/src/startup/java/com/example/examplemod/startup/StartupTest.java) and save a picture. CI runs them on every pull request and keeps the pictures, which show what the checks can't judge, such as a missing HUD.

## For coding agents

The code has no comments. What it can't say is in the `AGENTS.md` of each module. A [Stop hook](.agents/hooks/check.sh) runs when an agent finishes with uncommitted changes. It formats the code, runs `./gradlew check` and hands any errors back to the agent.

Claude Code and Codex both use it. Start Claude Code in the project's root folder, because it doesn't load the hook from a subfolder. Codex skips a project's hooks until you trust them, so run `/hooks` once and approve this one. For another agent, call the same script from its own hook settings. The script reads the hook's JSON from standard input, and exits with code 2 and the errors on standard error when a check fails.

## Limits

- The start-up tests run a client with its built-in server. They don't start a dedicated server.
- The template builds one Minecraft version for each branch.
- It has no release workflow, because sites and tokens differ for each mod.

## Licence

[MIT No Attribution](LICENSE). You can use it without crediting anyone.
