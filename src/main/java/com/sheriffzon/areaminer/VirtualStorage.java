package com.sheriffzon.areaminer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Paginated virtual item storage model; rendering and persistence belong to the GUI adapter. */
public final class VirtualStorage {
    public record Stack(String itemId, int count) {
        public Stack {
            Objects.requireNonNull(itemId);
            if (count < 1) throw new IllegalArgumentException("count must be positive");
        }
    }

    private final List<Stack> stacks = new ArrayList<>();

    public void add(String itemId, int count) {
        if (count < 1) return;
        for (int i = 0; i < stacks.size(); i++) {
            Stack existing = stacks.get(i);
            if (existing.itemId().equals(itemId)) {
                stacks.set(i, new Stack(itemId, Math.addExact(existing.count(), count)));
                return;
            }
        }
        stacks.add(new Stack(itemId, count));
    }

    public int size() { return stacks.size(); }
    public List<Stack> page(int page, int pageSize) {
        if (page < 0 || pageSize < 1) throw new IllegalArgumentException("Invalid page");
        int start = Math.min(stacks.size(), Math.multiplyExact(page, pageSize));
        return Collections.unmodifiableList(stacks.subList(start, Math.min(stacks.size(), start + pageSize)));
    }
}
