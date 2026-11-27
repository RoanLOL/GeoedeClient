# Performance notes

How to measure: stand in the same busy spot (for example a Hypixel lobby), wait 30 seconds, and read the F3 FPS.
Measure vanilla first (delete `config/geodeclient.json` and set each feature to 0/off), then turn on one feature at a time.

| Feature | Setting | Vanilla FPS | Geode FPS | Notes |
|---|---|---|---|---|
| Entity render distance | `entityRenderDistance = 64` | not measured yet | | |
| Tile entity render distance | `tileEntityRenderDistance = 48` | not measured yet | | |
| Particle cap | `maxParticles = 1000` | not measured yet | | |
| Armor stand hiding | `hideArmorStands = true` | not measured yet | | |
| Unfocused FPS limit | `unfocusedFps = 15` | n/a | | Check GPU/CPU use while alt-tabbed |
| Menu FPS limit | `menuFps = 60` | n/a | | Vanilla caps menus at 30 |

A `0` turns off the distance, particle and FPS limits.
