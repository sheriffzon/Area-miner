package com.sheriffzon.areaminer;

import java.util.Set;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MiningPlanTest {
    @Test void previewFiltersAirContainersAndDeniedBlocks() {
        var selection = new AreaSelection(new BlockPosition(0, 0, 0), new BlockPosition(2, 0, 0), 0, 0);
        var plan = MiningPlan.preview(selection, AreaMinerConfig.DEFAULT,
            new BlockFilter(BlockFilter.Mode.DENYLIST, Set.of("minecraft:dirt")),
            pos -> switch (pos.x()) {
                case 0 -> new MiningPlan.BlockData("minecraft:stone", false, false);
                case 1 -> new MiningPlan.BlockData("minecraft:chest", false, true);
                default -> new MiningPlan.BlockData("minecraft:dirt", false, false);
            }, MiningOperation.DropMode.COLLECT);
        assertEquals(1, plan.targets().size());
        assertEquals(1, plan.operation().requiredDurability());
    }

    @Test void batchCursorNeverExceedsRequestedBatchSize() {
        var selection = new AreaSelection(new BlockPosition(0, 0, 0), new BlockPosition(2, 0, 0), 0, 0);
        var plan = MiningPlan.preview(selection, AreaMinerConfig.DEFAULT,
            new BlockFilter(BlockFilter.Mode.ALL, Set.of()),
            pos -> new MiningPlan.BlockData("minecraft:stone", false, false),
            MiningOperation.DropMode.DISCARD);
        var cursor = new MiningBatchCursor(plan);
        assertEquals(2, cursor.nextBatch(2).size());
        assertEquals(1, cursor.remaining());
        assertEquals(1, cursor.nextBatch(2).size());
        assertTrue(cursor.isComplete());
    }
}
