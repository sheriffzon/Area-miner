# Area Miner

A configurable area-mining mod for Minecraft Java 26.2 (Fabric).

> **Development status:** The selector item, recipe, server-side selection state, configurable arrow controls and tested core planning models are present. The in-game 3D preview, mining screen, pickaxe inventory, persistent virtual storage and world-mining adapter are not implemented yet. This branch is **not a playable mining release**.

## Implemented

- Dedicated Area Selector item and shaped crafting recipe.
- Right-click two blocks to define the horizontal rectangular footprint. The initial selection is one block layer high, based on the first click's Y coordinate.
- Configurable Up/Down key mappings. They activate while the Area Selector is held:
  - Up: extend the upper boundary by one block.
  - Down: extend the lower boundary by one block.
  - Ctrl + Up/Down: move the whole selection vertically.
- Selector adjustment requests are handled on the server, require the selector in either hand, and are rejected if the configured selection-volume limit would be exceeded.
- Selection state is cleared when the player disconnects.
- Inclusive cuboid geometry, max-volume validation, block filtering, mining preview model, per-operation Collect/Discard model, durability calculation, bounded batch cursor and paginated virtual-storage model.
- JUnit tests for the standalone selection and mining-planning logic.

## Selector recipe

The 3×3 recipe is:

- Top-centre: Iron Block
- Centre: Stick
- All seven remaining slots: Chest

## Planned mining workflow

The intended screen will show the block summary, eligible-block count, durability requirement, pickaxe durability contributions and virtual storage. Collect or Discard will be selected for each operation. Mining will require explicit confirmation and use bounded server-side batches.

Durability is calculated deterministically as:

`remaining durability × (Unbreaking level + 1) × (1 + 0.10 × Mending level)`

One eligible block costs one durability unit. Efficiency has no effect. This is a mod-defined resource rule, not vanilla's random Unbreaking damage simulation.

## Safety and correctness requirements

The Minecraft world adapter is not implemented. Before it is considered complete, it must revalidate loaded chunks, world height, block state, block entities, permissions and protection immediately before each mutation. It must never load chunks just to mine them, bypass container protection, or process an entire large selection in one tick. Collect and Discard must be applied only to the current confirmed operation.

## Development

- Minecraft Java 26.2
- Fabric Loader 0.20.1
- Fabric API 0.161.0+26.2
- Java 25

## Licence

All rights reserved. No open-source licence is granted.
