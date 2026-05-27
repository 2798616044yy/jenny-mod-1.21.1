package com.trolmastercard.sexmod.client.renderer;

import com.trolmastercard.sexmod.client.model.GenericGeoModel;
import com.trolmastercard.sexmod.entity.EntitySlime;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class SlimeRenderer extends GeoEntityRenderer<EntitySlime> {
    public SlimeRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new GenericGeoModel<>("slime"));
        this.shadowRadius = 0.5f;
    }
}
