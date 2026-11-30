# UMBRA: Call of Ancestors

Dark-fantasy shadow-heritage mod for Minecraft Java 1.20.1 / Forge 47.4.28.

## Milestone 0.1.0 — technical foundation

Implemented: Forge project scaffold, Java 17 toolchain, persistent player shadow-data capability, heritage identifiers (None, Absorption, Movement, Creation, Distortion, hidden Null), and persistent awakening stage, energy, trust, and awakening state. Shadow data is copied when the player entity is cloned.

Not implemented yet: heritage selection UI, network synchronization, awakening events, visuals, abilities, living armor, dimensions, and story content.

## Design rules
- Heritage is opt-in; a player who declines remains a normal player.
- Server authority will govern progression, energy, transformations, and combat.
- Every player has independent progression data.
- Null remains hidden until discovered.
- Features are not marked complete until built and tested in-game.

## Build
Requires JDK 17 and Gradle 8.x. Run gradle build. The jar is generated in build/libs.

## Planned milestones
1. Heritage choice and synchronization.
2. Uncontrolled awakening and gradual body corruption.
3. Shadow voice and relationship system.
4. Heritage skill trees and shared shadow-clone combat techniques.
5. Transformations, shadow double, and living armor.
6. Between-space recovery and Shadow Realm dimension.
7. Story, multiplayer validation, and compatibility testing.
