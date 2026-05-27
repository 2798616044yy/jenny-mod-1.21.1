package com.trolmastercard.sexmod.client.renderer;

import com.trolmastercard.sexmod.client.model.GenericGeoModel;
import com.trolmastercard.sexmod.entity.EntityGalath;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class GalathRenderer extends GeoEntityRenderer<EntityGalath> {
    public GalathRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new GenericGeoModel<>("galath", "galath", "galath"));
        this.shadowRadius = 0.6f;
    }
}
