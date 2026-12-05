package com.sheriffzon.areaminer;

import java.util.Optional;

/** Per-player selector state. Intended to be owned by the server-side player session. */
public final class AreaSelectorState {
    private BlockPosition first;
    private BlockPosition second;
    private int minY;
    private int maxY;

    public void setFirst(BlockPosition pos) {
        first = pos;
        second = null;
        minY = pos.y();
        maxY = pos.y();
    }

    public boolean setSecond(BlockPosition pos) {
        if (first == null) return false;
        second = pos;
        minY = Math.min(first.y(), pos.y());
        maxY = Math.max(first.y(), pos.y());
        return true;
    }

    public boolean hasFirstCorner() { return first != null; }

    public Optional<AreaSelection> selection() {
        if (first == null || second == null) return Optional.empty();
        return Optional.of(new AreaSelection(first, second, minY, maxY));
    }

    public boolean extendTop(int amount) {
        if (second == null) return false;
        maxY = Math.addExact(maxY, amount);
        return true;
    }

    public boolean extendBottom(int amount) {
        if (second == null) return false;
        minY = Math.subtractExact(minY, amount);
        return true;
    }

    public boolean move(int amount) {
        if (second == null) return false;
        first = new BlockPosition(first.x(), Math.addExact(first.y(), amount), first.z());
        second = new BlockPosition(second.x(), Math.addExact(second.y(), amount), second.z());
        minY = Math.addExact(minY, amount);
        maxY = Math.addExact(maxY, amount);
        return true;
    }

    public void clear() {
        first = null;
        second = null;
    }
}
