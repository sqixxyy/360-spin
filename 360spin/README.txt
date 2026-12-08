360Spin — Minecraft 1.21.11 / Fabric

What it does
- Adds a keybind named "360Spin: Spin" under Options > Controls > Key Binds.
- Default key: R.
- Press once to set your yaw to its current value + 360 degrees, then restore the original yaw on the next client tick.
- This is a very brief rotation-state change, not a visible animated camera spin. Since the starting and ending directions are identical, many servers/anti-cheat systems may normalize or ignore the 360-degree difference.

Build
- Requires Java 21 and Gradle 9.2.1 or a compatible Gradle installation.
- From this folder run: gradle build
- The built mod jar will be in build/libs/360spin-1.0.0.jar

Install
- Put the built JAR in your Minecraft instance's mods folder.
- Use Minecraft 1.21.11, Fabric Loader 0.18.1 or newer, and Fabric API 0.141.7+1.21.11 or newer for 1.21.11.
