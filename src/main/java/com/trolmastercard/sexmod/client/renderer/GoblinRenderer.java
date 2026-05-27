package com.trolmastercard.sexmod.client.renderer;

import com.trolmastercard.sexmod.client.model.GenericGeoModel;
import com.trolmastercard.sexmod.entity.EntityGoblin;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class GoblinRenderer extends GeoEntityRenderer<EntityGoblin> {
    public GoblinRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new GenericGeoModel<>("goblin"));
        this.shadowRadius = 0.4f;
    }
}
