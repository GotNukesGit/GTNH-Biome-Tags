# Biome Tags HUD

https://github.com/GotNukesGit/GTNH-Biome-Tags

Client-side Forge 1.7.10 mod (GTNH-compatible) that shows the Forge
BiomeDictionary tags of the biome you are standing in (e.g. `HOT, JUNGLE, WET`)
as a HUD overlay - by default in the top-right corner, below where the
JourneyMap minimap shows the biome name.

Made for CropsNH crop breeding in GTNH 2.9+ (works for IC2 crops too - both
derive environment values from these biome tags).

## Installing

Drop `build/libs/biometagshud-<version>.jar` into your GTNH instance's `mods`
folder. Client-side only - safe to join servers that don't have it.

## Positioning

Open the Mods list, select Biome Tags HUD, and click **Config** - then just
drag the tag box wherever you want it on screen. The position saves when you
close the screen (as nearest-corner anchor + offsets, so it survives
resolution changes). You can also bind "Move Biome Tags HUD" under Controls
to open the editor in-game, plus "Toggle Biome Tags HUD" to hide/show it.

## Building from source

    ./gradlew build

The jar ends up in `build/libs/`. Gradle needs JDK 17+ to run (it
auto-provisions the compile toolchains); the mod itself targets Java 8 /
MC 1.7.10. Based on the GTNH ExampleMod1.7.10 template / RetroFuturaGradle.

## Config

`config/biometagshud.cfg` (created on first launch):

- `enabled` - master switch
- `anchor` - TOP_LEFT / TOP_RIGHT / BOTTOM_LEFT / BOTTOM_RIGHT (default TOP_RIGHT)
- `offsetX`, `offsetY` - distance in scaled pixels from the anchored corner
  (default 5 / 115; easiest to set via the drag editor above)
- `color` - RRGGBB hex text color
- `textShadow` - drop shadow on/off
- `hideWithDebugScreen` - hide while the F3 screen is open
- `showWhenNoTags` - show "(no tags)" for untagged biomes
- `maxLineWidth` - wrap tags to a new line beyond this width (0 = single line)
- `separator` - text between tags

## License

MIT - see [LICENSE](LICENSE).
