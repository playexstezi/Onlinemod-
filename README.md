# UMBRA: Call of Ancestors

Dark-fantasy shadow-heritage mod for Minecraft Java 1.20.1 / Forge 47.4.28.

## Milestone 0.3.0 — first awakening foundation

Added the first server-side awakening event for players who actively chose a heritage:
- The awakening begins after a randomized in-game delay of 2–8 minutes after choosing.
- Players who decline the heritage never enter this system.
- The event is saved in player capability data and happens only once.
- A brief darkness/slowdown effect, soul particles, an eerie sound, and heritage-specific first voice lines mark the event.
- The awakening stage and initial shadow energy are stored server-side.

This is the narrative/mechanical first-awakening foundation. Actual visible body transformation, animated shadow coverage, voice audio, and later stages are not implemented yet. Build and in-game multiplayer testing are still required.

## Design rules
- Heritage is opt-in; a player who declines remains a normal player.
- The server is authoritative for progression and future abilities.
- Each player has independent progression data.
- Compatibility and multiplayer correctness take priority over shortcuts.

## Build
Requires JDK 17 and Gradle 8.8. Run gradle build; the jar is generated in build/libs.

## Next milestones
1. Test the first-awakening flow on client and dedicated server.
2. Add synchronized visual corruption stages and the Shadow voice system.
3. Add heritage-specific skill trees and shared shadow-clone combat techniques.
4. Implement transformations, living armor, between-space recovery, and the Shadow Realm.
5. Add story content and broad modpack compatibility tests.

Features are not marked complete until they build and are tested in-game.
