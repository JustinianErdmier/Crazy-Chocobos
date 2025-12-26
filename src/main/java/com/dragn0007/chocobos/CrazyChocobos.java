package com.dragn0007.chocobos;

import com.dragn0007.chocobos.blocks.CCBlocks;
import com.dragn0007.chocobos.entities.EntityTypes;
import com.dragn0007.chocobos.gui.CCMenuTypes;
import com.dragn0007.chocobos.items.CCItemGroup;
import com.dragn0007.chocobos.items.CCItems;
import com.dragn0007.chocobos.util.CCNetwork;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import software.bernie.geckolib.GeckoLib;


public class CrazyChocobos implements ModInitializer
{
    public static final String MODID = "chocobos";

    @Override
    public void onInitialize()
    {
        CCItems.register();
        CCBlocks.register();
        CCItemGroup.register();
        EntityTypes.register();
        CCMenuTypes.register();

        FabricDefaultAttributeRegistry.register(EntityTypes.CHOCOBO_ENTITY.get(), com.dragn0007.chocobos.entities.Chocobo.createBaseChocoboAttributes());

        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            com.dragn0007.chocobos.world.SpawnReplacer.onSpawn(entity, world);
        });

        GeckoLib.initialize();
        CCNetwork.register();
    }
}