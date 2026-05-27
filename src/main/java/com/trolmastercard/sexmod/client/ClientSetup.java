package com.trolmastercard.sexmod.client;

import com.trolmastercard.sexmod.Main;
import com.trolmastercard.sexmod.client.renderer.*;
import com.trolmastercard.sexmod.init.ModEntities;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

@EventBusSubscriber(modid = Main.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        // Key bindings and other client setup
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.JENNY.get(),
                ctx -> new JennyRenderer(ctx));
        event.registerEntityRenderer(ModEntities.ELLIE.get(),
                ctx -> new EllieRenderer(ctx));
        event.registerEntityRenderer(ModEntities.BIA.get(),
                ctx -> new BiaRenderer(ctx));
        event.registerEntityRenderer(ModEntities.ALLIE.get(),
                ctx -> new AllieRenderer(ctx));
        event.registerEntityRenderer(ModEntities.BEE.get(),
                ctx -> new BeeRenderer(ctx));
        event.registerEntityRenderer(ModEntities.SLIME.get(),
                ctx -> new SlimeRenderer(ctx));
        event.registerEntityRenderer(ModEntities.GOBLIN.get(),
                ctx -> new GoblinRenderer(ctx));
        event.registerEntityRenderer(ModEntities.KOBOLD.get(),
                ctx -> new KoboldRenderer(ctx));
        event.registerEntityRenderer(ModEntities.GALATH.get(),
                ctx -> new GalathRenderer(ctx));
        event.registerEntityRenderer(ModEntities.MANGLELIE.get(),
                ctx -> new ManglelieRenderer(ctx));
        event.registerEntityRenderer(ModEntities.CAT_GIRL.get(),
                ctx -> new CatRenderer(ctx));
    }

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        // Register model layers if needed
    }
}
