package com.sheriffzon.areaminer;

import java.util.Optional;

/** Per-player selector state. Owned by the logical server. */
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
        // The two clicks define the horizontal footprint; height starts as one layer.
        // Vertical bounds are changed only with the selector's arrow controls.
        minY = first.y();
        maxY = first.y();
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

    /** Apply one of the four selector actions atomically, enforcing the configured volume limit. */
    public boolean applyAction(int action, AreaMinerConfig config) {
        return applyAction(action, config, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /** Apply an action while enforcing the world's inclusive build-height range. */
    public boolean applyAction(int action, AreaMinerConfig config, int worldMinY, int worldMaxYExclusive) {
        Optional<AreaSelection> current = selection();
        if (current.isEmpty()) return false;
        AreaSelection old = current.get();
        AreaSelection next;
        try {
            next = switch (action) {
                case 0 -> old.extendTop(1);
                case 1 -> old.extendBottom(1);
                case 2 -> old.moveVertically(1);
                case 3 -> old.moveVertically(-1);
                default -> throw new IllegalArgumentException("Unknown selector action");
            };
            config.validate(next);
            if (worldMinY >= worldMaxYExclusive
                    || next.minY() < worldMinY
                    || next.maxY() >= worldMaxYExclusive) return false;
        } catch (ArithmeticException | IllegalArgumentException invalid) {
            return false;
        }
        first = next.first();
        second = next.second();
        minY = next.minY();
        maxY = next.maxY();
        return true;
    }

    public void clear() {
        first = null;
        second = null;
        minY = 0;
        maxY = 0;
    }
}
