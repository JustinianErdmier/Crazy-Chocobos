package com.dragn0007.chocobos.gui;

import com.dragn0007.chocobos.CrazyChocobos;
import com.dragn0007.chocobos.util.RegistryObject;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

public class CCMenuTypes {
    public static final RegistryObject<MenuType<ChocoboMenu>> CHOCOBO_MENU = registerMenuType("chocobo_menu", (syncId, inventory, buf) -> new ChocoboMenu(syncId, inventory, buf));

    public static <T extends AbstractContainerMenu> RegistryObject<MenuType<T>> registerMenuType(String name, ExtendedScreenHandlerType.ExtendedFactory<T> factory) {
        return new RegistryObject<>(Registry.register(BuiltInRegistries.MENU, new ResourceLocation(CrazyChocobos.MODID, name), new ExtendedScreenHandlerType<>(factory)));
    }

    public static void register() {
    }
}
