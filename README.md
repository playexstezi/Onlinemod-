# UMBRA: Call of Ancestors

Dark-fantasy shadow-heritage mod for Minecraft Java 1.20.1 / Forge 47.4.28.

## Milestone 0.4.0 — synchronized shadow state foundation

- Shadow heritage, awakening state, stage, energy, and trust are synchronized from server to client.
- The joining player receives their own current state.
- Players tracking another player receive that player's state, supporting future shared rendering of transformations.
- Heritage selection immediately synchronizes the selected state.
- The first awakening synchronizes its resulting stage and energy.
- The server remains authoritative; clients only mirror the received state.

This milestone adds the data path required for multiplayer visuals. It does not yet render shadow eyes, hands, body coverage, or animations. Those are separate upcoming tasks. Build and in-game multiplayer testing are still required.

## Milestone 0.5.0 — first visible shadow manifestation

- Added a client-side player render layer without replacing the vanilla player model or skin.
- The first awakening now displays heritage-tinted glowing eyes and subtle shadow marks on both hands.
- The layer reads the synchronized player capability, so the same visual state can be rendered for other players in multiplayer.
- No third-party rendering library or additional runtime dependency was introduced.

This is the first visual stage only. Full arm coverage, body corruption stages, transformation animations, and custom shadow models are not implemented yet. In-game visual verification, including slim skins and dedicated-server multiplayer, is still required.

## Previous milestone — first awakening foundation

Players who actively choose a heritage experience a randomized first-awakening event after 2–8 in-game minutes. Players who decline remain outside the system. The event is saved in player capability data and happens only once, with soul particles, an eerie sound, brief effects, and heritage-specific first voice lines.

## Design rules

- Heritage is opt-in; a player who declines remains a normal player.
- The server is authoritative for progression and future abilities.
- Each player has independent progression data.
- Compatibility and multiplayer correctness take priority over shortcuts.
- Features are not marked complete until they build and are tested in-game.

## Build

Requires JDK 17 and Gradle 8.8. Run `gradle build`; the jar is generated in `build/libs`.

## Next milestones

1. Add the first actual shadow visuals: eyes and hands, then gradual body coverage.
2. Add heritage-specific skill trees and shared shadow-clone combat techniques.
3. Implement transformations, living armor, between-space recovery, and the Shadow Realm.
4. Add story content and broad modpack compatibility tests.
