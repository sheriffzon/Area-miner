package com.sheriffzon.areaminer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AreaSelectionTest {
    @Test void computesInclusiveCuboidVolume() {
        var selection = new AreaSelection(new BlockPosition(1, 4, 2), new BlockPosition(3, 8, 5), 4, 8);
        assertEquals(60, selection.volume());
    }

    @Test void extendsAndMovesWithoutChangingFootprint() {
        var selection = new AreaSelection(new BlockPosition(0, 2, 0), new BlockPosition(2, 2, 2), 2, 4);
        var extended = selection.extendTop(3).extendBottom(1);
        assertEquals(1, extended.minY());
        assertEquals(7, extended.maxY());
        var moved = extended.moveVertically(5);
        assertEquals(6, moved.minY());
        assertEquals(12, moved.maxY());
        assertEquals(extended.volume(), moved.volume());
    }

    @Test void rejectsOversizedSelection() {
        var config = AreaMinerConfig.DEFAULT;
        var selection = new AreaSelection(new BlockPosition(0, 0, 0), new BlockPosition(100, 0, 100), 0, 100);
        assertThrows(IllegalArgumentException.class, () -> config.validate(selection));
    }
}
