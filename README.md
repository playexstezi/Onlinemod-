# UMBRA: Call of Ancestors

Dark-fantasy shadow-heritage mod for Minecraft Java 1.20.1 / Forge 47.4.28.

## Milestone 0.12.0 — Living Shadow Armor foundation

- Added four dedicated equipment items: helmet, chestplate, leggings, and boots. They occupy actual vanilla armor slots.
- Press H after reaching awakening stage 4 to begin formation. The armor takes five stages, with one additional equipment piece forming every 30 seconds; stage five completes the set.
- Activation requires all armor slots to be empty. Existing equipment is never overwritten or deleted.
- Formation is server-authoritative and its progress is saved with player capability data.
- The armor costs 10 shadow energy. At stage five, each valid incoming damage event is absorbed as one hit. Exactly seven hits are absorbed; the seventh breaks the armor and starts a five-minute recovery period.
- Removing one of the formed pieces manually ends the protection state, preventing an incomplete set from granting protection.
- This is the first functional foundation. Heritage-specific armor appearance, detailed formation animation, and multiplayer visual polish remain to be implemented and tested.

## Previous milestones

Shadow Form gradually emerges from head to torso, arms, and legs, and disperses in reverse order. Heritage sigils are present on the torso for the four revealed heritages.

GitHub Actions is used as the compile check. Actual in-game checks with different skins, modpacks, and dedicated-server multiplayer are still required before calling features fully verified.

## Build

Requires JDK 17 and Gradle 8.8. Run `gradle build`; the jar is generated in `build/libs`.
