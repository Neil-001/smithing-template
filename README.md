# Smithing Template

Minecraft mod template for Fabric and NeoForge. The build catches as many mistakes as possible so that people and coding agents discover problems in seconds, not in-game.

Targets Minecraft 26.4.1 and requires JDK 25.

## Start a mod

1. Go to GitHub and click **Use this template** and clone your repository.
2. Enter your mod ID, package name, mod name and author name:

   ```
   java Setup.java coolmod dev.me.coolmod "Cool Mod" "Me"
   ./gradlew spotlessApply build
   ```

   On Windows, use `gradlew.bat` instead of `./gradlew`.

3. Pick your own license in `LICENSE`, `fabric.mod.json` and `neoforge.mods.toml`.

The built jars are in `fabric/build/libs` and `neoforge/build/libs`. `Setup.java` deletes itself. The sample mod displays the direction you're facing when holding a compass. There is also a `/heading` command.

## Layout

| Module | Compiled against |
|--------|------------------|
| `core` | Java only |
| `common/src/main` | Minecraft (without client classes) |
| `common/src/client` | Minecraft client |
| `fabric`, `neoforge` | Their respective loaders |

Code that uses unavailable classes fails to compile. Both loaders use the same compiled `core` and `common` classes, which are copied into their jars so the mod doesn't need any library mod like Architectury.

## What fails the build

| Mistake | Caught by |
|---|---|
| Minecraft in `core`, loader classes in `common` | The compiler |
| Client classes in code a dedicated server loads | The compiler, and Checkstyle in `neoforge` |
| Potential null dereferences | NullAway |
| Common bugs and compiler warnings | Error Prone and javac |
| Comments and wildcard imports | Checkstyle |
| Formatting and unused imports | Spotless with Palantir's formatter |
| Launch crashes and failing mixins | The startup tests |

The startup tests launch the real game on each loader using the built jar, create a world, follow the steps defined in [`StartupTest`](common/src/startup/java/com/example/examplemod/startup/StartupTest.java), and take screenshots. The tests run on every pull request in [CI](https://github.com/Neil-001/smithing-template/actions), and the screenshots are saved as artifacts. You can inspect them for visual bugs that automated checks miss, such as a missing HUD.

## For coding agents

The code contains no comments. Additional context is in each module's `AGENTS.md`.

## Limits

- The startup tests are run against a client with the built-in server, not a dedicated server.
- The template builds for one Minecraft version per branch.
- There is no release workflow because publishing platforms and credentials will vary from mod to mod.

## License

You can use this template without crediting anyone ([MIT No Attribution](LICENSE)).
