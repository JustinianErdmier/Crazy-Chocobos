package com.dragn0007.chocobos;

import com.dragn0007.chocobos.entities.ChocoboRender;
import com.dragn0007.chocobos.entities.EntityTypes;
import com.dragn0007.chocobos.event.ChocobosClientEvent;
import com.dragn0007.chocobos.gui.CCMenuTypes;
import com.dragn0007.chocobos.gui.ChocoboScreen;
import com.dragn0007.chocobos.util.CCNetwork;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class ChocobosClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        CCNetwork.registerClient();
        EntityRenderers.register(EntityTypes.CHOCOBO_ENTITY.get(), ChocoboRender::new);
        MenuScreens.register(CCMenuTypes.CHOCOBO_MENU.get(), ChocoboScreen::new);

        KeyBindingHelper.registerKeyBinding(ChocobosClientEvent.SPEED_UP);
        KeyBindingHelper.registerKeyBinding(ChocobosClientEvent.SLOW_DOWN);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (ChocobosClientEvent.SPEED_UP.wasPressed()) {
                CCNetwork.sendSpeedRequest(1);
            }
            while (ChocobosClientEvent.SLOW_DOWN.wasPressed()) {
                CCNetwork.sendSpeedRequest(-1);
            }
        });
    }
}
