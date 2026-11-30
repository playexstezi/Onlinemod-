# UMBRA: Call of Ancestors

Dark-fantasy shadow-heritage mod for Minecraft Java 1.20.1 / Forge 47.4.28.

## Milestone 0.2.0 — heritage choice

Added source for a first-join heritage selection screen, four selectable public lineages (Absorption, Movement, Creation, Distortion), and a clear opt-out choice. The hidden Null lineage cannot be selected from this menu.

The server validates and stores the selection in the player's persistent capability. The choice is copied when the player entity is cloned. A network channel carries the screen-open and choice messages.

The UI and networking still require a successful Forge build and in-game client/dedicated-server testing before being called verified.

## Design rules
- Heritage is opt-in; a player who declines remains a normal player.
- The server is authoritative for progression and future abilities.
- Each player has independent progression data.
- Compatibility and multiplayer correctness take priority over shortcuts.

## Build
Requires JDK 17 and Gradle 8.x. Run gradle build; the jar is generated in build/libs.

## Next milestones
1. Test the selection flow on client and dedicated server; fix build/runtime issues.
2. Add controlled server-to-client progression synchronization.
3. Implement uncontrolled awakening and gradual body corruption.
4. Add the Shadow voice and relationship system.
5. Add heritage-specific skill trees and shared shadow-clone combat techniques.
6. Implement transformations, living armor, between-space recovery, and the Shadow Realm.
7. Add story content and broad modpack compatibility tests.

Features are not marked complete until they build and are tested in-game.
