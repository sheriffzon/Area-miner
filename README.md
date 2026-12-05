# Area Miner

A configurable area-mining mod for Minecraft Java 26.2 (Fabric).

> **Status:** Design and prototyping. Features described below are planned and are not implemented yet.

## Project direction

Area Miner lets a player select a 3D region, filter which blocks are eligible, prepare enough pickaxe durability, preview the results, and mine the eligible blocks instantly in one confirmed operation.

## Area Selector

The dedicated **Area Selector** is planned as a custom selection tool.

### Crafting recipe

A 3×3 crafting grid:

- Top-centre: Iron Block
- Centre: Stick
- All seven remaining slots: Chest

### Selection controls

- Right-click the first block to set corner 1.
- Right-click the second block to set corner 2, defining the horizontal footprint.
- Up Arrow: extend the selection's upper boundary upward.
- Down Arrow: extend the selection's lower boundary downward.
- Ctrl + Up Arrow: move the entire selection upward.
- Ctrl + Down Arrow: move the entire selection downward.
- Height and whole-region movement controls work only while the Area Selector is held.
- The selection is shown with a visible 3D outline.

Key mappings should be configurable through Minecraft's Controls menu. Exact default bindings and conflict handling will be finalised during implementation.

## Mining configuration

Planned selection filters:

1. Mine all eligible blocks.
2. Mine only blocks on an allowlist.
3. Mine everything except blocks on a denylist.

The player chooses the drop behaviour each time before starting:

- **Collect:** put generated drops into the virtual storage.
- **Discard:** remove blocks without generating/keeping drops.

A preview should show which blocks will be affected before confirmation.

## Virtual storage and durability

Interacting with a completed selection opens a custom GUI with scrollable virtual storage, a block summary, and a durability requirement display.

- Pickaxes inserted into the GUI are consumed as a durability resource.
- Unbreaking increases the effective durability contributed.
- Mending adds a custom fixed bonus of **10% per enchantment level**.
- Efficiency does not affect the calculation.
- Once enough durability is supplied, the player can confirm instant mining.
- Durability calculations must be documented and tested so the displayed requirement matches the actual operation.

## Safety and performance

The implementation should include a configurable maximum selection volume, server-side validation, protection for block entities/containers by default, and safeguards against lag or partial operations. Large operations should be processed safely rather than assuming that an unlimited region can be removed in one tick.

## Development targets

- Minecraft Java 26.2
- Fabric
- Java 25 (confirm against the chosen 26.2 Fabric toolchain before building)

## Licence

No open-source licence is granted at this stage. All rights reserved unless a separate written licence says otherwise.
