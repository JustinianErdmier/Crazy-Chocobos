package com.dragn0007.chocobos.items;

import com.dragn0007.chocobos.CrazyChocobos;
import com.dragn0007.chocobos.blocks.CCBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class CCItemGroup {

    public static final CreativeModeTab CHOCOBO_GROUP = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            new ResourceLocation(CrazyChocobos.MODID, "chocobos"),
            FabricItemGroup.builder().icon(() -> new ItemStack(CCItems.CHOCOBO_ICON.get()))
                    .title(Component.translatable("itemGroup.chocobos"))
                    .displayItems((displayParameters, output) -> {
                        output.accept(CCItems.CHOCOBO_SPAWN_EGG.get());
                        output.accept(CCItems.CHOCOBO_EGG.get());
                        output.accept(CCItems.CHOCOBO.get());
                        output.accept(CCItems.COOKED_CHOCOBO.get());
                        output.accept(CCBlocks.CHOCOBO_NEST.get());

                        output.accept(CCItems.LEATHER_CHOCOBO_ARMOR.get());
                        output.accept(CCItems.IRON_CHOCOBO_ARMOR.get());
                        output.accept(CCItems.GOLD_CHOCOBO_ARMOR.get());
                        output.accept(CCItems.DIAMOND_CHOCOBO_ARMOR.get());
                        output.accept(CCItems.NETHERITE_CHOCOBO_ARMOR.get());
                    }).build());

    public static void register() {
    }
}
