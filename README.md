<p align="center">
  <img src="https://img.shields.io/badge/Fabric-f16436?style=for-the-badge" alt="Fabric">
  <img src="https://img.shields.io/badge/NeoForge-f28c28?style=for-the-badge" alt="NeoForge">
  <img src="https://img.shields.io/badge/Client--Side%20Only-brightgreen?style=for-the-badge" alt="Client-Side Only">
  <img src="https://img.shields.io/badge/Modpacks-Welcome-brightgreen?style=for-the-badge" alt="Modpacks Welcome">
  <img src="https://img.shields.io/badge/License-MIT-blue?style=for-the-badge" alt="MIT License">
</p>

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/tooltipfix-continuation">
    <img src="https://img.shields.io/badge/CurseForge-f16436?style=for-the-badge&logo=curseforge&logoColor=white" alt="CurseForge">
  </a>
  <a href="https://github.com/EthanVisagie/ToolTipFix-Continuation">
    <img src="https://img.shields.io/badge/Source-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub">
  </a>
  <a href="https://github.com/EthanVisagie/ToolTipFix-Continuation/issues">
    <img src="https://img.shields.io/badge/Issues-red?style=for-the-badge&logo=github&logoColor=white" alt="Issues">
  </a>
</p>

<p align="center">
  <strong>Unofficial continuation of ToolTipFix for modern Minecraft versions on Fabric and NeoForge.</strong>
</p>

# ToolTipFix Continuation

Stops long item tooltips from running off the edge of your screen. Long lines wrap beside your cursor with their colors and formatting intact, and `\n` breaks onto a new line instead of showing up as raw text.

Client-side only, with no Fabric API or other dependencies needed.

**Before**

![A long tooltip running off the edge of the screen](images/before.png)

**After**

![The same tooltip wrapped to fit on screen](images/after.png)

## Supported versions

Requires Java 25.

| Minecraft | Fabric Loader | NeoForge |
| --- | --- | --- |
| 26.4.1 | 0.20.1+ | 26.4.1.7-beta |
| 26.1.2 | 0.19.5+ | 26.1.2.130 |

## Installation

1. Install Fabric Loader or NeoForge for your Minecraft version.
2. Remove the original ToolTipFix jar if you have it (both use the `tooltipfix` mod ID).
3. Put the matching jar in your client's `mods` folder.

## Reporting problems

[Open an issue](https://github.com/EthanVisagie/ToolTipFix-Continuation/issues) with your Minecraft version, loader, and log. Please report bugs here rather than on the original ToolTipFix page.

## Building

Requires JDK 25:

```bash
./gradlew -Pminecraft_version=26.4.1 build
./gradlew -Pminecraft_version=26.1.2 build
```

Built jars are saved to `fabric/build/libs` and `neoforge/build/libs`.

## Credits

ToolTipFix Continuation is an unofficial continuation of [ToolTipFix](https://github.com/kyrptonaught/tooltipfix) by kyrptonaught. All credit for the original mod goes to kyrptonaught.

## License

Released under the [MIT License](LICENSE).
