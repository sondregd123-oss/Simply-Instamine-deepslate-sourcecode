stonecutter active "26.4.1-fabric"

stonecutter parameters {
    val (version, loader) = current.project.split('-', limit = 2)

    // Lets stonecutter.properties.toml have per-version and per-loader sections
    properties {
        tags(version, loader)
    }

    // Enables `//? if fabric {` and `//? if neoforge {` in the Java code
    constants {
        match(loader, "fabric", "neoforge")
    }
}
