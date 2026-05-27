package com.trolmastercard.sexmod.client.renderer;

import com.trolmastercard.sexmod.client.model.GenericGeoModel;
import com.trolmastercard.sexmod.entity.EntityAllie;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class AllieRenderer extends GeoEntityRenderer<EntityAllie> {
    public AllieRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new GenericGeoModel<>("allie"));
        this.shadowRadius = 0.5f;
    }
}
