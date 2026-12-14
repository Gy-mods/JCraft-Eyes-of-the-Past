# Moveset plan: the first eight Stands

Plan from 2026-12-14, nothing is coded yet. These Stands are meant to be **overpowered** and need no JoJo references.
Moves marked **(your idea)** come from your notes. The numbers (seconds, blocks) are starting values to tune in game.

**How JCraft moves work.** Every Stand has these slots: **Light, Heavy, Barrage, Special 1–3, Ultimate, Utility, Throw**.
- Any slot can also have a **crouch version** (↳ crouch) and an **in-air version** (↳ in air).
- A **Passive** is always on while the Stand is summoned.

## Overview

| # | Stand | Theme | Signature mechanic | Build difficulty |
|---|---|---|---|---|
| 1 | Herobrine | God of the old world | Time stop + lightning + diamond pickaxe | Medium |
| 2 | Null | The missing reference | Teleports everywhere, marks, fake crash | Medium |
| 3 | Entity 303 | The fired developer | Clones that vanish when watched, swapping places | Medium–Hard |
| 4 | Entity 404 | Not Found | Possessing mobs and players, commanding them from inside | Hard |
| 5 | Entity 422 | The version that came alive | Sandevistan slow time with afterimage trail | Hard |
| 6 | Lick | The thing at the back of the cave | Stare, then rush; stronger in the dark | Easy–Medium |
| 7 | Dreadlord | The necromancer | Soul anchor in a monster (respawn inside it), undead army | Medium |
| 8 | Angel of Death | Keeper of the Soul Well | Flight, twin swords, souls from kills | Medium |

---

## 1. Herobrine: "The Removed One"

**Look:** the shared humanoid base with glowing white eyes, a diamond pickaxe in hand and fog drifting around its feet.
Skin ideas: *Classic*, *Alpha* (2010 Steve colors), *Removed* (half see-through and glitching).

**Passive: Watcher in the Fog.** Anyone who looks straight at Herobrine gets Darkness for 2 s. You have Night Vision while he's out.

| Slot | Move | What it does |
|---|---|---|
| Light | **Pickaxe Strike** (your idea) | Quick diamond-pickaxe swing. A block it hits is mined instantly, and you keep the drop. |
| Heavy | **Strip Mine** | A pickaxe charge that bores a 2×2 tunnel 8 blocks forward through anything but bedrock, dragging the target along. |
| ↳ crouch | **Shaft** | Digs a 2×2 shaft 10 blocks deep under the target, and they fall in. |
| ↳ in air | **Meteor Pick** | Plunge down pickaxe-first: small crater and shockwave. |
| Barrage | **Pickaxe Flurry** | Rapid pickaxe hits that also mine the blocks in front. |
| Special 1 | **Lightning Call** (your idea) | A lightning bolt strikes wherever you look, up to 64 blocks away. |
| ↳ crouch | **Thunder Ring** | 8 bolts strike in a ring around you. |
| Special 2 | **Fog Step** | Vanish into fog and reappear behind the target you're looking at. |
| Special 3 | **Sand Pyramid** | A sand pyramid rises around the target and traps it inside. |
| ↳ crouch | **Leafless** | Rips the leaves off every tree within 16 blocks and whips them into a cutting storm (damage + Blindness). |
| Ultimate | **Game Paused** (your idea: time stop) | Time stops for 8 s. Every lightning bolt you call during the stop hangs in the air, then they all strike at once when time resumes. The screen goes gray and "Game Paused" flashes. |
| Utility | **Removed** | Herobrine "patches himself out". You vanish for 6 s (invisible, no name tag, gone from the player list), and chat shows a fake patch note: *Removed Herobrine*. |
| Throw | **Pickaxe Boomerang** | Throw the pickaxe: it spins out, mines along its path and comes back. |

**How to build it:**
- The time stop is JCraft's own `TimeStopMove`, with its gray screen effect included, so it costs almost nothing.
- Lightning uses vanilla lightning bolts. During the stop, keep the bolts in a list and release them when time resumes.
- Mining uses JCraft's block breaker. The pyramid uses the temporary-block system (see "Shared systems").

---

## 2. Null: "The Missing Reference"

**Look:** the shared humanoid base, pitch black with no shading and two small white eyes. Its outline flickers with black pixels.
Skin ideas: *null* (black), *MobIsMissingID* (magenta-and-black missing texture), *Mirror* (your own skin, darkened).

**Passive: Null Mark.** Every hit leaves a small floating "null" mark on the target for 10 s. Null's teleports can reach marked enemies from any distance.

| Slot | Move | What it does |
|---|---|---|
| Light | **Void Jab** | Fast strike that applies a Null Mark. |
| Heavy | **Null Pointer** | Heavy hit that wipes the target's potion effects and shuts off their Stand for 5 s. |
| Barrage | **Missing Texture** | Barrage. The target flickers magenta and black, then is blinded when it ends. |
| Special 1 | **Blink** (your idea: teleport) | Teleport up to 24 blocks wherever you look. |
| ↳ crouch | **Find Reference** | Teleport behind the nearest marked enemy, at any distance. |
| ↳ in air | **Drop** | Teleport straight down to the ground. |
| Special 2 | **Swap** | Swap places with the entity you look at (up to 64 blocks). |
| ↳ crouch | **Borrowed Skin** | Copy the skin and name of the player you look at for 30 s. Everyone sees you as them. |
| Special 3 | **Erase** | A 5-block sphere of terrain where you look disappears and comes back after 15 s. |
| Ultimate | **Null Space** | For 10 s, everyone within 20 blocks sees pitch black except Null's white eyes. Null teleports freely, and every hit throws the victim to a random spot nearby. |
| Utility | **Crash** | The target's screen shows a fake "The game crashed: null" report for 3 s, and their character is frozen meanwhile. Only a screen overlay: nothing really crashes. |
| Throw | **Null Orb** | Throw a black orb. Whatever it hits is teleported 30 blocks straight up. |

**How to build it:**
- Teleports and marks are simple.
- Turning off the enemy's Stand uses JCraft's **Standless** effect.
- The fake crash and Null Space are client screen overlays plus effects.
- Borrowed Skin is the trickiest part: we send the other player's skin to every client and render it on Null's user.

---

## 3. Entity 303: "The Fired Developer"

**Look:** the shared humanoid base with a white hood, glowing red eyes and red code particles.
Skin ideas: *Classic* (white hood), *Ex-Employee* (jacket and a Mojang-style lanyard), *Redline* (corrupted red).

**Passive: Admin View.** You see every player within 64 blocks through walls (a red outline on your screen only), with their health.

**Signature: Clones (your idea).**
- Up to 5 clones of 303 that **never move**.
- If anything attacks a clone, or another player looks straight at one, it **vanishes and reappears** somewhere within 16 blocks.
- You can **switch places** with any clone at any distance.
- The vanishing never triggers when *you* look at your own clones.

| Slot | Move | What it does |
|---|---|---|
| Light | **Code Strike** | Quick punch with a red glitch flash. |
| Heavy | **Redirect** | Heavy palm strike that teleports the target next to one of your clones, straight into your trap. |
| Barrage | **Packet Flood** | Barrage. The target's chat fills with junk and *hjälp* messages. |
| Special 1 | **Clone** (your idea) | Place a clone where you look (up to 5; the oldest disappears). |
| ↳ crouch | **Decoy** | Leave a clone where you stand and turn invisible for 3 s. |
| Special 2 | **Swap** (your idea) | Switch places with the clone you're looking at. |
| ↳ crouch | **Random Swap** | Switch with a random clone, so nobody can predict where you'll be. |
| Special 3 | **Virus** | The hit target's Stand and items stop working for 6 s. It spreads to anyone they touch while infected. |
| ↳ crouch | **Firewall** | A wall of red fire-code that blocks projectiles and burns anyone walking through. |
| Ultimate | **Botnet** | For 12 s every clone comes alive and hunts your enemies. They explode in red code when hit or when time runs out. |
| Utility | **Lag Switch** | First press saves your position and health. Press again within 6 s to snap back to them. |
| Throw | **Packet Cube** | Throw a red cube, and a clone appears where it lands. |

**How to build it:**
- The clone is a new entity that reuses 303's model.
- Every tick the server checks each nearby player's view direction against the clones: watched clones jump away.
- Virus uses JCraft's **Standless** effect.
- For Botnet, the clones get attack AI for the duration.

---

## 4. Entity 404: "Not Found"

**Look:** the shared humanoid base in a black hoodie, with a flat black screen for a face showing "404" in white pixels.
Skin ideas: *Not Found*, *Masked* (the creepypasta version with a mask and jacket), *Blank* (gray, no face).

**Passive: Not Found.** While you're inside a host, your body doesn't exist in the world: nothing can hit or target you. If the host dies, you're thrown out and stunned for 2 s.

**Signature: Possession (your idea).**
- **Special 1** on a mob or player within 32 blocks: you vanish into it, and your camera becomes its eyes.
- **Right-click any block** (no reach limit): the host walks there.
- **Left-click any entity** (no reach limit): the host attacks it if it can (zombies, skeletons, golems, wolves, endermen and so on). Cows, pigs and other passive mobs just walk up to it.
- **Players: full takeover for 15 s.** Your movement and mouse drive their body. Their screen shows a "404: Player Not Found" page and they can't do anything.
- **Sneak** to leave the host.

| Slot | Move | What it does |
|---|---|---|
| Light | **Static Jab** | Fast hit; the target's screen flashes static. |
| Heavy | **Lost & Found** | Heavy hit that "loses" the item in the target's hand for 10 s, then gives it back. |
| Barrage | **Corrupted Packets** | Barrage. Each hit may scramble the target's selected hotbar slot. |
| Special 1 | **Possess** (your idea) | Hide inside the entity you look at (see above). |
| ↳ while inside | **Hop** | Jump straight from your host into whatever it's looking at. |
| Special 2 | **Not Found** | Fully untargetable for 6 s: invisible (armor too), mobs forget you, projectiles pass through you. |
| ↳ crouch | **Missing Block** | The block you look at disappears for 10 s, so you can walk through walls and doors. |
| Special 3 | **Broadcast** | Every mob within 16 blocks that can fight attacks the entity you're looking at. |
| Ultimate | **Total Control** | For 30 s you control every mob within 24 blocks. Your camera rises above the battlefield like a strategy game: right-click a block to move them all, left-click a target to send them all at it. |
| Utility | **Remote View** | Look through the eyes of any mob you possessed before (cycle through them) without leaving your body. |
| Throw | **Error Packet** | Throw a glitch cube. The first entity it hits becomes your host at once, at any distance. |

**How to build it:** the hardest Stand.
- Hiding the user: invisible, no collision, carried along with the host. JCraft's **Out of Body** status may help here.
- Camera: the client switches its camera to the host.
- Commands: a long-range aim check on the client, then a packet to the server, which gives the host temporary "walk to" or "attack" AI.
- Players: the server moves the victim from your input, and the victim's client gets an input lock plus the 404 overlay.
- Edge cases to handle: the host dies, changes dimension or disconnects.
- JCraft's pilot mode (used by Hierophant Green and Whitesnake) is the closest existing example of steering something remotely.

---

## 5. Entity 422: "Unprocessable"

**Look:** the shared humanoid base, corrupted: shifted pixel bands, red-purple color fringing, and body parts that jitter by a pixel now and then.
Skin ideas: *ERR422* (red-purple), *Remastered* (purple and dark blue, like the 2022 remaster's icon), *Edgerunner* (green-gold).

**Passive: Unprocessable Entity.** The game can't process effects on you: you're immune to negative potion effects and knockback.

**Signature: Sandevistan (your idea), the Ultimate.**
- For 10 s, everything within 48 blocks runs at one fifth of normal speed: mobs, other players, arrows and other projectiles, falling blocks, particles.
- You move at full speed (plus a speed boost). Every movement leaves a trail of colored afterimages that fade over 2 s.
- Everyone else's screen gets a color tint, and sounds play pitched down.
- Press again to end it early.

| Slot | Move | What it does |
|---|---|---|
| Light | **Glitch Strike** | Fast strike that leaves pixel debris. |
| Heavy | **Input Lock** | Heavy hit. The target's movement and camera freeze for 2 s. |
| Barrage | **Frame Skip** | The Stand teleports between frames while punching, so the hits come from every side. |
| Special 1 | **Corrupt Chunk** | Blocks in a 7×7 area around the target turn into random ones (lava, ice, slime, TNT) for 15 s. |
| ↳ crouch | **Water to Lava** | All water within 10 blocks becomes lava for 10 s. |
| Special 2 | **Glitch Dash** | 3 quick dash charges, each leaving afterimages (a mini Sandevistan). |
| ↳ in air | **Air Glitch** | The same dash in mid-air. |
| Special 3 | **Bed Bomb** | A bed appears on the target and explodes like a bed in the Nether. |
| Ultimate | **Sandevistan** (your idea) | See above. |
| Utility | **Chat Flood** | The target's screen fills with glitched chat for 5 s, plus Nausea. |
| Throw | **Missing Chunk** | Throw a glitch cube. A 3×3×3 hole appears where it lands and closes after 15 s. |

**How to build it:**
- **Slow time** is a new system. Entities inside the field only update every 5th tick, smoothed out on screen. It works like JCraft's time stop, which skips frozen entities' updates through the same game hook, just partial instead of total.
- **The trail:** record your model's pose every tick and draw fading, see-through copies of it.
  - *Create: Cybernetics* by Perigrine33 (MIT license, NeoForge 1.21.1) has exactly this renderer (`SandevistanMirageTrail`), and it keeps the trail for 4 s.
  - We can port it to Forge 1.20.1 and credit them.
  - Its Sandevistan only speeds the user up (speed, jump and step boosts); the world doesn't slow. The slow-down is the part we add ourselves.

---

## 6. Lick: "The Thing at the Back of the Cave"

**Look:** the shared humanoid base in torn dark clothes, with a smooth pale mask with two narrow eye holes and a diamond sword.
Skin ideas: *Lick*, *Bedrock* (closer to the add-on's version), *Red Torch* (mask lit red).

**Passive: Back of the Cave.** In darkness (light level 7 or less) you get Speed II, Strength II and Night Vision, and your footsteps make no sound.

**Signature: Stare & Rush.**
- Hold Heavy to stare at a target (up to 3 s), then release to rush in a straight line with a sword lunge.
- Damage and distance grow with the stare.
- If the target was looking back at you while you stared, they freeze in fear for 2 s when you hit (Slowness IV).

| Slot | Move | What it does |
|---|---|---|
| Light | **Sword Slash** | Diamond sword slash. |
| Heavy | **Stare & Rush** | See above. |
| Barrage | **Frenzy** | A flurry of slashes. |
| Special 1 | **Cross** | Digs a cross-shaped trench under the target. They drop in and are slowed. |
| ↳ crouch | **Square Pit** | Opens a 3×3 pit 6 blocks deep under the target. |
| Special 2 | **Red Torch** | Place a red torch (up to 3). |
| ↳ crouch | **Out of the Dark** | Teleport to one of your red torches (press again to cycle). |
| Special 3 | **Motionless** | While you stand still you're invisible. Your first hit after moving always crits and blinds. |
| Ultimate | **Lights Out** | Every light within 24 blocks goes out for 20 s and everyone else gets Darkness. Only your mask stays visible, floating. You get 3 instant rushes, no stare needed. |
| Utility | **Crawl** | Climb walls and cling to ceilings for 15 s. |
| Throw | **Sword Throw** | Throw your diamond sword, then press Throw again to teleport to it. |

**How to build it:**
- Charge-and-release builds on JCraft's charge and holdable move base classes.
- Trenches, pits and Lights Out use the temporary-block system.
- Torches are saved per player.
- Wall climbing works like spider movement.

---

## 7. Dreadlord: "The Necromancer"

**Look:** its own model: a tall skeleton mage in dark armor and a tattered cape, with glowing blue eyes and a diamond sword. Black and blue wither skulls orbit him.

**Passive: Undead Empire.** Undead mobs never attack you, and they attack whatever you attack.

**Signature: Phylactery (your idea).**
- You hide your soul in a monster.
- When you would die, you burst out of that monster instead. The monster dies, and you keep all your items at full health.
- One anchor at a time. It glows faint blue (only you see it).
- If the anchor dies first, the bond breaks.

| Slot | Move | What it does |
|---|---|---|
| Light | **Sword Slash** | Diamond sword slash. |
| Heavy | **Executioner** | Heavy overhead strike. Mobs it kills rise as your skeleton minions. |
| Barrage | **Skull Storm** | A stream of black wither skulls. |
| Special 1 | **Shadow Burst** | 3 wither skulls (one forward, two diagonal) that explode on impact. The classic Mega Walls skill. |
| ↳ crouch | **Blue Skull** | One huge charged blue skull with a big explosion that breaks blocks. |
| Special 2 | **Raise the Dead** | Summon 4 skeletons and 2 wither skeletons that fight for you for 30 s. |
| ↳ crouch | **Reanimate** | The last mob that died near you rises as your minion. |
| Special 3 | **Phylactery** (your idea) | Mark the monster you look at as your soul anchor. |
| ↳ crouch | **Soul Swap** | Switch places with your anchor. |
| Ultimate | **Eternal Empire** | For 20 s, everything that dies within 32 blocks rises as your undead minion and stays until you dismiss it. The sky darkens, and you get Strength III and Wither immunity. |
| Utility | **Command** | All your minions attack the target you look at. |
| ↳ crouch | **Bone Wall** | A wall of bone blocks rises in front of you. |
| Throw | **Skull Grenade** | Lob a wither skull that leaves a lingering wither cloud. |

**How to build it:**
- The skulls are vanilla wither skulls (the blue one is the vanilla "dangerous" variant).
- Minions are vanilla mobs that remember their owner, with AI that follows your target.
- Phylactery: when you would die, cancel the death, move you to the anchor, kill the anchor and heal you. Since you never actually die, you keep everything.

---

## 8. Angel of Death: "Keeper of the Soul Well"

**Look:** its own model: a tall robed figure with large dark wings, a hooded skull-like face and two dark iron swords, with faint souls circling it.

**Passive: Soul Harvest.**
- Every kill gives Souls (mobs 1, players 10, bosses 50), up to 100, and they're saved.
- A counter on your screen shows them, and some moves spend them.

| Slot | Move | What it does |
|---|---|---|
| Light | **Twin Slash** | Alternating slashes with both swords. |
| Heavy | **Cross Cut** | X-shaped slash that launches the target into the air. |
| ↳ in air | **Downward Cross** | Spikes an airborne target into the ground. |
| Barrage | **Blade Storm** | A spinning whirlwind of both swords that hits everyone around. |
| Special 1 | **Wing Gust** | A wing beat blows everything in front away and bounces projectiles back. |
| ↳ crouch | **Feather Volley** | 8 razor feathers fired like arrows. |
| Special 2 | **Death's Mark** | Marks the target. If they drop below 25% health while marked, your next hit kills them outright. |
| Special 3 | **Soul Feast** | Spend 10 Souls: full heal plus 4 absorption hearts. |
| ↳ crouch | **Soul Volley** | Spend 5 Souls: 5 homing soul projectiles. |
| Ultimate | **Angel's Descent** | Soar 40 blocks up, then dive at the spot you look at: a huge crater, and everyone nearby gets launched. Spends all your Souls. At 100 Souls, the dive kills everything it hits. |
| Utility | **Wings** | Toggle full flight while the Angel is summoned. |
| Throw | **Twin Boomerang** | Throw both swords in crossing arcs; they fly back to you. |

**How to build it:**
- Flight works like creative flight, switched on only while the Angel is summoned.
- Souls are saved per player, plus a counter on the screen.
- The mark and the instant kill hook into damage.
- The dive is scripted movement.
- The winged model needs extra animations: idle, flap, glide and dive.

---

## Shared systems (build once, use everywhere)

1. **Humanoid base rig** for Stands 1–6: one Blockbench model plus a shared set of animations, with per-Stand attachments (pickaxe, hood, mask, 404 face screen, glitch shards).
2. **Long-range aim:** finding the block or entity you're looking at up to 64–128 blocks away. Used by Lightning Call, Blink and Swap, clone placement, 404's commands and Lick's torches.
3. **Temporary blocks:** terrain changes that undo themselves (Null's Erase, 422's corruption, Lick's pits, the Sand Pyramid, Bone Wall). Include a server option for server owners to turn terrain-changing moves off or keep them permanent.
4. **Time control:** JCraft's time stop for Herobrine, plus the new slow-time field for Entity 422.
5. **Afterimage renderer:** 422's trail, also usable for Null's blinks and the Angel's dive.
6. **Owned entities:** 303's clones and Dreadlord's minions (owner, follow-the-owner's-target AI, cleanup when the owner logs off).
7. **Screen overlays:** Null's fake crash, 404's "Not Found" page, 303's chat spam, 422's chat flood. These are visuals only and never really crash anything or touch files.
8. **Saved per-player data:** Angel Souls, Dreadlord's anchor, Lick's torches, 404's host.

## Suggested build order

1. **Herobrine** first: it proves the whole pipeline (base model, renderer, data generation), and its Ultimate is JCraft's ready-made time stop.
2. **Null** and **Lick**: teleports, temporary blocks, charge moves.
3. **Entity 303** (clone entity), then **Dreadlord** (first custom model, minions, phylactery).
4. **Angel of Death** (winged model, flight, souls).
5. **Entity 422** (slow-time field and trail), then **Entity 404** (possession), the two biggest systems.

## Bonus ideas

- **Eye of the Past:** an item that matches the mod's name. A cracked, glitching Eye of Ender that grants one of these eight legends, separate from JCraft's Stand Arrow (or as well as it).
- **Herobrine's Army:** in *Animation Life*, Herobrine leads Null, Entity 303, Dreadlord and the Angel of Death. Teammates using those Stands next to a Herobrine user could get a small buff.
- **Fun interactions:** 404 can possess 303's clones and Dreadlord's minions. Lick's Lights Out plus Null Space makes a pitch-black arena. The Angel gets double Souls from killing Herobrine users.
