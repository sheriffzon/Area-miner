package com.sheriffzon.areaminer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AreaSelectorStateTest {
    @Test void setsCornersAndAdjustsVerticalBounds() {
        var state = new AreaSelectorState();
        state.setFirst(new BlockPosition(1, 4, 2));
        assertFalse(state.selection().isPresent());
        assertTrue(state.setSecond(new BlockPosition(5, 4, 8)));
        assertTrue(state.extendTop(3));
        assertTrue(state.extendBottom(2));
        var selection = state.selection().orElseThrow();
        assertEquals(2, selection.minY());
        assertEquals(7, selection.maxY());
        assertTrue(state.move(4));
        assertEquals(6, state.selection().orElseThrow().minY());
    }
}
