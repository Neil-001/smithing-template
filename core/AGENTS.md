# core

- Both loaders copy these classes into their jars, but not this module's dependencies. Add only libraries Minecraft ships, as `compileOnly` and at the version it ships.
- `fabric-loom-companion` lets Loom treat these classes as part of the mod in `runClient`.
