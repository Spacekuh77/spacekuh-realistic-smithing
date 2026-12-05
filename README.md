# Spacekuh realistic Smithing

An unofficial NeoForge fork for Minecraft 1.21.1, focused on smelting metals and casting ingots before crafting familiar equipment. Development was assisted by AI (OpenAI Codex). The icon uses the existing gold Ingot Mold pixel texture, built at 64×64 and nearest-neighbor scaled to 512×512.

**Status:** early test build, version 0.1.5. It has not been released on Modrinth.

## Requirements

- Minecraft 1.21.1 and NeoForge 21.1.x
- Hilt 1.13 or newer (required)
- JEI is optional

## Gameplay

- Melt ores and metal items in the melter or foundry. Direct vanilla furnace and blast-furnace recipes that produce castable ingots or nuggets are removed.
- Cast ingots with the sand Ingot Mold or reusable metal casts, then use classic crafting recipes for equipment.
- Vanilla diamond mining still requires an iron-tier pickaxe.
- Heat sources have separate levels: ordinary fire 650°C, campfire and solid fuels 800°C, lava 1,200°C, soul fire 1,400°C, soul campfire 1,500°C, and blazing blood 1,800°C. Copper, gold, iron, and tungsten recipes use approximate melting points.

## Scope

This fork keeps the Tinkers' metallurgy machinery: the melter, smeltery, foundry, alloyer, casting blocks, molten fluids, fuels, and fluid transfer. The alloyer and foundry are optional branches; neither is required for the basic ore-to-ingot route.

The casting path is limited to metal outputs, ingot casts, machine containers, and structural smeltery/foundry parts. Food, potion, slime, bone, tool-part casts, and general decoration recipes are excluded. Tool, weapon, armor, modifier, gadget, and Tinker world-generation gameplay is not registered, though some inactive source classes and book assets remain in the source snapshot.

The official Tinkers' Construct documentation describes the 1.20.1 version. This 1.21.1 NeoForge fork is unofficial and based on a separate port snapshot, so details may differ.

## Credits and licensing

- Tinkers' Construct was originally created by [mDiyo](https://github.com/SlimeKnights/TinkersConstruct) and is continued by [SlimeKnights and contributors](https://github.com/SlimeKnights/TinkersConstruct).
- The Minecraft 1.21.1 NeoForge port is by [kipawepro](https://github.com/kipawepro/TinkersConstruct-port-1.21.1).
- The port also incorporates work from [Modern Foundry by MajorBonghits](https://www.curseforge.com/minecraft/mc-mods/modern-foundry).
- Development was assisted by AI (OpenAI Codex); the icon is a nearest-neighbor upscale of the existing gold Ingot Mold pixel texture.

The upstream MIT license is retained in [LICENSE](LICENSE). This project is an unofficial derivative and is not affiliated with or endorsed by the credited authors or port maintainer.
