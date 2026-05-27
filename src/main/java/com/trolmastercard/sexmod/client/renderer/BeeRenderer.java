package com.trolmastercard.sexmod.client.renderer;

import com.trolmastercard.sexmod.client.model.GenericGeoModel;
import com.trolmastercard.sexmod.entity.EntityBee;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class BeeRenderer extends GeoEntityRenderer<EntityBee> {
    public BeeRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new GenericGeoModel<>("bee"));
        this.shadowRadius = 0.4f;
    }
}
