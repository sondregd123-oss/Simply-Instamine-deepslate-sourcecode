pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/") { name = "FabricMC" }
        maven("https://maven.neoforged.net/releases/") { name = "NeoForged" }
        maven("https://maven.kikugie.dev/releases") { name = "KikuGie Releases" }
    }
}

plugins {
    // Stonecutter: builds one source tree for many Minecraft versions (https://stonecutter.kikugie.dev/)
    id("dev.kikugie.stonecutter") version "0.10.1"

    // Picks the right Fabric Loom variant: remapping for obfuscated 1.21.x, plain for unobfuscated 26.x
    id("dev.kikugie.loom-back-compat") version "0.4.4"

    // Lets Gradle download a missing Java version (21 or 25) automatically
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

stonecutter {
    create(rootProject) {
        /**
         * Creates one subproject per (Minecraft version, loader) pair, named `versions/{version}-{loader}`.
         * Each loader uses its own build script: `build.fabric.gradle.kts` or `build.neoforge.gradle.kts`.
         */
        fun match(version: String, vararg loaders: String) {
            for (loader in loaders) version("$version-$loader", version).buildscript("build.$loader.gradle.kts")
        }

        match("1.21.1", "fabric", "neoforge")
        match("1.21.4", "fabric", "neoforge")
        match("1.21.8", "fabric", "neoforge")
        match("1.21.10", "fabric", "neoforge")
        match("1.21.11", "fabric", "neoforge")
        match("26.1.2", "fabric", "neoforge")
        match("26.3", "fabric", "neoforge")
        match("26.4.1", "fabric", "neoforge")

        // The version the code in src/ is written for (what your IDE sees)
        vcsVersion = "26.4.1-fabric"
    }
}

rootProject.name = "simply-instamine-deepslate"
