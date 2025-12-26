package com.dragn0007.chocobos.util;

import com.dragn0007.chocobos.CrazyChocobos;
import com.dragn0007.chocobos.entities.AbstractChocobo;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

public class CCNetwork {

    public static final ResourceLocation SPEED_REQUEST_ID = new ResourceLocation(CrazyChocobos.MODID, "speed_request");
    public static final ResourceLocation PLAY_EMOTE_REQUEST_ID = new ResourceLocation(CrazyChocobos.MODID, "play_emote_request");
    public static final ResourceLocation PLAY_EMOTE_RESPONSE_ID = new ResourceLocation(CrazyChocobos.MODID, "play_emote_response");

    public static void register() {
        ServerPlayNetworking.registerGlobalReceiver(SPEED_REQUEST_ID, (server, player, handler, buf, responseSender) -> {
            int speedMod = buf.readInt();
            server.execute(() -> {
                if (player.getVehicle() instanceof AbstractChocobo chocobo) {
                    chocobo.handleSpeedRequest(speedMod);
                }
            });
        });

        ServerPlayNetworking.registerGlobalReceiver(PLAY_EMOTE_REQUEST_ID, (server, player, handler, buf, responseSender) -> {
            String emoteName = buf.readUtf();
            String loopType = buf.readUtf();
            server.execute(() -> {
                if (player.getVehicle() instanceof AbstractChocobo chocobo) {
                    FriendlyByteBuf responseBuf = PacketByteBufs.create();
                    responseBuf.writeInt(chocobo.getId());
                    responseBuf.writeUtf(emoteName);
                    responseBuf.writeUtf(loopType);

                    for (ServerPlayer trackingPlayer : PlayerLookup.tracking(chocobo)) {
                        ServerPlayNetworking.send(trackingPlayer, PLAY_EMOTE_RESPONSE_ID, responseBuf);
                    }
                    ServerPlayNetworking.send(player, PLAY_EMOTE_RESPONSE_ID, responseBuf);
                }
            });
        });
    }

    public static void registerClient() {
        ClientPlayNetworking.registerGlobalReceiver(PLAY_EMOTE_RESPONSE_ID, (client, handler, buf, responseSender) -> {
            int id = buf.readInt();
            String emoteName = buf.readUtf();
            String loopType = buf.readUtf();
            client.execute(() -> {
                ClientLevel level = client.level;
                if (level != null) {
                    Entity entity = level.getEntity(id);
                    if (entity instanceof AbstractChocobo chocobo) {
                        chocobo.playEmote(emoteName, loopType);
                    }
                }
            });
        });
    }

    public static void sendSpeedRequest(int speedMod) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        buf.writeInt(speedMod);
        ClientPlayNetworking.send(SPEED_REQUEST_ID, buf);
    }

    public static void sendEmoteRequest(String emoteName, String loopType) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        buf.writeUtf(emoteName);
        buf.writeUtf(loopType);
        ClientPlayNetworking.send(PLAY_EMOTE_REQUEST_ID, buf);
    }
}
