package com.dragn0007.chocobos.event;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;

public class ChocobosClientEvent {

    public static final KeyMapping SPEED_UP = new KeyMapping("key.chocobos.speed_up", InputConstants.KEY_LCONTROL, "key.chocobos.categories.chocobos");
    public static final KeyMapping SLOW_DOWN = new KeyMapping("key.chocobos.slow_down", InputConstants.KEY_LALT, "key.chocobos.categories.chocobos");

}