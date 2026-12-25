# TrimAbilities

**By Gibbs Jackson**

TrimAbilities gives Minecraft's **11 armor trim materials** functional passive abilities, making smithing templates useful for both style and survival. Includes a JSON config file, in-game management commands, and a startup title banner.

## Features

| Trim Material | Passive Ability |
| :--- | :--- |
| **Netherite** | Grants Strength I |
| **Redstone** | Grants Speed I |
| **Amethyst** | Grants Night Vision (no flickering) |
| **Iron** | Reduces knockback taken (`0.85x` default) |
| **Copper** | Protects against lightning damage |
| **Quartz** | Reduces fire damage (`0.85x` default) |
| **Resin** | Reduces fall damage (`0.75x` default) |
| **Lapis Lazuli** | Boosts XP gained (`1.15x` default) |
| **Gold** | Keeps Piglins neutral without needing full gold armor |
| **Diamond** | Chance to negate armor durability loss (`10%` default) |
| **Emerald** | Discounts Villager trades (`10%` default) |

## Commands

* `/trimabilities active` — Lists the armor trims you currently have equipped.
* `/trimabilities toggle <trim>` — Enables or disables a specific trim ability and saves the change to the config.
* `/trimabilities reload` — Reloads `config/trimabilities.json` without restarting the game.

## Configuration

Settings are automatically generated at `config/trimabilities.json` on first launch. You can toggle the startup title (`showStartupTitle`), enable/disable individual trims under `enabledTrims`, and adjust all numeric multipliers:

* `ironKnockbackMultiplier` (default: `0.85`)
* `quartzFireDamageMultiplier` (default: `0.85`)
* `resinFallDamageMultiplier` (default: `0.75`)
* `lapisXpMultiplier` (default: `1.15`)
* `diamondSaveChance` (default: `0.10`)
* `emeraldDiscountPercent` (default: `0.10`)

## Installation

1. Install **Fabric Loader** and **Fabric API** for Minecraft **26.3**.
2. Download the latest `TrimAbilities` `.jar` file from Releases, Modrinth, or CurseForge.
3. Place the `.jar` inside your `.minecraft/mods/` folder and launch the game.

## Building from Source

```bash
./gradlew build
