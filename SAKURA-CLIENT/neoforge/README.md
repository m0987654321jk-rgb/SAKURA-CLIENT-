# NeoForge port

This folder is reserved for the NeoForge 26.3 adapter.

The shared design and module roadmap live in `../common/`. A NeoForge-specific `@Mod` entrypoint, client event registration, key mapping, screen implementation, metadata and Gradle setup must be added and compiled against the exact NeoForge 26.3 build before a NeoForge JAR can be claimed as ready.

Do not copy the Fabric JAR into a NeoForge `mods` folder; loader-specific JARs are not interchangeable.
