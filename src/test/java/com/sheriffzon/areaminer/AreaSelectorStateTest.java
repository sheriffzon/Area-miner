package com.sheriffzon.areaminer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AreaSelectorStateTest {
    @Test void setsCornersAndAdjustsVerticalBounds() {
        var state = new AreaSelectorState();
        state.setFirst(new BlockPosition(1, 4, 2));
        assertFalse(state.selection().isPresent());
        assertTrue(state.setSecond(new BlockPosition(5, 40, 8)));
        assertEquals(4, state.selection().orElseThrow().minY());
        assertEquals(4, state.selection().orElseThrow().maxY());
        assertTrue(state.extendTop(3));
        assertTrue(state.extendBottom(2));
        var selection = state.selection().orElseThrow();
        assertEquals(2, selection.minY());
        assertEquals(7, selection.maxY());
        assertTrue(state.move(4));
        assertEquals(6, state.selection().orElseThrow().minY());
    }

    @Test void appliesArrowActionsAndControlMovement() {
        var state = new AreaSelectorState();
        state.setFirst(new BlockPosition(1, 10, 2));
        state.setSecond(new BlockPosition(3, 10, 4));
        var config = new AreaMinerConfig(100, 16, true);

        assertTrue(state.applyAction(0, config));
        assertEquals(11, state.selection().orElseThrow().maxY());
        assertTrue(state.applyAction(1, config));
        assertEquals(9, state.selection().orElseThrow().minY());
        assertTrue(state.applyAction(2, config));
        assertEquals(10, state.selection().orElseThrow().minY());
        assertEquals(12, state.selection().orElseThrow().maxY());
        assertTrue(state.applyAction(3, config));
        assertEquals(9, state.selection().orElseThrow().minY());
    }

    @Test void rejectsActionsOutsideWorldBuildHeight() {
        var state = new AreaSelectorState();
        state.setFirst(new BlockPosition(0, 319, 0));
        state.setSecond(new BlockPosition(1, 319, 1));
        var before = state.selection().orElseThrow();
        var config = new AreaMinerConfig(100, 16, true);
        assertFalse(state.applyAction(0, config, -64, 320));
        assertEquals(before.maxY(), state.selection().orElseThrow().maxY());
        assertFalse(state.applyAction(2, config, -64, 320));
        assertEquals(before.minY(), state.selection().orElseThrow().minY());
    }

    @Test void rejectsInvalidOrOversizedActionWithoutChangingSelection() {
        var state = new AreaSelectorState();
        state.setFirst(new BlockPosition(0, 0, 0));
        state.setSecond(new BlockPosition(1, 0, 1));
        var before = state.selection().orElseThrow();
        assertFalse(state.applyAction(99, new AreaMinerConfig(100, 16, true)));
        assertFalse(state.applyAction(0, new AreaMinerConfig(4, 16, true)));
        assertEquals(before.minY(), state.selection().orElseThrow().minY());
        assertEquals(before.maxY(), state.selection().orElseThrow().maxY());
    }
}
