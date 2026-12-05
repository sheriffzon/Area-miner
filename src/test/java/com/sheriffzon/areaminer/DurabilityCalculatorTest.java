package com.sheriffzon.areaminer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DurabilityCalculatorTest {
    @Test void appliesUnbreakingAndMendingBonuses() {
        assertEquals(440.0, DurabilityCalculator.effectiveDurability(100, 3, 1), 0.0001);
    }

    @Test void efficiencyDoesNotEnterTheResourceFormula() {
        assertEquals(100.0, DurabilityCalculator.effectiveDurability(100, 0, 0), 0.0001);
    }

    @Test void rejectsNegativeInputs() {
        assertThrows(IllegalArgumentException.class, () -> DurabilityCalculator.effectiveDurability(-1, 0, 0));
    }
}
