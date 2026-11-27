# Geode Client

A performance-first Minecraft 1.8.9 PvP client, built as an [Ornithe](https://ornithemc.net) (Fabric for legacy versions) mod.

See [SPEC.md](SPEC.md) for the milestone 1 feature list.

## Building

Requires JDK 17 or newer (the mod itself targets Java 8).

```
gradlew.bat build        # Windows
./gradlew build          # macOS/Linux
```

The mod jar ends up in `build/libs/`. `gradlew runClient` launches a dev game.

No GitHub Actions are set up on purpose; builds run locally.
