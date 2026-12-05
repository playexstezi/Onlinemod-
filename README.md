# UMBRA: Call of Ancestors

Dark-fantasy shadow-heritage mod for Minecraft Java 1.20.1 / Forge 47.4.28.

## Milestone 0.13.0 — Living Armor visual pass

- Added a dedicated player render layer for the living armor, following the player's animated head, torso, arms, and legs.
- The armor uses a dark graphite shell with a distinct emissive pattern for Absorption, Movement, Creation, Distortion, and the hidden Null heritage.
- Armor pieces appear in sequence as the five-stage formation progresses. Each stage keeps its equipment in the real vanilla armor slots.
- Every absorbed hit updates the armor pieces with synchronized hit data. Red fracture lines become more visible as the armor approaches its seventh and final hit.
- The seventh hit breaks the complete set and begins the five-minute recovery period.
- Existing equipment is never overwritten: all four armor slots must be empty before activation.
- Formation and hit tracking remain server-authoritative; equipped item data carries the visual heritage and damage state to observing clients.

## Living Armor controls

Press **H** after reaching awakening stage 4. Formation costs 10 shadow energy. One armor piece appears every 30 seconds; the final stage completes the set. The completed armor absorbs seven valid incoming damage events.

## Previous milestones

Shadow Form gradually emerges from head to torso, arms, and legs, and disperses in reverse order. Heritage sigils are present on the torso for the four revealed heritages.

GitHub Actions is used as the compile check. Actual in-game checks with different skins, modpacks, and dedicated-server multiplayer are still required before calling features fully verified.

## Build

Requires JDK 17 and Gradle 8.8. Run `gradle build`; the jar is generated in `build/libs`.
