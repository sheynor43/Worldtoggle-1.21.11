# WorldToggle

*[Русская версия](README.ru.md)*

A server-side mod that keeps the **Nether** and the **End** closed until an admin opens them, and bans **elytra in the End**. Made for the Sector 43 Minecraft server.

| Version | Platform | Minecraft |
|---|---|---|
| 2.0.0 | NeoForge (this repository's source) | 26.1.2 |
| 1.0 | Paper plugin (jar in the [releases](https://github.com/sheynor43/Worldtoggle-1.21.11/releases), no source) | 1.21.11 |

## Features

- Portals to a disabled dimension don't work: the player stays where they are and sees a message above the hotbar. Creative players can still pass (can be turned off).
- The state is saved with the world and survives restarts. In a new world both dimensions are disabled by default (configurable).
- Every toggle is announced in chat.
- **No elytra in the End:** elytra (and any other chest item that can glide) are moved to the inventory, or dropped if it is full.
- Server-side only: players don't need to install it.
- Russian or English messages.

## Installation

1. Install a NeoForge 26.1.2 server (Java 25).
2. Put `worldtoggle-2.0.0.jar` from the [releases](https://github.com/sheynor43/Worldtoggle-1.21.11/releases) into `mods/`.
3. Start the server.

## Commands

| Command | What it does |
|---|---|
| `/worldtoggle` or `/worldtoggle status` | Show whether the Nether and End are enabled |
| `/worldtoggle nether on\|off` | Enable or disable the Nether |
| `/worldtoggle end on\|off` | Enable or disable the End |
| `/worldtoggle nether` / `/worldtoggle end` | Toggle |

## Permissions

| Permission | Default | What it gives |
|---|---|---|
| `worldtoggle.admin` | operators | `/worldtoggle` |

Permissions go through the NeoForge PermissionAPI, so LuckPerms can grant them.

## Config

`config/worldtoggle-server.toml`:

| Option | Default | Meaning |
|---|---|---|
| `language` | `ru` | Message language: `ru` or `en` |
| `netherEnabledByDefault` | false | Nether state in a new world |
| `endEnabledByDefault` | false | End state in a new world |
| `creativeBypass` | true | Creative players can use portals to disabled dimensions |
| `noElytraInEnd` | true | Take elytra off in the End |

## Building

```bash
./gradlew build
```

The jar is written to `build/libs/`.

## License

[MIT](LICENSE)
