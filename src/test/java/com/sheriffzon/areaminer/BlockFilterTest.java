package com.sheriffzon.areaminer;

import java.util.Set;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BlockFilterTest {
    @Test void supportsAllThreeModes() {
        assertTrue(new BlockFilter(BlockFilter.Mode.ALL, Set.of()).allows("minecraft:stone"));
        assertTrue(new BlockFilter(BlockFilter.Mode.ALLOWLIST, Set.of("minecraft:stone")).allows("minecraft:stone"));
        assertFalse(new BlockFilter(BlockFilter.Mode.ALLOWLIST, Set.of("minecraft:stone")).allows("minecraft:dirt"));
        assertFalse(new BlockFilter(BlockFilter.Mode.DENYLIST, Set.of("minecraft:stone")).allows("minecraft:stone"));
        assertTrue(new BlockFilter(BlockFilter.Mode.DENYLIST, Set.of("minecraft:stone")).allows("minecraft:dirt"));
    }
}
