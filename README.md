# Industrial Mod

A Minecraft Forge mod that adds industrial machinery and automation features to Minecraft 1.20.1.

## Features

- **New Items**: Copper Ingot, Steel Ingot, Circuit
- **New Blocks**: Copper Ore, Copper Block, Industrial Furnace
- **Creative Tab**: Industrial-themed creative mode tab

## Build Requirements

- Java 17 or higher
- Gradle (included via gradlew)
- Internet connection (for downloading Forge)

## Building the Mod

### On Linux/Mac:
```bash
./gradlew build
```

### On Windows:
```bash
gradlew.bat build
```

The compiled JAR file will be in `build/libs/` directory.

## Running the Mod

### Run Client:
```bash
./gradlew runClient
```

### Run Server:
```bash
./gradlew runServer
```

## Project Structure

```
src/main/java/com/example/industrialmod/
├── IndustrialMod.java           # Main mod class
├── item/ModItems.java            # Item registration
├── block/ModBlocks.java          # Block registration
└── creativetab/ModCreativeTabs.java  # Creative tab setup

src/main/resources/
├── META-INF/mods.toml           # Mod metadata
├── assets/industrialmod/
│   └── lang/en_us.json          # Language file (English)
└── pack.mcmeta                   # Resource pack metadata
```

## Development

To add new items:
1. Register in `ModItems.java`
2. Add translation to `en_us.json`

To add new blocks:
1. Register in `ModBlocks.java`
2. Add translation to `en_us.json`

## License

MIT License
