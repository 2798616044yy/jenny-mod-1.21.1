package com.trolmastercard.sexmod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;

import java.util.Optional;

/**
 * Render layer for Curios equipment on players.
 * Replaces the old BaublesRenderLayer.
 */
public class CuriosRenderLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

    public CuriosRenderLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) {
        super(parent);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight,
                       AbstractClientPlayer player, float limbSwing, float limbSwingAmount,
                       float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {

        CuriosApi.getCuriosInventory(player).ifPresent(inventory -> {
            // Render curios items on the player model
            Optional<SlotResult> headSlot = inventory.findFirstCurio("head");
            Optional<SlotResult> bodySlot = inventory.findFirstCurio("body");
            // Additional slot rendering would go here
        });
    }
}
