package com.sheriffzon.areaminer;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryFriendlyByteBuf;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AreaMiner implements ModInitializer {
    public static final String MOD_ID = "area_miner";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.initialize();
        PayloadTypeRegistry.serverboundPlay().register(SelectorActionPayload.TYPE, SelectorActionPayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(SelectorActionPayload.TYPE, (payload, context) -> {
            var player = context.player();
            if (!player.getMainHandItem().is(ModItems.AREA_SELECTOR)
                    && !player.getOffhandItem().is(ModItems.AREA_SELECTOR)) return;
            AreaSelectorState state = AreaSelectorItem.stateFor(player.getUUID());
            boolean changed = state.applyAction(payload.action(), AreaMinerConfig.DEFAULT,
                    player.level().getMinY(), player.level().getMaxY());
            if (changed) {
                state.selection().ifPresent(selection -> player.sendSystemMessage(
                        net.minecraft.network.chat.Component.literal(
                                "Area Miner: selection updated (" + selection.volume() + " blocks).")));
            }
        });
        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) ->
                AreaSelectorItem.clearState(handler.player.getUUID()));
        LOGGER.info("Area Miner initialised for Minecraft 26.2.");
    }
}
