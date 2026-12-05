package com.sheriffzon.areaminer;

import java.util.Set;

/** Namespace-qualified block-id filtering, independent of client UI. */
public record BlockFilter(Mode mode, Set<String> blockIds) {
    public enum Mode { ALL, ALLOWLIST, DENYLIST }

    public BlockFilter {
        if (mode == null || blockIds == null) throw new IllegalArgumentException("Filter mode and IDs are required");
        blockIds = Set.copyOf(blockIds);
        for (String id : blockIds) {
            if (id == null || !id.matches("[a-z0-9_.-]+:[a-z0-9_./-]+")) {
                throw new IllegalArgumentException("Invalid namespaced block id: " + id);
            }
        }
    }

    public boolean allows(String blockId) {
        return switch (mode) {
            case ALL -> true;
            case ALLOWLIST -> blockIds.contains(blockId);
            case DENYLIST -> !blockIds.contains(blockId);
        };
    }
}
