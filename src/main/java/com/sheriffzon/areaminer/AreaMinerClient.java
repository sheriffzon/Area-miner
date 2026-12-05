package com.sheriffzon.areaminer;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

/** Configurable selector controls, available in Minecraft's Controls menu. */
public final class AreaMinerClient implements ClientModInitializer {
    private static final KeyMapping ADJUST_UP = KeyMappingHelper.registerKeyMapping(
            new KeyMapping("key.area_miner.adjust_up", InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_UP, KeyMapping.Category.MISC));
    private static final KeyMapping ADJUST_DOWN = KeyMappingHelper.registerKeyMapping(
            new KeyMapping("key.area_miner.adjust_down", InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_DOWN, KeyMapping.Category.MISC));

    @Override
    public void onInitializeClient() {
        PayloadTypeRegistry.serverboundPlay().register(SelectorActionPayload.TYPE, SelectorActionPayload.CODEC);
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.level == null) return;
            if (!client.player.getMainHandItem().is(ModItems.AREA_SELECTOR)
                    && !client.player.getOffhandItem().is(ModItems.AREA_SELECTOR)) return;

            while (ADJUST_UP.consumeClick()) {
                boolean control = GLFW.glfwGetKey(client.getWindow().handle(), GLFW.GLFW_KEY_LEFT_CONTROL) == GLFW.GLFW_PRESS
                        || GLFW.glfwGetKey(client.getWindow().handle(), GLFW.GLFW_KEY_RIGHT_CONTROL) == GLFW.GLFW_PRESS;
                ClientPlayNetworking.send(new SelectorActionPayload(control ? 2 : 0));
            }
            while (ADJUST_DOWN.consumeClick()) {
                boolean control = GLFW.glfwGetKey(client.getWindow().handle(), GLFW.GLFW_KEY_LEFT_CONTROL) == GLFW.GLFW_PRESS
                        || GLFW.glfwGetKey(client.getWindow().handle(), GLFW.GLFW_KEY_RIGHT_CONTROL) == GLFW.GLFW_PRESS;
                ClientPlayNetworking.send(new SelectorActionPayload(control ? 3 : 1));
            }
        });
    }
}
