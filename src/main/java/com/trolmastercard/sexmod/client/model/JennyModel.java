package com.trolmastercard.sexmod.client.model;

import com.trolmastercard.sexmod.Main;
import com.trolmastercard.sexmod.entity.EntityJenny;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class JennyModel extends GeoModel<EntityJenny> {

    @Override
    public ResourceLocation getModelResource(EntityJenny entity) {
        return ResourceLocation.fromNamespaceAndPath(Main.MODID,
                "geo/jenny/jenny" + (entity.getOutfitState() == 0 ? "dressed" : "nude") + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(EntityJenny entity) {
        return ResourceLocation.fromNamespaceAndPath(Main.MODID,
                "textures/entity/jenny/jenny_" + (entity.getOutfitState() == 0 ? "dressed" : "nude") + ".png");
    }

    @Override
    public ResourceLocation getAnimationResource(EntityJenny entity) {
        return ResourceLocation.fromNamespaceAndPath(Main.MODID,
                "animations/jenny/jenny.animation.json");
    }
}
