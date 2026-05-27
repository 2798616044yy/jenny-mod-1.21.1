package com.trolmastercard.sexmod.init;

import com.trolmastercard.sexmod.Main;
import com.trolmastercard.sexmod.network.*;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.network.handling.IPayloadHandler;

public class ModPackets {

    public static void register() {
        // Network registration is handled via RegisterPayloadHandlersEvent
    }

    public static void onRegisterPayloads(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");

        registrar.playToServer(
                NPCEditorPacket.TYPE,
                NPCEditorPacket.STREAM_CODEC,
                NPCEditorPacket::handleServer
        );

        registrar.playToClient(
                SyncEntityDataPacket.TYPE,
                SyncEntityDataPacket.STREAM_CODEC,
                SyncEntityDataPacket::handleClient
        );

        registrar.playToServer(
                EntityInteractPacket.TYPE,
                EntityInteractPacket.STREAM_CODEC,
                EntityInteractPacket::handleServer
        );
    }
}
