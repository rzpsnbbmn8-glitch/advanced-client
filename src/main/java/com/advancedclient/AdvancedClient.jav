package com.advancedclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public class AdvancedClient implements ClientModInitializer {
    private boolean menuOpen = false;
    private boolean wasPressed = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            long window = MinecraftClient.getInstance().getWindow().getHandle();
            boolean pressed = GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;

            if (pressed && !wasPressed) {
                menuOpen = !menuOpen;
                if (menuOpen) {
                    client.setScreen(new AdvancedMenu());
                } else {
                    client.setScreen(null);
                }
            }

            wasPressed = pressed;
        });
    }
}
