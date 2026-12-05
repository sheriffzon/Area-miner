package com.sheriffzon.areaminer;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.entity.player.Player;

/**
 * Server-authoritative two-click selector. A third click starts a fresh
 * selection, preventing accidental edits to a completed region.
 */
public final class AreaSelectorItem extends Item {
    private static final Map<UUID, AreaSelectorState> STATES = new ConcurrentHashMap<>();

    public AreaSelectorItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null) return InteractionResult.PASS;
        if (context.getLevel().isClientSide()) return InteractionResult.SUCCESS;

        BlockPos clicked = context.getClickedPos();
        BlockPosition position = new BlockPosition(clicked.getX(), clicked.getY(), clicked.getZ());
        AreaSelectorState state = STATES.computeIfAbsent(player.getUUID(), ignored -> new AreaSelectorState());

        if (state.selection().isPresent()) {
            state.setFirst(position);
            player.displayClientMessage(Component.literal(
                    "Area Miner: new corner 1 set at " + clicked.toShortString() + "."), true);
            return InteractionResult.SUCCESS;
        }

        if (state.selection().isEmpty()) {
            state.setFirst(position);
            player.displayClientMessage(Component.literal(
                    "Area Miner: corner 1 set at " + clicked.toShortString() + ". Right-click another block for corner 2."), true);
            return InteractionResult.SUCCESS;
        }

        state.setSecond(position);
        AreaSelection selection = state.selection().orElseThrow();
        try {
            AreaMinerConfig.DEFAULT.validate(selection);
            player.displayClientMessage(Component.literal(
                    "Area Miner: selection set (" + selection.volume() + " blocks)."), true);
        } catch (IllegalArgumentException tooLarge) {
            state.clear();
            player.displayClientMessage(Component.literal(
                    "Area Miner: selection is too large. The selection was cleared."), true);
        }
        return InteractionResult.SUCCESS;
    }

    public static AreaSelectorState stateFor(UUID playerId) {
        return STATES.computeIfAbsent(playerId, ignored -> new AreaSelectorState());
    }

    public static void clearState(UUID playerId) {
        STATES.remove(playerId);
    }
}
