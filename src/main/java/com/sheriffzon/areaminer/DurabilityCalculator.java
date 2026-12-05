package com.sheriffzon.areaminer;

/**
 * Area Miner's deterministic resource model. One eligible block costs one
 * durability unit. Unbreaking multiplies the supplied durability pool by
 * (level + 1); Mending adds 10% per level. Efficiency is intentionally ignored.
 *
 * This is a mod resource calculation, not a simulation of vanilla random
 * Unbreaking damage rolls. The same formula is used for preview and commit.
 */
public final class DurabilityCalculator {
    private DurabilityCalculator() { }

    public static double effectiveDurability(int remainingDurability, int unbreakingLevel, int mendingLevel) {
        if (remainingDurability < 0 || unbreakingLevel < 0 || mendingLevel < 0) {
            throw new IllegalArgumentException("Durability and enchantment levels cannot be negative");
        }
        return remainingDurability * (unbreakingLevel + 1.0) * (1.0 + 0.10 * mendingLevel);
    }

    public static long requiredDurability(long eligibleBlocks) {
        if (eligibleBlocks < 0) throw new IllegalArgumentException("eligibleBlocks cannot be negative");
        return eligibleBlocks;
    }

    public static boolean isSufficient(long required, double supplied) {
        return required >= 0 && supplied >= required;
    }
}
