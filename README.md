# ToolTipFix Continuation

ToolTipFix Continuation is an unofficial continuation of [ToolTipFix](https://github.com/kyrptonaught/tooltipfix) by **kyrptonaught**, updated for modern Minecraft on Fabric and NeoForge.

All credit for the original mod goes to **kyrptonaught**. This fork keeps it working on newer versions of Minecraft.

## What does it do?

ToolTipFix stops long tooltips from running off the edge of the screen.

- Long text wraps to fit beside your cursor and keeps its colours and formatting.
- `\n` in a tooltip starts a new line instead of showing up as text.
- It also wraps preformatted tooltips, which Minecraft and NeoForge don't wrap on their own.

**Without the mod**

![A long tooltip running off the edge of the screen](images/before.png)

**With the mod**

![The same tooltip wrapped to fit on screen](images/after.png)

## Supported versions

| Minecraft | Fabric Loader | NeoForge |
| --- | --- | --- |
| 26.1.2 | 0.19.5 or newer | Tested on 26.1.2.130 |
| 26.4.1 | 0.20.1 or newer | Tested on 26.4.1.7-beta |

## Installation

1. Install Fabric or NeoForge for your Minecraft version.
2. Remove the original ToolTipFix if you have it. Both mods use the same ID, so they can't run together.
3. Put the jar for your loader and Minecraft version in your `mods` folder.

The mod is client-side only. Servers don't need it, and neither Fabric API nor a config library is required.

## Building

You need JDK 25. Pick the Minecraft version with `-Pminecraft_version`:

```
./gradlew -Pminecraft_version=26.1.2 build
./gradlew -Pminecraft_version=26.4.1 build
```

The jars are saved in `fabric/build/libs` and `neoforge/build/libs`.

## License and credits

Original mod by **kyrptonaught**: https://github.com/kyrptonaught/tooltipfix

Licensed under the [MIT License](LICENSE), the same as the original.
