package com.sheriffzon.areaminer;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Immutable preview produced before the player confirms a mining operation. */
public record MiningPlan(AreaSelection selection, MiningOperation operation,
                         List<BlockPosition> targets) {
    public MiningPlan {
        Objects.requireNonNull(selection);
        Objects.requireNonNull(operation);
        targets = List.copyOf(targets);
        if (targets.size() != operation.eligibleBlockCount()) {
            throw new IllegalArgumentException("Target list and operation count differ");
        }
    }

    public static MiningPlan preview(AreaSelection selection, AreaMinerConfig config,
                                     BlockFilter filter, BlockLookup world,
                                     MiningOperation.DropMode dropMode) {
        Objects.requireNonNull(world);
        config.validate(selection);
        List<BlockPosition> targets = new ArrayList<>();
        for (int y = selection.minY(); y <= selection.maxY(); y++) {
            for (int x = selection.minX(); x <= selection.maxX(); x++) {
                for (int z = selection.minZ(); z <= selection.maxZ(); z++) {
                    BlockPosition pos = new BlockPosition(x, y, z);
                    BlockData data = world.get(pos);
                    if (data == null || data.isAir()) continue;
                    if (config.protectBlockEntities() && data.hasBlockEntity()) continue;
                    if (filter.allows(data.namespacedId())) targets.add(pos);
                }
            }
        }
        return new MiningPlan(selection, MiningOperation.create(dropMode, targets.size()), targets);
    }

    @FunctionalInterface
    public interface BlockLookup { BlockData get(BlockPosition position); }

    public record BlockData(String namespacedId, boolean isAir, boolean hasBlockEntity) {
        public BlockData {
            Objects.requireNonNull(namespacedId);
        }
    }
}
