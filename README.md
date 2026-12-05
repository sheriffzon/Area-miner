# Area Miner

A configurable area-mining mod for Minecraft Java 26.2 (Fabric).

> **Status:** Core selection and mining-planning logic is implemented. The Minecraft item, client renderer, screen, networking and world-mutation adapters are still in development; this branch is not yet a playable release.

## Implemented core

- Inclusive 3D cuboid selection geometry and per-player selection state.
- First and second corner handling, vertical extension, and whole-selection movement.
- Configurable maximum selection volume and per-tick processing limit model.
- All, allowlist and denylist block filters.
- Mining preview that skips air and, by default, blocks with block entities.
- Per-operation Collect/Discard mode.
- Deterministic durability resource calculation: remaining durability × (Unbreaking level + 1) × (1 + 0.10 × Mending level). Efficiency is ignored.
- Bounded batch cursor for safe server-tick processing.
- Paginated virtual-storage data model.
- JUnit tests for selection, filtering, durability, planning and batching.

The core planner is deliberately independent of Minecraft world classes. The eventual Fabric adapter must revalidate loaded chunks, permissions, block state and protection immediately before each world mutation.

## Planned Minecraft integration

### Area Selector

3×3 crafting recipe:
- Top-centre: Iron Block
- Centre: Stick
- All seven remaining slots: Chest

Controls:
- Right-click first block: set corner 1.
- Right-click second block: set corner 2.
- Up Arrow: extend upper boundary.
- Down Arrow: extend lower boundary.
- Ctrl + Up Arrow: move the entire selection upward.
- Ctrl + Down Arrow: move the entire selection downward.

Height and movement controls should only activate while holding the Area Selector. Controls must be configurable in Minecraft's Controls menu, with a visible 3D selection outline.

### Mining screen and operation

The planned screen includes:
- Scrollable virtual storage and block summary.
- Eligible-block preview and durability requirement.
- Pickaxe insertion and durability contribution display.
- A per-operation Collect or Discard choice.
- A confirmation action that spends the supplied durability and starts bounded server-side processing.

The Minecraft integration must ensure that displayed durability and committed durability use exactly the same calculation. The deterministic Unbreaking multiplier is a mod-defined resource rule, not vanilla's random durability-loss simulation.

## Development

- Minecraft Java 26.2
- Fabric
- Java 25

## Licence

All rights reserved. No open-source licence is granted.
