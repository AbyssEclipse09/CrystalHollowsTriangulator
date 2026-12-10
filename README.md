# Crystal Hollows Compass Triangulator — Forge 1.8.9

A client-side starter mod for Minecraft 1.8.9 / Forge 11.15.1.2318.

## Current v1.0 features

- Detects right-clicks while holding an item whose display name contains `Wishing Compass` or `Nearest Location Compass`.
- Saves two player positions and camera yaw readings.
- Shows saved readings in a small HUD.
- Includes a two-ray intersection solver.
- Displays an estimated X/Z waypoint and distance after a valid solve.
- Client-side command `/triangulate`.

## Important limitation

**This first build does not yet read Fakepixel's actual pink compass needle bearing.**
It records camera yaw only as diagnostic information. Camera yaw is not the same thing as the compass bearing, so do not use it as a target bearing.

Minecraft 1.8.9 handles the vanilla compass animation in `TextureCompass`; it is not exposed as a simple item-property getter. A server-custom compass may also use custom rendering. The bearing-reader needs a separate calibration/implementation step before automatic exact triangulation can be trusted.

## Commands

- `/triangulate` — show usage
- `/triangulate show` — display saved readings
- `/triangulate reset` — clear readings and waypoint
- `/triangulate bearing <minecraft-yaw>` — manually set the bearing for the latest reading
- `/triangulate solve` — intersect the two bearing rays
- `/triangulate hud` — toggle the HUD

### Bearing convention for manual tests

The solver uses Minecraft yaw convention:

- `0` = +Z
- `90` = -X
- `-90` = +X
- `180` or `-180` = -Z

The two bearing values must describe the **world direction of the compass target**, not the player's camera yaw.

## Build

Use Java 8 and a Gradle version compatible with ForgeGradle 2.1.

1. Install the Forge 1.8.9 MDK / set up ForgeGradle 2.1.
2. Open this folder as a Gradle project in IntelliJ IDEA or Eclipse.
3. Run `setupDecompWorkspace` if your environment requires it.
4. Run `build`.
5. The jar will be in `build/libs/`.

This is source code, not a precompiled jar. It has not been compiled against your local Forge installation in this environment.

## Troubleshooting

If the mod does not detect your compass, tell me the exact item display name shown when hovering over it in your inventory. The server may use a custom name or formatting.


## GitHub Actions cloud build

This project includes `.github/workflows/build.yml`. Upload the **contents** of this folder to the root of a GitHub repository, then open the repository's **Actions** tab. The workflow runs on pushes to `main` and can also be started with **Run workflow**. When it succeeds, open the workflow run, scroll to **Artifacts**, and download `CrystalHollowsTriangulator-jar`.

Note: this is an experimental legacy ForgeGradle 2.1 build. The workflow may fail if old dependencies/repositories are no longer available. A successful build only compiles the current starter mod; automatic compass needle reading is not implemented yet.
