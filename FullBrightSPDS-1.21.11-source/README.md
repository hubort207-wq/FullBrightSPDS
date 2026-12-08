# FullBrightSPDS (Fabric client mod)

## What it does
- Spear must be in hotbar slot **9**.
- Hold left mouse (attack) while holding an eligible item.
- The mod temporarily selects hotbar slot 9.
- Release left mouse and it returns to the hotbar slot you were using.
- It will not trigger while holding swords, axes, maces, tridents, bows, crossbows, or a spear.
- Empty hand, Wind Charge, Golden Apples, and other non-weapon items are eligible.

## Build (Minecraft 1.21.11)
Requirements: Java 21 and an internet connection.

On Windows:
1. Open this folder in IntelliJ IDEA (or another Gradle-compatible IDE).
2. Let Gradle sync and download Fabric/Minecraft dependencies.
3. Run the Gradle task `build`.
4. The mod jar will be in `build/libs/`.

## Install in XMCL
1. Make or open a **Fabric 1.21.11** instance in XMCL.
2. Launch it once, then close Minecraft.
3. Open that instance's game directory and its `mods` folder.
4. Put the built `FullBrightSPDS-1.0.0.jar` in `mods`.
5. Make sure Fabric API for Minecraft 1.21.11 is also installed.

## Important
This ZIP contains separate source projects for **Minecraft 1.21.11** and **Minecraft 26.2**. Build each project with its matching Java version: Java 21 for 1.21.11, Java 25 for 26.2. The 26.2 project uses the newer non-remapping Loom plugin. This package is source code, not precompiled jars.
