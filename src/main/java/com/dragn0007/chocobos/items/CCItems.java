package com.dragn0007.chocobos.items;

import com.dragn0007.chocobos.CrazyChocobos;
import com.dragn0007.chocobos.entities.EntityTypes;
import com.dragn0007.chocobos.util.RegistryObject;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public class CCItems {

    //Eggs
    public static final RegistryObject<Item> CHOCOBO_SPAWN_EGG = register("chocobo_spawn_egg",
            new SpawnEggItem(EntityTypes.CHOCOBO_ENTITY.get(), 0xeec058, 0xc69e43, new Item.Properties().stacksTo(64)));

    public static final RegistryObject<Item> CHOCOBO_EGG = register("chocobo_egg",
            new ChocoboEggItem((new Item.Properties()).stacksTo(1)));

    public static final RegistryObject<Item> NETHERITE_CHOCOBO_ARMOR = register("netherite_chocobo_armor",
            new ChocoboArmorItem(15, (new Item.Properties()).stacksTo(1)));
    public static final RegistryObject<Item> DIAMOND_CHOCOBO_ARMOR = register("diamond_chocobo_armor",
            new ChocoboArmorItem(11, (new Item.Properties()).stacksTo(1)));
    public static final RegistryObject<Item> GOLD_CHOCOBO_ARMOR = register("gold_chocobo_armor",
            new ChocoboArmorItem(7, (new Item.Properties()).stacksTo(1)));
    public static final RegistryObject<Item> IRON_CHOCOBO_ARMOR = register("iron_chocobo_armor",
            new ChocoboArmorItem(5, (new Item.Properties()).stacksTo(1)));
    public static final RegistryObject<Item> LEATHER_CHOCOBO_ARMOR = register("leather_chocobo_armor",
            new ChocoboArmorItem(3, (new Item.Properties()).stacksTo(1)));


    //Food/ Items
    public static final RegistryObject<Item> CHOCOBO = register("chocobo",
            new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationMod(1).build())));
    public static final RegistryObject<Item> COOKED_CHOCOBO = register("cooked_chocobo",
            new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationMod(1).build())));


    //Mod Item Tab Icon (UNOBTAINABLE)
    public static final RegistryObject<Item> CHOCOBO_ICON = register("chocobo_icon",
            new Item(new Item.Properties()));

    private static <T extends Item> RegistryObject<T> register(String name, T item) {
        return new RegistryObject<>(Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(CrazyChocobos.MODID, name), item));
    }

    public static void register() {
    }
}