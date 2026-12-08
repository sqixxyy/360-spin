package com.example.spin360;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class SpinClient implements ClientModInitializer {
    private static final KeyBinding SPIN_KEY = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                    "key.360spin.spin",
                    InputUtil.Type.KEYSYM,
                    GLFW.GLFW_KEY_R,
                    KeyBinding.Category.MISC
            )
    );

    private float savedYaw;
    private boolean restoreNextTick;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) {
                restoreNextTick = false;
                return;
            }

            if (restoreNextTick) {
                client.player.setYaw(savedYaw);
                restoreNextTick = false;
            }

            while (SPIN_KEY.wasPressed()) {
                if (!restoreNextTick) {
                    savedYaw = client.player.getYaw();
                    client.player.setYaw(savedYaw + 360.0F);
                    restoreNextTick = true;
                }
            }
        });
    }
}
