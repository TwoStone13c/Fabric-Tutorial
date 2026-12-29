---
sessionId: session-261227-093811-cyu3
---

# Requirements

### Overview & Goals

Add an `Exp Duplicator` enchantment that multiplies XP from mob kills and XP-dropping block mining by `1,000,000` per
enchantment level when the player uses an enchanted weapon, bow, or tool.

### Functional Requirements

- Support enchantment levels I–CCLV (maximum level 255), with level N applying an `N × 1,000,000` XP multiplier.
- Support vanilla weapons, bows, and tools plus this mod’s corresponding items.
- Make it available from the enchanting table and as enchanted-book loot.
- Leave XP unchanged when the relevant weapon/bow/tool is not enchanted, the player is not the XP recipient, or the
  source awards no XP.
- When the enchantment applies, grant the multiplied XP directly to the player instead of spawning XP orbs; preserve
  vanilla orb behavior for all other XP awards.

### Scope

- Includes data-driven enchantment setup, item eligibility, mob and block XP award hooks, acquisition data, and the
  English display name.
- Excludes other XP mechanics and changes to vanilla XP amounts when the enchantment is not active.

# Technical Design

### Current Implementation

- The mod targets Minecraft/Fabric `26.4` (`gradle.properties`).
- Dynamic registry data follows `ModDamageTypes.bootstrap` and is connected through
  `TutorialModDataGenerator.buildRegistry`; `ModRegistryDataProvider.configure` writes registry data.
- `ModItemTagsProvider` already adds mod items to vanilla item tags. `TutorialMod.onInitialize` demonstrates Fabric
  gameplay callbacks, and `tutorialmod.mixins.json` registers mixins such as `StinkyAttributionMixin`.
- There is no existing enchantment registry, XP award hook, or chest-loot provider.

### Proposed Changes

Define the enchantment as dynamic registry data and use a shared runtime helper to check the killing player’s weapon or
mining player’s tool and apply a multiplier based on the enchantment level. Add narrowly scoped mixins at the mob and
block XP award points. For eligible enchanted awards, grant the multiplied amount directly to the responsible player and
cancel the corresponding XP-orb spawn; preserve the original orb award otherwise. Resolve the attacking player for mob
XP, including projectile ownership where applicable, and use the actual mining player/tool context for block XP.

### Architecture Diagram

```mermaid
graph LR
D[Enchantment data] --> C[Shared enchantment check]
K[Mob XP context] --> M[Mob XP hook]
B[Block XP context] --> N[Block XP hook]
M --> C
N --> C
C --> X[Level x 1,000,000 XP]
P[Player weapon, bow, or tool] --> C
```

### File Structure

- Add `src/main/java/net/twostone13c/tutorialmod/enchantment/ModEnchantments.java` for the enchantment key and bootstrap
  definition, following `datagen/ModDamageTypes.java`.
- Update `TutorialModDataGenerator.java` and `ModRegistryDataProvider.java` to build and emit `Registries.ENCHANTMENT`
  data.
- Update `ModItemTagsProvider.java` (and `ModTags.java` if a mod-specific tag is needed) to cover vanilla
  weapon/bow/tool categories and the mod’s corresponding items.
- Add a shared XP multiplier helper and separate mob/block XP mixins under `enchantment/` and `mixin/`; register the
  mixins in `tutorialmod.mixins.json`.
- Add enchanted-book loot data/provider for a suitable loot source and add the enchantment translation to
  `src/main/resources/assets/tutorialmod/lang/en_us.json`.

### Risks

The exact 26.4 XP award methods and their player/item context must be checked before choosing injection points. Keep the
hooks server-side and narrowly scoped so an XP award is modified only once and only when its matching player-held item
has the enchantment.

# Testing

### Validation Approach

- Run the project’s data-generation task and confirm it emits the level-255 enchantment registry data, supported-item
  data, and a loot table that randomly selects an enchanted book at level I, II, III, or IV.
- Compile the mod after adding the enchantment and both XP hooks.
- In a test world, compare baseline XP with XP from an enchanted weapon/bow kill and an enchanted-tool XP-dropping block
  break; each enchanted case should grant the configured amount directly without spawning XP orbs.

### Key Scenarios

- Confirm the enchantment is selectable at the enchanting table and appears through its configured loot source.
- Confirm non-enchanted weapons/tools and non-player XP sources retain vanilla XP behavior.
- Confirm vanilla and mod weapons, bows, and tools are accepted, eligible XP is granted once without orbs, and other XP
  awards retain vanilla orb behavior.

# Delivery Steps

### ✓ Step 1: Define the enchantment registry data and item eligibility

The level-I–CCLV `Exp Duplicator` exists as dynamic registry data and accepts the intended vanilla and mod weapons,
bows,
and tools.

- Add its resource key and bootstrap definition in `enchantment/ModEnchantments.java`, including level, weight, and
  enchanting costs.
- Register `Registries.ENCHANTMENT` in `TutorialModDataGenerator.buildRegistry` and include it in
  `ModRegistryDataProvider.configure`.
- Define supported/primary item tags for weapon and tool categories and ensure the mod’s matching items are included
  through `ModItemTagsProvider`.
- Run data generation and verify the emitted enchantment data references the correct item eligibility.

### ✓ Step 2: Multiply mob-kill XP through its award hook

Player-attributed mob XP is multiplied by `1,000,000` exactly once when the kill uses an enchanted weapon or bow.

- Inspect the mapped 26.4 mob XP award path and add a focused mixin that retains the XP amount and killing-player
  context.
- Add shared enchantment-check/multiplier logic, including projectile-owner resolution for weapon kills where the XP
  award context supports it.
- Register the mob XP mixin in `tutorialmod.mixins.json` and verify enchanted versus non-enchanted kills in a test
  world.

### ✓ Step 3: Multiply mining XP through its award hook

XP from eligible block-mining awards is multiplied by `1,000,000` exactly once when the mining tool has
`Exp Duplicator`.

- Inspect the mapped 26.4 block XP award path and add a focused mixin that obtains the mining player and tool context.
- Reuse the shared multiplier helper from the mob XP path; do not alter blocks or awards that produce no XP.
- Register the block XP mixin and verify enchanted-tool, non-enchanted-tool, and non-player mining cases.

### ✓ Step 4: Provide enchanting and loot access, then validate the full feature

Players can obtain the enchantment from the enchanting table and configured enchanted-book loot, with a translated name.

- Configure table eligibility and add the enchanted book to a suitable generated loot source using the project’s
  data-generation conventions.
- Add the `Exp Duplicator` display name in `assets/tutorialmod/lang/en_us.json`.
- Run data generation and `./gradlew build`; verify both XP sources apply the configured multiplier and that unenchanted
  items retain vanilla behavior.

### ✓ Step 5: Expand bow eligibility and set the requested XP multiplier

Level I applies a `1,000,000×` XP multiplier and the enchantment is eligible for vanilla and mod bows.

- Verify vanilla bow eligibility and add any mod bows to the enchantable item tag.
- Change the shared multiplier using overflow-safe arithmetic so positive XP awards saturate safely when they exceed the
  supported integer range.
- Run data generation and build to validate the updated enchantment data and runtime code.

### ✓ Step 6: Add four loot-book levels and support level 255

`Exp Duplicator` supports levels I–CCLV, while each generated enchanted-book loot roll randomly selects one book at
level I, II, III, or IV.

- Set the enchantment’s maximum level to 255 and keep the normal-level multiplier at `1,000,000×`.
- Generate four equally weighted enchanted-book options with levels 1, 2, 3, and 4.
- Run data generation and `./gradlew build`; inspect the generated maximum level and all four loot options.

### ✓ Step 7: Scale the XP multiplier with enchantment level

Each enchantment level multiplies XP by an additional `1,000,000×` (for example, level II applies `2,000,000×`).

- Update the shared XP multiplier calculation to use the enchantment level while preserving overflow-safe saturation.
- Confirm levels I, II, III, and IV map to multipliers `1,000,000`, `2,000,000`, `3,000,000`, and `4,000,000`.
- Run `./gradlew build` and inspect the resulting calculation.

### ✓ Step 8: Grant enchanted XP directly to the player

When an eligible player earns XP with `Exp Duplicator`, the level-scaled amount is immediately added to their XP total
without spawning an XP orb; other awards keep vanilla behavior.

- Replace the mob and block orb-amount modifiers with focused wrappers that directly grant XP for eligible enchanted
  awards and call the original orb award for ineligible or non-player cases.
- Ensure zero-XP sources remain untouched and that direct grants cannot be accompanied by duplicate XP orbs.
- Run `./gradlew build` and validate both award hooks, including unenchanted and non-player fallback paths.