package com.trolmastercard.sexmod.network;

import com.trolmastercard.sexmod.Main;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record SyncEntityDataPacket(int entityId, String dataKey, int dataValue) implements CustomPacketPayload {

    public static final Type<SyncEntityDataPacket> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(Main.MODID, "sync_entity_data"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SyncEntityDataPacket> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.VAR_INT, SyncEntityDataPacket::entityId,
                    ByteBufCodecs.STRING_UTF8, SyncEntityDataPacket::dataKey,
                    ByteBufCodecs.VAR_INT, SyncEntityDataPacket::dataValue,
                    SyncEntityDataPacket::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleClient(SyncEntityDataPacket packet, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            var player = ctx.player();
            var level = player.level();
            var entity = level.getEntity(packet.entityId());
            if (entity != null) {
                // Handle synced data on client
            }
        });
    }
}
