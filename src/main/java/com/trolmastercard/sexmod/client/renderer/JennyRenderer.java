package com.trolmastercard.sexmod.client.renderer;

import com.trolmastercard.sexmod.Main;
import com.trolmastercard.sexmod.client.model.GenericGeoModel;
import com.trolmastercard.sexmod.entity.EntityJenny;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class JennyRenderer extends GeoEntityRenderer<EntityJenny> {

    private final GenericGeoModel<EntityJenny> dressedModel;
    private final GenericGeoModel<EntityJenny> nudeModel;

    private static final ResourceLocation DRESSED_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Main.MODID, "textures/entity/jenny/jenny.png");
    private static final ResourceLocation NUDE_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Main.MODID, "textures/entity/jenny/jenny_nude.png");

    public JennyRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new GenericGeoModel<>("jenny", "jennydressed", "jenny"));
        this.dressedModel = new GenericGeoModel<>("jenny", "jennydressed", "jenny");
        this.nudeModel = new GenericGeoModel<>("jenny", "jennynude", "jenny");
        this.shadowRadius = 0.5f;
    }

    @Override
    public ResourceLocation getTextureLocation(EntityJenny entity) {
        return entity.getOutfitState() == 0 ? DRESSED_TEXTURE : NUDE_TEXTURE;
    }
}
