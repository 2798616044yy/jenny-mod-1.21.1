package com.trolmastercard.sexmod.init;

import com.trolmastercard.sexmod.Main;
import com.trolmastercard.sexmod.entity.*;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = Main.MODID, bus = EventBusSubscriber.Bus.MOD)
public class ModEvents {

    @SubscribeEvent
    public static void registerEntityAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.JENNY.get(), EntityJenny.createAttributes().build());
        event.put(ModEntities.ELLIE.get(), EntityEllie.createAttributes().build());
        event.put(ModEntities.BIA.get(), EntityBia.createAttributes().build());
        event.put(ModEntities.ALLIE.get(), EntityAllie.createAttributes().build());
        event.put(ModEntities.BEE.get(), EntityBee.createAttributes().build());
        event.put(ModEntities.SLIME.get(), EntitySlime.createAttributes().build());
        event.put(ModEntities.GOBLIN.get(), EntityGoblin.createAttributes().build());
        event.put(ModEntities.KOBOLD.get(), EntityKobold.createAttributes().build());
        event.put(ModEntities.GALATH.get(), EntityGalath.createAttributes().build());
        event.put(ModEntities.MANGLELIE.get(), EntityManglelie.createAttributes().build());
        event.put(ModEntities.CAT_GIRL.get(), EntityCat.createAttributes().build());
    }
}
