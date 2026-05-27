package com.trolmastercard.sexmod.network;

import com.trolmastercard.sexmod.Main;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record NPCEditorPacket(int entityId, int slot, int value) implements CustomPacketPayload {

    public static final Type<NPCEditorPacket> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(Main.MODID, "npc_editor"));

    public static final StreamCodec<RegistryFriendlyByteBuf, NPCEditorPacket> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.VAR_INT, NPCEditorPacket::entityId,
                    ByteBufCodecs.VAR_INT, NPCEditorPacket::slot,
                    ByteBufCodecs.VAR_INT, NPCEditorPacket::value,
                    NPCEditorPacket::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(NPCEditorPacket packet, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            var player = ctx.player();
            var level = player.level();
            var entity = level.getEntity(packet.entityId());
            if (entity != null) {
                // Handle NPC editor data change
            }
        });
    }
}
