# Boats on Lava Longer – Minecraft Mod

Boats on Lava Longer is a Fabric Minecraft mod that lets boats survive brief contact with lava by delaying lava damage for 5 game ticks. Boats entering lava normally burn and take damage immediately; with this mod installed, each boat gets a short grace window during which it does not take lava damage and does not catch fire, after which vanilla lava behaviour resumes. The grace window logic is implemented with a Mixin into the boat damage method (`AbstractBoat#lavaHurt`) and works on both the client and server sides, making it a client-side mod that also runs correctly on dedicated servers.

## Install

1. Install the Fabric Loader (version 0.20.1 or newer) for Minecraft 1.21.11.
2. Build or download the mod jar (`lava_boats-1.0.0.jar`).
3. Place the jar in your `mods` folder:
   - Singleplayer: `.minecraft/mods`
   - Dedicated server: `server/mods`
4. Launch the game (or server) with the Fabric profile for Minecraft 1.21.11.
5. Confirm the log line "Lava Boats loaded" appears on startup.

## Use

1. Launch Minecraft 1.21.11 with the Fabric profile and the mod installed.
2. Place a boat near lava as usual (crafting recipe and placement are unchanged).
3. Push or drive the boat into lava. The boat stays intact and unburned for 5 game ticks after first contact with lava.
4. After the 5-tick window, the boat takes lava damage exactly like in vanilla Minecraft.
5. Each boat tracks its own first contact with lava; the protection applies once per boat from the moment it first touches lava.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/98f19e0d-b6cd-43ec-8dc4-d905c5b8a935?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=98f19e0d-b6cd-43ec-8dc4-d905c5b8a935
