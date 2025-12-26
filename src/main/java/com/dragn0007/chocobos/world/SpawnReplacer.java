package com.dragn0007.chocobos.world;

import com.dragn0007.chocobos.entities.*;
import com.dragn0007.chocobos.util.ChocobosCommonConfig;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.horse.Donkey;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.animal.horse.Mule;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

public class SpawnReplacer {

    public static void onSpawn(Entity entity, Level level) {

        //Horse
        if (ChocobosCommonConfig.REPLACE_HORSES_VALUE && entity instanceof Horse) {
            Horse vanillaHorse = (Horse) entity;

            if (level.isClientSide) {
                return;
            }

            Chocobo chocobo = EntityTypes.CHOCOBO_ENTITY.get().create(level);
            if (chocobo != null) {
                chocobo.copyPosition(vanillaHorse);

                chocobo.setCustomName(vanillaHorse.getCustomName());
                chocobo.setOwnerUUID(vanillaHorse.getOwnerUUID());
                chocobo.setAge(vanillaHorse.getAge());
                chocobo.getAttribute(Attributes.MAX_HEALTH).setBaseValue(chocobo.generateRandomMaxHealth());
                chocobo.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(chocobo.generateRandomSpeed());
                chocobo.getAttribute(Attributes.JUMP_STRENGTH).setBaseValue(chocobo.generateRandomJumpStrength());

                int randomVariant = level.getRandom().nextInt(ChocoboModel.Variant.values().length);
                chocobo.setVariant(randomVariant);

                int randomOverlayVariant = level.getRandom().nextInt(ChocoboMarkingLayer.Overlay.values().length);
                chocobo.setOverlayVariant(randomOverlayVariant);

                int randomBreed = level.getRandom().nextInt(BreedModel.values().length);
                chocobo.setBreed(randomBreed);

                level.addFreshEntity(chocobo);
                vanillaHorse.discard();
            }
        }

        //Donkey
        if (ChocobosCommonConfig.REPLACE_HORSES_VALUE && entity instanceof Donkey) {
            Donkey vanillaDonkey = (Donkey) entity;

            if (level.isClientSide) {
                return;
            }

            Chocobo chocobo = EntityTypes.CHOCOBO_ENTITY.get().create(level);
            if (chocobo != null) {
                chocobo.copyPosition(vanillaDonkey);

                chocobo.setCustomName(vanillaDonkey.getCustomName());
                chocobo.setOwnerUUID(vanillaDonkey.getOwnerUUID());
                chocobo.setAge(vanillaDonkey.getAge());
                chocobo.getAttribute(Attributes.MAX_HEALTH).setBaseValue(chocobo.generateRandomMaxHealth());
                chocobo.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(chocobo.generateRandomSpeed());
                chocobo.getAttribute(Attributes.JUMP_STRENGTH).setBaseValue(chocobo.generateRandomJumpStrength());

                int randomVariant = level.getRandom().nextInt(ChocoboModel.Variant.values().length);
                chocobo.setVariant(randomVariant);

                int randomOverlayVariant = level.getRandom().nextInt(ChocoboMarkingLayer.Overlay.values().length);
                chocobo.setOverlayVariant(randomOverlayVariant);

                int randomBreed = level.getRandom().nextInt(BreedModel.values().length);
                chocobo.setBreed(randomBreed);

                level.addFreshEntity(chocobo);
                vanillaDonkey.discard();
            }
        }

        //Mule
        if (ChocobosCommonConfig.REPLACE_HORSES_VALUE && entity instanceof Mule) {
            Mule vanillaMule = (Mule) entity;

            if (level.isClientSide) {
                return;
            }

            Chocobo chocobo = EntityTypes.CHOCOBO_ENTITY.get().create(level);
            if (chocobo != null) {
                chocobo.copyPosition(vanillaMule);

                chocobo.setCustomName(vanillaMule.getCustomName());
                chocobo.setOwnerUUID(vanillaMule.getOwnerUUID());
                chocobo.setAge(vanillaMule.getAge());
                chocobo.getAttribute(Attributes.MAX_HEALTH).setBaseValue(chocobo.generateRandomMaxHealth());
                chocobo.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(chocobo.generateRandomSpeed());
                chocobo.getAttribute(Attributes.JUMP_STRENGTH).setBaseValue(chocobo.generateRandomJumpStrength());

                int randomVariant = level.getRandom().nextInt(ChocoboModel.Variant.values().length);
                chocobo.setVariant(randomVariant);

                int randomOverlayVariant = level.getRandom().nextInt(ChocoboMarkingLayer.Overlay.values().length);
                chocobo.setOverlayVariant(randomOverlayVariant);

                int randomBreed = level.getRandom().nextInt(BreedModel.values().length);
                chocobo.setBreed(randomBreed);

                level.addFreshEntity(chocobo);
                vanillaMule.discard();
            }
        }

    }

}