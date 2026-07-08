package com.samelon.biometagshud.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;

import org.lwjgl.input.Keyboard;

import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.InputEvent;

public class KeyHandler {

    public static final KeyBinding TOGGLE_HUD = new KeyBinding(
        "key.biometagshud.toggle",
        Keyboard.KEY_NONE,
        "key.categories.biometagshud");

    public static final KeyBinding MOVE_HUD = new KeyBinding(
        "key.biometagshud.position",
        Keyboard.KEY_NONE,
        "key.categories.biometagshud");

    public KeyHandler() {
        ClientRegistry.registerKeyBinding(TOGGLE_HUD);
        ClientRegistry.registerKeyBinding(MOVE_HUD);
    }

    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        if (TOGGLE_HUD.isPressed()) {
            BiomeTagsOverlay.hudVisible = !BiomeTagsOverlay.hudVisible;
        } else if (MOVE_HUD.isPressed()) {
            Minecraft.getMinecraft()
                .displayGuiScreen(new PositionGui());
        }
    }
}
