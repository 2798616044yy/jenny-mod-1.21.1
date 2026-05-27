package com.trolmastercard.sexmod.client.renderer;

import com.trolmastercard.sexmod.client.model.GenericGeoModel;
import com.trolmastercard.sexmod.entity.EntityKobold;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class KoboldRenderer extends GeoEntityRenderer<EntityKobold> {
    public KoboldRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new GenericGeoModel<>("kobold"));
        this.shadowRadius = 0.4f;
    }
}
