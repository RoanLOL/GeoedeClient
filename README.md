# Geode Client

A performance-first Minecraft 1.8.9 PvP client, built as an [Ornithe](https://ornithemc.net) (Fabric for legacy versions) mod.

See [SPEC.md](SPEC.md) for the milestone 1 feature list.

## Building

Requires JDK 21 or newer to run Gradle (the mod itself targets Java 8). Loom and Ploceus are pinned to 1.17.x
because 1.18 needs a Java 25 JVM. Set `JAVA_HOME` to the JDK if `java` isn't on your PATH.

Versions (see `gradle.properties`): Minecraft 1.8.9, Feather gen2 build 2, Fabric Loader 0.20.1, OSL 0.26.2.
Raven, Sparrow and Nests have no 1.8.9 builds, so they aren't used.

To play, install Ornithe for 1.8.9 with the Ornithe installer, then put the jar in `mods/` along with OSL
(the mod needs `osl-entrypoints`).

```
gradlew.bat build        # Windows
./gradlew build          # macOS/Linux
```

The mod jar ends up in `build/libs/`. `gradlew runClient` launches a dev game.

No GitHub Actions are set up on purpose; builds run locally.
