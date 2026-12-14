# JCraft: Eyes of the Past

An addon for **[JCraft: Eyes of Ender](https://www.curseforge.com/minecraft/mc-mods/jcraft-eyes-of-ender)** (Minecraft 1.20.1, Forge) that adds fan-made Stands based on old Minecraft legends: creepypasta entities and classic Hypixel-era villains.

**Status:** project skeleton. It builds and loads together with JCraft 0.18.2, but has no Stands yet.
The research behind it is in [docs/research](docs/research):
- [jcraft-eyes-of-ender.md](docs/research/jcraft-eyes-of-ender.md): how JCraft and its addon system work
- [minecraft-creepypastas.md](docs/research/minecraft-creepypastas.md): the characters

## Planned Stands

| # | Stand | Where it comes from | Model |
|---|---|---|---|
| 1 | Herobrine | The original Minecraft legend (2010) | Shared humanoid base |
| 2 | Null | Classic creepypasta; the "pitch-black player" | Shared humanoid base |
| 3 | Entity 303 | Creepypasta: the fired Mojang developer turned hacker | Shared humanoid base |
| 4 | Entity 404 | Creepypasta: "404 Not Found", tied to Entity 303 | Shared humanoid base |
| 5 | Entity 422 | ERROR 422, the "lost version" whose code came alive ("The Glitch") | Shared humanoid base |
| 6 | Lick | Old legend: the masked thing at the back of dark caves | Shared humanoid base |
| 7 | Dreadlord | Hypixel Mega Walls class, villain of Squared Media's *Animation Life 2* | Own model |
| 8 | Angel of Death | Guardian of the Hypixel SkyWars Soul Well, villain of Squared Media's *Animation Life* | Own model |

The first six share one humanoid base model (different skins and attachments). Details on each character are in [minecraft-creepypastas.md](docs/research/minecraft-creepypastas.md).
The planned moves of all eight (not coded yet) are in [docs/stands/movesets.md](docs/stands/movesets.md).

## For players

- Minecraft 1.20.1 with Forge 47.4 or newer
- JCraft: Eyes of Ender 0.18.2 or newer (it bundles its own libraries)
- this addon's jar in the `mods` folder

## Building and running

```powershell
.\gradlew build
```

The jar ends up in `build\libs\jcraft_eyes_of_the_past-<version>.jar`. The first build downloads Minecraft, Forge and JCraft and takes a few minutes.

| Command | What it does |
|---|---|
| `.\gradlew runClient` | Starts the game with JCraft and this addon |
| `.\gradlew runServer` | Starts a dedicated server (asks you to accept the EULA in `run\eula.txt` first) |
| `.\gradlew runData` | Regenerates the Stand data and movesets in `src\generated\resources` |

IntelliJ: open the folder as a Gradle project, and the run configurations are created automatically.

## Project layout

```
src/main/java/com/jcrafteyesofthepast/
  JCraftEyesOfThePast.java       entry point (registers everything)
  common/register/           EntityTypeRegistry + StandTypeRegistry (one entry each per Stand)
  client/                    renderers (client only)
  datagen/                   writes JCraft's Stand data + moveset JSON (Forge versions of JCraft's Fabric helpers)
src/main/resources/          mods.toml, mixin config, assets/jcraft_eyes_of_the_past/...
src/generated/resources/     output of runData; ships in the jar, so commit it
docs/research/               research notes
```

## Adding a Stand (checklist)

1. **Entity:** `common/stand/<Name>Entity.java` extends `StandEntity<<Name>Entity, <Name>Entity.State>`. It contains:
   - a `State` enum (`IDLE`, `BLOCK`, plus one entry per move animation)
   - `MOVE_SET` (`MoveSetManager.create(...)`)
   - `DATA` (`StandData`)
2. **Register it:** an entity type plus attributes in `EntityTypeRegistry`, and a `StandType` in `StandTypeRegistry`.
3. **Renderer:** register one in `JCraftEyesOfThePastClient` (usually JCraft's `StandEntityRenderer`).
4. **Assets** from Blockbench (AzureLib format), in `assets/jcraft_eyes_of_the_past/`:
   - `geo/<name>.geo.json`
   - `animations/<name>.animation.json`
   - one texture per skin
5. **Lang** in `assets/jcraft_eyes_of_the_past/lang/en_us.json`: `entity.jcraft_eyes_of_the_past.<name>`, plus `.info.desc`, `.info.proN`, `.info.conN` and `.info.skinN`.
6. **Datagen:** add the Stand to `StandDataProvider`, and give it a `MoveSetProvider` in `DataGenerators`. Then run `.\gradlew runData`.
7. **Test:** `.\gradlew runClient`, then get the Stand with a Stand Arrow or JCraft's `/stand` commands.

JCraft's own guide for the same steps is in their repo: [doc/adding_stuff.md](https://github.com/JCraft-EoE/jcraft-eoe/blob/arch/1.20.1/doc/adding_stuff.md). Their [Example Addon](https://github.com/JCraft-EoE/Example-Addon) has a complete example Stand.

## Versions

All versions are set in `gradle.properties`:

| Part | Version |
|---|---|
| Minecraft | 1.20.1 |
| Forge | 47.4.0 |
| JCraft | 0.18.2 |
| Architectury API | 9.2.14 |
| AzureLib | 3.1.10 |
| Build tools | Architectury Loom 1.10, Gradle 8.14.2, Java 17 |

## License

MIT, see [LICENSE](LICENSE). JCraft: Eyes of Ender itself is All Rights Reserved: this addon only depends on it and contains none of its code or assets.

The Stands are fan-made tributes. Herobrine and the other creepypastas are community folklore. Dreadlord and the Angel of Death come from Hypixel and Squared Media's animations, and the models and textures here are our own designs.
