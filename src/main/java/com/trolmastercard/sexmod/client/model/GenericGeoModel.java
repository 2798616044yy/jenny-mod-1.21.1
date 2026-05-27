package com.trolmastercard.sexmod.client.model;

import com.trolmastercard.sexmod.Main;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.model.GeoModel;

public class GenericGeoModel<T extends LivingEntity & GeoEntity> extends GeoModel<T> {

    private final String entityName;
    private final String modelFileName;
    private final String animFileName;

    public GenericGeoModel(String entityName) {
        this.entityName = entityName;
        this.modelFileName = entityName;
        this.animFileName = entityName;
    }

    public GenericGeoModel(String entityName, String modelFileName, String animFileName) {
        this.entityName = entityName;
        this.modelFileName = modelFileName;
        this.animFileName = animFileName;
    }

    @Override
    public ResourceLocation getModelResource(T entity) {
        return ResourceLocation.fromNamespaceAndPath(Main.MODID,
                "geo/" + entityName + "/" + modelFileName + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(T entity) {
        return ResourceLocation.fromNamespaceAndPath(Main.MODID,
                "textures/entity/" + entityName + "/" + entityName + ".png");
    }

    @Override
    public ResourceLocation getAnimationResource(T entity) {
        return ResourceLocation.fromNamespaceAndPath(Main.MODID,
                "animations/" + entityName + "/" + animFileName + ".animation.json");
    }
}
