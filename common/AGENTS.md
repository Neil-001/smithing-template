# common

- This module compiles against the unmodified game with Loom but has no loader, so it can't start one. `runs.clear()` removes Loom's run tasks, and `./gradlew runClient` starts only the loaders.
- `src/startup` drives the start-up test. Each loader packs it into a separate mod that never ships.
- Leave a mixin's handler methods package-private. Error Prone reports private ones, and their unused parameters, as dead code.
