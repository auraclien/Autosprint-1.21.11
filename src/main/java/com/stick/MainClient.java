package com.stick;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class MainClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            
            // Mojang mappings: xo, yo, zo вместо getX, getY, getZ
            // prevX, prevY, prevZ называются xo, yo, zo в старых, а тут getX() работает так же
            double dx = client.player.getX() - client.player.xo;
            double dz = client.player.getZ() - client.player.zo;
            boolean isMoving = (dx * dx + dz * dz) > 0.001;
            
            if (isMoving && !client.player.isShiftKeyDown() && !client.player.isUsingItem()) {
                client.player.setSprinting(true);
            }
        });
    }
}
