# Gaia Dimension
[![Discord](https://img.shields.io/discord/404597598633328643.svg)](https://discord.gg/g7BBHB6)

Basked under an eternal sun, a world preserved in time, a land sprouting with crystals and minerals, the ground seeping a mysterious energy. Welcome to Gaia.

This is the official repository of the Gaia Dimension mod. Report bugs, create pull requests, or just browse the code at your own pace.

## License
All code within `src/main/java` are protected under LGPL 3.0. In layman's terms, you may reuse the code provided, but you must license your source the same way. You cannot change this license.

All textures and assets within `src/main/resources` are not licensed and are therefore protected by All Rights Reserved by default. You cannot reuse these assets without permission.

Sounds within the `src/main/resources/assets/gaiadimension/sounds` directory are created using modified sounds from [Freesound](https://freesound.org/). The original sound files are licensed as CC0, but the resulting assets are protected under All Rights Reserved.

## Contributing
Before starting any contribution, make sure to read up on the Contributing Guidelines.

Setting up the project is as simple as opening build.gradle as a new project.

## Maven
Gaia Dimension is hosted on a maven for use in downloading for projects.

To set it up, add this to your build.gradle:
```
repositories {
    maven {
        url 'https://maven.tamaized.com/releases/'
    }
}

dependencies {
    implementation fg.deobf("androsa:gaiadimension:${version}"
}
```

`${version}` may be swapped out for any valid configuration of the mod's version, that is (minecraft version)-(mod version).
