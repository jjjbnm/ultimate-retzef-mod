# Ultimate Retzef Mod

A vanilla-style Fabric expansion for Minecraft Java 1.21.11. Explore the Overworld for Ruby, Sapphire and Retzefium, craft storage blocks and pickaxes, and make a full set of Ruby armor.

## Version 1.2.2

- Updated ore and storage block textures using the repository reference image. Deepslate variants use a darker layered base.

## Version 1.2.1

- Deepslate ores now use deepslate sounds for mining and footsteps.

## Version 1.2.0

- Ruby, Sapphire and Retzefium now have separate deepslate ore variants in the deep Overworld.
- Silk Touch collects the ore block itself. Without Silk Touch, ore drops its gem or ingot and supports Fortune.
- Inventory models and crafting ingredients have been updated for Minecraft 1.21.11.
- English and Hebrew names are included.

World generation changes apply to newly generated chunks. Existing blocks and items keep their IDs.

## Installation

1. Install Fabric Loader 0.18.0 or newer for Minecraft 1.21.11.
2. Install the matching Fabric API.
3. Place the mod JAR in the instance's `mods` folder.

## Building

Use JDK 21 and Gradle 9.2.1. Node.js 22 or newer runs the resource checks.

```sh
node --test tests/resources.test.cjs
gradle build --no-daemon
```

The built JAR is in `build/libs/`.
