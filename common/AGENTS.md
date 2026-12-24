# common

- This module compiles against the unmodified game with Loom but has no loader, so Loom's run tasks don't work here. Use `:fabric:runClient` or `:neoforge:runClient`.
- `src/startup` drives the start-up test. Each loader packs it into a separate mod that never ships.
- Leave a mixin's handler methods package-private. Error Prone reports private ones, and their unused parameters, as dead code.
