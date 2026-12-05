package com.sheriffzon.areaminer;

/** Validated server-side limits and selection defaults. */
public record AreaMinerConfig(long maxSelectionVolume, int maxBlocksPerTick,
                              boolean protectBlockEntities) {
    public static final AreaMinerConfig DEFAULT = new AreaMinerConfig(32_768, 128, true);

    public AreaMinerConfig {
        if (maxSelectionVolume < 1) throw new IllegalArgumentException("maxSelectionVolume must be positive");
        if (maxBlocksPerTick < 1) throw new IllegalArgumentException("maxBlocksPerTick must be positive");
    }

    public void validate(AreaSelection selection) {
        if (selection.volume() > maxSelectionVolume) {
            throw new IllegalArgumentException("Selection exceeds the configured volume limit of " + maxSelectionVolume);
        }
    }
}
