# UMBRA: Call of Ancestors

Dark-fantasy shadow-heritage mod for Minecraft Java 1.20.1 / Forge 47.4.28.

## Milestone 0.6.0 — gradual shadow coverage

- Fixed player renderer registration for both default and slim player models using the Forge 1.20.1 AddLayers API.
- Added a four-stage visual progression after the first awakening.
- Stage 1 shows heritage-tinted eyes and fine marks on the hands.
- Stage 2 adds translucent shadow coverage to both arms.
- Stage 3 extends the coverage to the torso.
- Stage 4 extends it to the head and legs, completing the first full-body shadow appearance.
- Stage progression is stored in player capability data and synchronized to tracking players.
- Each later stage currently advances after five in-game minutes. This is a temporary progression foundation; training-based unlock conditions and transformation control are planned separately.
- Added a separate translucent coverage texture; no external rendering library was introduced.

This is not yet the freely controlled full Shadow form. Custom animated transformation, heritage-specific full models, and living armor remain unimplemented. Visual appearance must still be checked in-game with both classic and slim skins and on a dedicated server.

## Multiplayer and data foundation

The server owns heritage, awakening state, stage, energy, trust, and progression timers. Clients receive a mirror of that state on login and when they begin tracking another player.

## First awakening

Players who actively choose a heritage experience a randomized first-awakening event after 2–8 in-game minutes. Players who decline remain outside the system. The event is saved and happens only once, with soul particles, an eerie sound, brief effects, and heritage-specific first voice lines.

## Design rules

- Heritage is opt-in; a player who declines remains a normal player.
- The server is authoritative for progression and future abilities.
- Each player has independent progression data.
- Compatibility and multiplayer correctness take priority over shortcuts.
- Features are not marked complete until they build and are tested in-game.

## Build

Requires JDK 17 and Gradle 8.8. Run `gradle build`; the jar is generated in `build/libs`.
