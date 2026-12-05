# UMBRA: Call of Ancestors

Dark-fantasy shadow-heritage mod for Minecraft Java 1.20.1 / Forge 47.4.28.

## Milestone 0.9.0 — heritage signatures

- Added distinct luminous chest sigils to the controlled Shadow Form.
- Absorption uses branching fracture-like lines.
- Movement uses parallel streaks.
- Creation uses a connected geometric seal.
- Distortion uses broken, offset shards.
- Sigils inherit each heritage's established color and follow the animated torso.
- Replaced placeholder model maps with a proper opaque white atlas so model tinting is deterministic.
- The hidden Null heritage remains visually unrevealed; its dedicated form and story are intentionally not exposed yet.

The custom shadow shell follows the player's animated head, torso, arms, and legs. It is an overlay model, not yet a replacement entity renderer. Transformation animation, heritage-specific full-body patterns, and ability effects are still planned.

GitHub Actions is used as the compile check. Actual visual checks with different skins, modpacks, and dedicated-server multiplayer are still required before calling the feature fully verified.

## Progression

Heritage is opt-in. The first awakening occurs after a randomized delay; shadow coverage then advances through four stages. The G key toggles the first controlled Shadow Form at stage 4. The server validates and synchronizes the form state.

## Build

Requires JDK 17 and Gradle 8.8. Run `gradle build`; the jar is generated in `build/libs`.
