# Geode Client: milestone 1 spec

An Ornithe (Fabric-for-legacy) client mod for Minecraft 1.8.9 that puts performance first for PvP.
Mappings are Feather, so class and method names differ from MCP/Forge names. Look them up in the
generated sources (`gradlew genSources`), and don't guess.

## Rules
- Everything here is original code. Don't copy code from OptiFine, Lunar, Badlion or any other closed client.
  Code from GPL/LGPL/CC0 projects can be used only with credit and a compatible license.
- No combat advantage features: no reach, hitbox changes, autoclicker, aim help or x-ray. Keep it within Hypixel's allowed-mods rules.
- Hot paths (render, tick) must not allocate. Read config fields directly from `GeodeConfig.V`.
- Every mixin uses the `geodeclient$` prefix for injected members and gets listed in `geodeclient.mixins.json` under `client`.

## Performance features
1. **Entity render distance**: skip rendering living entities further than `entityRenderDistance` blocks from the camera. Never hide the local player, and never hide players closer than 16 blocks.
2. **Tile entity render distance**: skip block entities (chests, signs, skulls, banners) beyond `tileEntityRenderDistance`.
3. **Particle cap**: limit total particles to `maxParticles`. Drop new particles once the cap is reached, instead of evicting old ones.
4. **Armor stand hiding** (optional, off by default): skip rendering armor stands that have no custom name.
5. **FPS limiter**: cap FPS at `unfocusedFps` when the window isn't focused, and at `menuFps` on screens with no world loaded.
6. Measure each feature against vanilla, with F3 FPS in a busy spot such as a Hypixel lobby. Keep a short note in `PERF.md`.

## PvP HUD
- FPS and CPS text at (`hudX`, `hudY`).
- Keystrokes (W, A, S, D, LMB, RMB with CPS, and space) at (`keystrokesX`, `keystrokesY`). Highlight a key while it's held.
- Toggle sprint: when it's on, pressing the sprint key toggles a latched sprint state.
- Count CPS by hooking mouse button presses into `CpsTracker.LEFT` and `CpsTracker.RIGHT`.
- Draw with the vanilla font renderer and simple filled rectangles. Batch the work and do nothing when a feature is off.

## Later milestones (not now)
- In-game config screen (possibly OneConfig, which targets Ornithe 1.8.9 under LGPL-3.0).
- Chunk rebuild and render optimizations, plus fast math and lighting tweaks.
- A fork of the OneClient launcher (Rust, GPL-3.0) locked to 1.8.9 that ships this mod.
