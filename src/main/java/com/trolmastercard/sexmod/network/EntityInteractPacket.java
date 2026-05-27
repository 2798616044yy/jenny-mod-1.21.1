package com.trolmastercard.sexmod.network;

import com.trolmastercard.sexmod.Main;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record EntityInteractPacket(int entityId, int interactionType) implements CustomPacketPayload {

    public static final Type<EntityInteractPacket> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(Main.MODID, "entity_interact"));

    public static final StreamCodec<RegistryFriendlyByteBuf, EntityInteractPacket> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.VAR_INT, EntityInteractPacket::entityId,
                    ByteBufCodecs.VAR_INT, EntityInteractPacket::interactionType,
                    EntityInteractPacket::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(EntityInteractPacket packet, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            var player = ctx.player();
            var level = player.level();
            var entity = level.getEntity(packet.entityId());
            if (entity != null) {
                // Handle entity interaction based on type
            }
        });
    }
}
