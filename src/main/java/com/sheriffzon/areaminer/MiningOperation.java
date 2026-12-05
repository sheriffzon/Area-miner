package com.sheriffzon.areaminer;

/** Per-operation drop choice; it is deliberately not stored as a global preference. */
public record MiningOperation(DropMode dropMode, long eligibleBlockCount, long requiredDurability) {
    public enum DropMode { COLLECT, DISCARD }

    public MiningOperation {
        if (dropMode == null) throw new IllegalArgumentException("dropMode is required");
        if (eligibleBlockCount < 0 || requiredDurability < 0) throw new IllegalArgumentException("Counts cannot be negative");
        if (requiredDurability != DurabilityCalculator.requiredDurability(eligibleBlockCount)) {
            throw new IllegalArgumentException("Durability requirement must match the eligible block count");
        }
    }

    public static MiningOperation create(DropMode mode, long eligibleBlocks) {
        return new MiningOperation(mode, eligibleBlocks, DurabilityCalculator.requiredDurability(eligibleBlocks));
    }
}
