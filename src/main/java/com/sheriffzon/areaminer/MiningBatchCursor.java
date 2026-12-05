package com.sheriffzon.areaminer;

import java.util.List;
import java.util.Objects;

/**
 * Bounded cursor for server-tick processing. The Minecraft adapter must re-check
 * permissions, loaded chunks, block state and protection immediately before each
 * mutation; this class never loads chunks or changes the world itself.
 */
public final class MiningBatchCursor {
    private final List<BlockPosition> positions;
    private int cursor;

    public MiningBatchCursor(MiningPlan plan) {
        this.positions = List.copyOf(Objects.requireNonNull(plan).targets());
    }

    public boolean isComplete() { return cursor >= positions.size(); }
    public int remaining() { return positions.size() - cursor; }

    public List<BlockPosition> nextBatch(int maxBlocks) {
        if (maxBlocks < 1) throw new IllegalArgumentException("maxBlocks must be positive");
        int end = Math.min(positions.size(), cursor + maxBlocks);
        List<BlockPosition> batch = positions.subList(cursor, end);
        cursor = end;
        return batch;
    }
}
