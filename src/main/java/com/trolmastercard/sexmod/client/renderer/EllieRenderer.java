package com.trolmastercard.sexmod.client.renderer;

import com.trolmastercard.sexmod.client.model.GenericGeoModel;
import com.trolmastercard.sexmod.entity.EntityEllie;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class EllieRenderer extends GeoEntityRenderer<EntityEllie> {
    public EllieRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new GenericGeoModel<>("ellie", "dressed", "ellie"));
        this.shadowRadius = 0.5f;
    }
}
