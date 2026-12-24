# neoforge

- NeoForge compiles both sides together, so the compiler can't keep client classes off a dedicated server. Checkstyle allows them only in the `neoforge.client` package.
- `disableRecompilation` skips decompiling Minecraft, which takes about 4 GB of memory. Turn it off to read Minecraft's sources in an IDE.
- `renderpearl.vulkan.allowcpudevice` lets the game start without a graphics card. Loom sets it for Fabric.
