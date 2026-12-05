# UMBRA: Call of Ancestors

Dark-fantasy shadow-heritage mod for Minecraft Java 1.20.1 / Forge 47.4.28.

## Milestone 0.8.0 — dedicated Shadow Form model

- Added a separate shadow-form geometry rendered as a slightly expanded silhouette around the player's animated model.
- The model follows head, torso, arm, and leg rotations, preserving walking and looking animations.
- Added heritage-tinted, full-bright eyes.
- The form is shown only while the server-synchronized Shadow Form state is active.
- Classic and slim player skins share the same shadow silhouette geometry.
- The normal player skin remains the source of animation and movement; this is a custom overlay model, not yet a replacement entity renderer.
- The current model is intentionally minimal. Heritage-specific patterns, transformation animation, and unique ability effects are still planned.

The GitHub Actions build is the compile check. Actual visual checks with different skins, modpacks, and dedicated-server multiplayer are still required before calling the feature fully verified.

## Progression

Heritage is opt-in. The first awakening occurs after a randomized delay; shadow coverage then advances through four stages. The G key toggles the first controlled Shadow Form at stage 4. The server validates and synchronizes the form state.

## Build

Requires JDK 17 and Gradle 8.8. Run `gradle build`; the jar is generated in `build/libs`.
