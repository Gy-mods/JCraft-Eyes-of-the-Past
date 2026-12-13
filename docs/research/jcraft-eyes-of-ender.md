# JCraft: Eyes of Ender: research notes

Researched 2026-12-13 for the **JCraft: Eyes of the Past** addon. Sources are linked at the end.

## The mod in short

| | |
|---|---|
| Full name | **JCRAFT: Eyes of Ender (JoJo)**, mod id `jcraft` |
| What it is | A combat mod based on JoJo's Bizarre Adventure: Stands from Parts 3 to 7, plus "specs" (non-Stand fighting styles). Mainly built for PvP, but Stands can also throw and break blocks, so they work in survival and PvE too. Also adds structures such as the vampire lair and the Hamon temple. |
| Minecraft | **1.20.1 only**, on **Forge and Fabric** (one codebase, built with Architectury) |
| Latest release | **0.18.2** (2026-10-09, both loaders). 0.18.3 betas (up to `0.18.3+b13`) are on their Maven, and development is active (last commit 2026-12-11). |
| Team | Authors in mods.toml: Arna, Ayutac, PlanetTeamSpeak. CurseForge lists Arna as head of development and ccavet as project manager. |
| Popularity | About 740k downloads on Modrinth alone, plus CurseForge. Several modpacks are built around it. |
| License | **All Rights Reserved.** The source is public on GitHub, but the code can't be copied. Addons are officially supported: they publish an Example Addon template and a Maven repo for addon developers. |
| Forge requirements | Forge 47.4+, Architectury API, AzureLib, Cloth Config, Player Animator, TerraBlender, Trimmed, MixinExtras. The 0.18.2 jar bundles all of them except Forge, so players only install JCraft (0.17.x still listed them as separate downloads). |

So an addon is exactly what the JCraft team expects people to make. We compile against their published jar and never ship any of their code.

## Gameplay basics (what players see)

- **Getting a Stand:** find or craft a **Stand Arrow** and right-click it. You get a random Stand.
  - The random pick uses **every obtainable, non-evolution Stand in the registry, addon Stands included.** Our Stands drop into the Stand Arrow pool automatically unless their data says `obtainable: false` or `evolution: true`.
- **Evolutions:** some Stands are evolved forms, e.g. Star Platinum: The World, Killer Queen: Bites the Dust, Gold Experience Requiem, C-Moon and Made in Heaven, Chariot Requiem, Purple Haze Distortion. They are flagged `evolution: true` in the stand data.
- **Specs** (fighting styles you can combine with a Stand): Brawler (craft boxing gloves), Anubis (craft Anubis), Vampirism (get hurt while wearing the Stone Mask), Hamon (added in 0.18.0), Ranger.
- **Help in game:** `/stand about` lists your Stand's moves, `/spec about` lists your spec's moves.
- **Combo Breaker:** crouch + jump.
- **Keybinds:** Stand Summon, Heavy, Barrage, Special 1, Special 2, Special 3, Ultimate, Utility, Dash, Combo Breaker, Cooldown Cancel. The light attack and stand throwing ("toss") are move slots too.
- **Mobs can have Stands too.** JCraft can give mobs a random Stand, and an addon entity can opt in to using Stands.

### Stands in 0.18.2 (registry ids)

`star_platinum`, `the_world`, `shadow_the_world`, `magicians_red`, `silver_chariot`, `hierophant_green`, `cream`, `the_fool`, `horus`, `the_sun`, `atum`, `osiris`, `killer_queen`, `the_hand`, `crazy_diamond`, `star_platinum_the_world`, `killer_queen_bites_the_dust`, `gold_experience`, `gold_experience_requiem`, `king_crimson`, `purple_haze`, `purple_haze_distortion`, `metallica`, `aerosmith`, `white_snake`, `c_moon`, `made_in_heaven`, `diver_down`, `foo_fighters`, `dragons_dream`, `mandom`, `cinderella`, `goo_goo_dolls`, `chariot_requiem`, `the_world_over_heaven`, plus `none`.

## How a Stand works inside JCraft (what we will code)

From JCraft's own guide (`doc/adding_stuff.md`), the Example Addon and the source:

1. **The Stand is an entity**: a class extending `StandEntity<MyStand, MyStand.State>`.
   - It has an inner `State` enum implementing `StandAnimationState`, with at least `IDLE` and `BLOCK`.
   - Each state plays an AzureLib animation (`AzCommand.create(JCraft.BASE_CONTROLLER, "<animation>", <play behavior>)`).
   - Hitbox: humanoid Stands use 0.6 × 1.8 blocks.
2. **Registration** (Architectury `DeferredRegister`):
   - the entity type plus its attributes (`EntityTypeRegistry` in our addon)
   - a `StandType` in JCraft's registry `JRegistries.STAND_TYPE_REGISTRY_KEY` (`StandTypeRegistry` in our addon)
3. **Moves** are objects, mapped to **move classes** (slots):
   `LIGHT, HEAVY, BARRAGE, SPECIAL1, SPECIAL2, SPECIAL3, ULTIMATE, UTILITY, TOSS`.
   A Stand builds its default `MoveSet` in code with `MoveSetManager.create(...)`.
4. **JCraft reads moves and Stand info from data packs.** The code-defined moveset has to be exported to JSON with data generation:
   - `data/<ns>/movesets/stand/<stand>/<move set>/<move class>/<move>.json`
   - `data/<ns>/stands/<stand>.json` (`StandData`)
5. **StandData** holds:
   - `info`: name, skin names, number of pros and cons, and optional combo tips (`free_space`)
   - `idle_distance` (default 1.25), `idle_rotation` and `block_distance` (default 0.75)
   - `evolution` (default false), `obtainable` (default true) and `summon_data`
6. **Rendering:** `StandEntityRenderer` plus assets made in Blockbench (AzureLib format): `geo/<stand>.geo.json`, `animations/<stand>.animation.json`, and one texture per skin.
7. **Lang keys** follow JCraft's pattern:
   - `entity.<ns>.<stand>`: name
   - `.info.desc`, `.info.pro1..n`, `.info.con1..n`, `.info.skin1..n`, `.info.freeSpace`: the text shown in `/stand about`

### Ready-made building blocks (we can reuse these instead of writing everything)

- **Shared moves** (`net.arna.jcraft.common.attack.moves.shared`):
  - basic hits: SimpleAttack, SimpleMultiHitAttack, SimpleUppercutAttack, SimpleHitscanAttack, RekkaAttack
  - barrages: BarrageAttack, MainBarrageAttack, ChargeBarrageAttack, KnockdownBarrageAttack
  - knockdowns: KnockdownAttack, KnockdownMultiHitAttack
  - utility: GrabAttack, CounterMissMove, HealMove, JumpMove, RestorationAttack, MovementSlowingSimpleAttack, SimpleHoldableMove, NoOpMove
  - special: TimeStopMove, TimeSkipMove, PilotModeMove, TossMove, TossChargeMove
- **Base classes for custom moves** (`net.arna.jcraft.api.attack.moves`): AbstractMove, AbstractSimpleAttack, AbstractMultiHitAttack, AbstractBarrageAttack, AbstractChargeAttack, AbstractCounterAttack, AbstractGrabAttack, AbstractHitscanAttack, AbstractHoldableMove, AbstractTimeStopMove, AbstractTossMove, AbstractUppercutAttack.
- Every official Stand's moves are in their own package (`...moves.starplatinum`, `...moves.kingcrimson`, ...). They are handy as references for how unusual powers were done. We read them for reference only and never copy them.
- Addons can also add **specs, move types, move conditions and move actions** through the other registries in `JRegistries`.

## How our addon is set up (decisions already made)

- **Forge only, one Gradle module**, built with **Architectury Loom 1.10**, the same tool JCraft uses (Gradle 8.14.2, Java 17, Mojang mappings).
  - The official template has three modules (common/fabric/forge) and runs data generation through Fabric. We kept only Forge.
  - JCraft's datagen helpers only exist for Fabric, so `datagen/` has small Forge versions that write the same file layout: `CodecDataProvider`, `StandDataProvider` and `MoveSetProvider`.
- **Depends on `net.arna:jcraft-forge:0.18.2`** from `https://maven.jcraft-eoe.com/releases`, plus Architectury and AzureLib for compiling.
  - It is not transitive, because JCraft's POM also pulls in FTB Chunks, WTHIT and other mods its team only uses for testing.
  - JCraft's other requirements are added as runtime-only dependencies, so the game starts from Gradle.
- **Checked on 2026-12-13:**
  - `gradlew build` passes.
  - `gradlew runData` starts Forge 47.4.0 with JCraft 0.18.2, Architectury, AzureLib, Player Animator, Cloth Config, TerraBlender, Trimmed and MixinExtras plus our addon. The addon loads and its data provider runs with no errors.
- **Not checked yet:** a real Stand in game (there are none yet) and `runClient`.

## Things to keep in mind

- **The API still moves.** Some `MoveSetManager.create` overloads are already deprecated in 0.18. Keep the JCraft version pinned (`jcraft_version` in gradle.properties), and rebuild and retest after every update.
- The moveset JSON layout is JCraft's convention (`MoveSetProvider` mirrors it). If a JCraft update changes it, compare with their `datagen/api` folder.
- Their Discord, linked on the mod page, is where addon developers get help.

## Sources

- CurseForge: <https://www.curseforge.com/minecraft/mc-mods/jcraft-eyes-of-ender>
- Modrinth (project data and description): <https://modrinth.com/mod/jojo-eyes-of-ender>
- Source code: <https://github.com/JCraft-EoE/jcraft-eoe> (branch `arch/1.20.1`, especially `doc/adding_stuff.md`)
- Example Addon: <https://github.com/JCraft-EoE/Example-Addon>
- Maven: <https://maven.jcraft-eoe.com/releases> (`net.arna:jcraft-forge`, `jcraft-common`, `jcraft-fabric`, `jcraft-datagen-api`)
- Community wiki (Trello): <https://trello.com/b/B5Q7ZthB/jojo-eyes-of-ender-community-trello>
