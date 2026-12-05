package com.sheriffzon.areaminer;

import java.util.Objects;

/** A cuboid selection defined by two horizontal corners and vertical bounds. */
public final class AreaSelection {
    private final BlockPosition first;
    private final BlockPosition second;
    private final int minY;
    private final int maxY;

    public AreaSelection(BlockPosition first, BlockPosition second, int minY, int maxY) {
        this.first = Objects.requireNonNull(first, "first");
        this.second = Objects.requireNonNull(second, "second");
        if (minY > maxY) throw new IllegalArgumentException("minY must be <= maxY");
        this.minY = minY;
        this.maxY = maxY;
    }

    public BlockPosition first() { return first; }
    public BlockPosition second() { return second; }
    public int minX() { return Math.min(first.x(), second.x()); }
    public int maxX() { return Math.max(first.x(), second.x()); }
    public int minZ() { return Math.min(first.z(), second.z()); }
    public int maxZ() { return Math.max(first.z(), second.z()); }
    public int minY() { return minY; }
    public int maxY() { return maxY; }

    public long volume() {
        return ((long) maxX() - minX() + 1)
            * ((long) maxY - minY + 1)
            * ((long) maxZ() - minZ() + 1);
    }

    public AreaSelection extendTop(int amount) {
        return new AreaSelection(first, second, minY, Math.addExact(maxY, amount));
    }

    public AreaSelection extendBottom(int amount) {
        return new AreaSelection(first, second, Math.subtractExact(minY, amount), maxY);
    }

    public AreaSelection moveVertically(int amount) {
        return new AreaSelection(
            new BlockPosition(first.x(), Math.addExact(first.y(), amount), first.z()),
            new BlockPosition(second.x(), Math.addExact(second.y(), amount), second.z()),
            Math.addExact(minY, amount), Math.addExact(maxY, amount)
        );
    }

    public boolean contains(BlockPosition pos) {
        return pos.x() >= minX() && pos.x() <= maxX()
            && pos.z() >= minZ() && pos.z() <= maxZ()
            && pos.y() >= minY && pos.y() <= maxY;
    }
}
