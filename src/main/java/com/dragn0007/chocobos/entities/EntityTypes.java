package com.dragn0007.chocobos.entities;

import com.dragn0007.chocobos.util.RegistryObject;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

import static com.dragn0007.chocobos.CrazyChocobos.MODID;

public class EntityTypes {

    public static final RegistryObject<EntityType<Chocobo>> CHOCOBO_ENTITY = register("chocobo",
            EntityType.Builder.of(Chocobo::new,
                            MobCategory.CREATURE)
                    .sized(1.5f, 2f)
                    .build(new ResourceLocation(MODID, "chocobo").toString()));

    private static <T extends EntityType<?>> RegistryObject<T> register(String name, T type) {
        return new RegistryObject<>(Registry.register(BuiltInRegistries.ENTITY_TYPE, new ResourceLocation(MODID, name), type));
    }

    public static void register() {
    }
}

