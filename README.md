# UMBRA: Call of Ancestors

Dark-fantasy shadow-heritage mod for Minecraft Java 1.20.1 / Forge 47.4.28.

## Milestone 0.7.0 — first controllable Shadow Form

- Added a server-authoritative transformation toggle on the G key.
- The transformation becomes available only after the player reaches awakening stage 4.
- The active form applies the heritage-tinted shadow layer to the complete player model, including headwear, jacket, sleeves, and trousers.
- The selected heritage determines the visual tint; the synchronized form state is visible to other players and is saved with player data.
- The player can return to the normal appearance by pressing G again.
- Players below stage 4 cannot activate the form by sending a modified client packet; the server validates the requirement.

This is the first functional visual transformation using the vanilla player model. It is not yet a separate custom Null-like model, does not include transformation animation, and does not add combat abilities or the living armor. Those remain separate milestones. In-game verification on classic/slim skins and dedicated-server multiplayer is still required.

## Gradual awakening

After the first awakening, shadow coverage expands through four stages. Each later stage currently advances after five in-game minutes. This is a temporary progression foundation; training-based unlock conditions and transformation control can be expanded separately.

## Multiplayer and data foundation

The server owns heritage, awakening state, stage, energy, trust, progression timers, and Shadow Form activation. Clients receive state on login and when they begin tracking another player.

## First awakening

Players who actively choose a heritage experience a randomized first-awakening event after 2–8 in-game minutes. Players who decline remain outside the system.

## Design rules

- Heritage is opt-in; a player who declines remains a normal player.
- The server is authoritative for progression and future abilities.
- Each player has independent progression data.
- Compatibility and multiplayer correctness take priority over shortcuts.
- Features are not marked complete until they build and are tested in-game.

## Build

Requires JDK 17 and Gradle 8.8. Run `gradle build`; the jar is generated in `build/libs`.
