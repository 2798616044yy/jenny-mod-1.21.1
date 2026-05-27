package com.trolmastercard.sexmod.client.renderer;

import com.trolmastercard.sexmod.client.model.GenericGeoModel;
import com.trolmastercard.sexmod.entity.EntityBia;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class BiaRenderer extends GeoEntityRenderer<EntityBia> {
    public BiaRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new GenericGeoModel<>("bia", "biadressed", "bia"));
        this.shadowRadius = 0.5f;
    }
}
