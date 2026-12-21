# Simply Instamine: Deepslate

Deepslate breaks instantly when you hit it with an **Efficiency V pickaxe** while you have **Haste II** (or higher).

## Setup

Download the jar that matches your **mod loader** and **Minecraft version**, and put it in your `mods` folder.
Fabric also needs [Fabric API](https://modrinth.com/mod/fabric-api).

| Minecraft      | Fabric jar                                   | NeoForge jar                                   |
|----------------|----------------------------------------------|------------------------------------------------|
| 1.21 – 1.21.1  | `kunadas_deepslate_instamine-fabric-…+1.21.1`  | `kunadas_deepslate_instamine-neoforge-…+1.21.1`  |
| 1.21.4         | `…-fabric-…+1.21.4`                           | `…-neoforge-…+1.21.4`                           |
| 1.21.8         | `…-fabric-…+1.21.8`                           | `…-neoforge-…+1.21.8`                           |
| 1.21.10        | `…-fabric-…+1.21.10`                          | `…-neoforge-…+1.21.10`                          |
| 1.21.11        | `…-fabric-…+1.21.11`                          | `…-neoforge-…+1.21.11`                          |
| 26.1 – 26.1.2  | `…-fabric-…+26.1.2`                           | `…-neoforge-…+26.1.2`                           |
| 26.3           | `…-fabric-…+26.3`                             | `…-neoforge-…+26.3`                             |
| 26.4 – 26.4.1  | `…-fabric-…+26.4.1`                           | `…-neoforge-…+26.4.1` (NeoForge 26.4 is beta)   |

## Building from source

This project uses [Stonecutter](https://stonecutter.kikugie.dev/) so one copy of the code builds for every
Minecraft version and both loaders.

You need a Java 25 JDK to run Gradle (Minecraft 26.x requires it). Gradle downloads Java 21 by itself if it's missing.

```powershell
$env:JAVA_HOME = "C:\path\to\jdk-25"
.\gradlew buildAndCollect
```

All jars end up in `build/libs/<mod version>/`. To build one target only, e.g. `.\gradlew :1.21.1-fabric:build`.

### How the version switching works

- `settings.gradle.kts` lists the Minecraft versions; each gets a Fabric and a NeoForge subproject.
- `stonecutter.properties.toml` holds the Fabric API / NeoForge version for each Minecraft version.
- In Java code, comments like `//? if >=1.21.5 {` … `//?} else {` … `//?}` pick code per Minecraft version,
  and `//? if fabric {` / `//? if neoforge {` pick code per loader.
- The code in `src/` is written for the "active" version (`26.4.1-fabric`). To make your IDE show another
  version's code, run e.g. `.\gradlew "Set active project to 1.21.1-neoforge"`, and switch back to
  `26.4.1-fabric` before committing.

### Adding a Minecraft version

1. Add `match("X", "fabric", "neoforge")` in `settings.gradle.kts`.
2. Add `[fabric."X"]` and `[neoforge."X"]` sections to `stonecutter.properties.toml`.
3. Run `.\gradlew buildAndCollect` and fix any code that no longer compiles with `//? if` comments.
