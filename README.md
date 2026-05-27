# Jenny Mod - Ported to Minecraft 1.21.1 NeoForge

This is a port of the Jenny Mod (Fapcraft) from Forge 1.12.2 to NeoForge 1.21.1.

## Dependencies

- **Minecraft 1.21.1** with **NeoForge 21.1.x**
- **Curios API** (replaces Baubles) - Equipment/accessory slots
- **GeckoLib 4** (replaces GeckoLib 3) - Entity animations
- **JDK 21** required for compilation

## Notable Changes from 1.12.2 Version

| Original | Port |
|----------|------|
| Forge 1.12.2 | NeoForge 1.21.1 |
| Baubles API | Curios API |
| GeckoLib 3 | GeckoLib 4 |
| Java 8 | Java 21 |
| `@Mod` + proxy pattern | `@Mod` + IEventBus |
| `IInventory` | `Container`/`ItemStackHandler` |
| `NetworkRegistry` | `PayloadRegistrar` |
| `.lang` files | JSON lang format |

## Building

```
./gradlew build
```

The output JAR will be in `build/libs/`.

## Running in Dev

```
./gradlew runClient
```

## Credits

Original mod by Trolmastercard, Anonymous dev team, LastMagmarian.
Ported by Claude Code AI.

## License

All Rights Reserved - this is a fan port for educational purposes.
