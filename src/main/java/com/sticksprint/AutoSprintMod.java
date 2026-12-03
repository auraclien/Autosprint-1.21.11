package com.sticksprint;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public class AutoSprintMod implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            // Проверяем, двигается ли игрок физически (по координатам)
            double dx = client.player.getX() - client.player.prevX;
            double dz = client.player.getZ() - client.player.prevZ;
            boolean isMoving = (dx * dx + dz * dz) > 0.001;

            // Если двигается, не крадется и не использует предмет - включаем спринт
            if (isMoving && !client.player.isSneaking() && !client.player.isUsingItem()) {
                client.player.setSprinting(true);
            }
        });
    }
}
