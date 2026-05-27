package com.trolmastercard.sexmod.client.renderer;

import com.trolmastercard.sexmod.client.model.GenericGeoModel;
import com.trolmastercard.sexmod.entity.EntityCat;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class CatRenderer extends GeoEntityRenderer<EntityCat> {
    public CatRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new GenericGeoModel<>("cat"));
        this.shadowRadius = 0.4f;
    }
}
