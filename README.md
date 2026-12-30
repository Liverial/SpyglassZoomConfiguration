# Spyglass Zoom Configuration

Client-side NeoForge mod for Minecraft 1.21.1.

## Features
- Separate FOV factors for the Astral Sorcery Astrolabe and ordinary spyglasses.
- Astral Sorcery is optional; the mod identifies its Astrolabe by registry ID and does not link against its classes.
- Client config is generated at `config/spyglasszoomconfiguration-client.toml`.
- Lower factor means stronger zoom. Defaults: Astrolabe `0.45`, normal spyglass `0.10`.

## Build
Requires Java 21 and Gradle 8.14.3 or newer compatible with the configured ModDevGradle plugin.

```sh
gradle --no-daemon clean build
```

The JAR is written to `build/libs/`.

## Important implementation detail
The mixin injects into `AbstractClientPlayer#getFieldOfViewModifier` at RETURN with injector order 1100. This is deliberately later than the default order 1000 used by ordinary RETURN injectors. Mixin priority alone is not used as a substitute for injector order.

## Status
Source project prepared. It has not yet been compiled or tested in a Minecraft client. The included GitHub Actions workflow builds it and publishes the JAR as a workflow artifact; it does not automatically publish a GitHub Release.
