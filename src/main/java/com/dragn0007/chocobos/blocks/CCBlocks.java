package com.dragn0007.chocobos.blocks;

import com.dragn0007.chocobos.CrazyChocobos;
import com.dragn0007.chocobos.util.RegistryObject;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class CCBlocks {

    public static final RegistryObject<Block> CHOCOBO_NEST = registerBlock("chocobo_nest",
            new ChocoboNest());

    protected static <T extends Block> RegistryObject<T> registerBlock(String name, T block) {
        RegistryObject<T> toReturn = new RegistryObject<>(Registry.register(BuiltInRegistries.BLOCK, new ResourceLocation(CrazyChocobos.MODID, name), block));
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    protected static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(CrazyChocobos.MODID, name),
                new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register() {
    }
}
