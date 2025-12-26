package com.dragn0007.chocobos.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class CCTags {

    public static class Items {

        public static final TagKey<Item> EGG = commonTag("eggs");

        public static TagKey<Item> commonTag (String name) {
            return ItemTags.create(new ResourceLocation("c", name));
        }
    }

}
