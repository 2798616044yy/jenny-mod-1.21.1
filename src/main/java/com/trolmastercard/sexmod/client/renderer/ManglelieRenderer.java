package com.trolmastercard.sexmod.client.renderer;

import com.trolmastercard.sexmod.client.model.GenericGeoModel;
import com.trolmastercard.sexmod.entity.EntityManglelie;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class ManglelieRenderer extends GeoEntityRenderer<EntityManglelie> {
    public ManglelieRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new GenericGeoModel<>("manglelie"));
        this.shadowRadius = 0.5f;
    }
}
