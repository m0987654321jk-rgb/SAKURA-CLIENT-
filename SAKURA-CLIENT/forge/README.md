# Forge port

This folder is reserved for the Forge 26.3 adapter.

The shared design and module roadmap live in `../common/`. A Forge-specific entrypoint, event registration, key mapping, screen implementation, metadata and Gradle setup must be added and compiled against the exact Forge 66.x build before a Forge JAR can be claimed as ready.

Do not copy the Fabric JAR into a Forge `mods` folder; loader-specific JARs are not interchangeable.
