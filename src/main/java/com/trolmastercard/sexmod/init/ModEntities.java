package com.trolmastercard.sexmod.init;

import com.trolmastercard.sexmod.Main;
import com.trolmastercard.sexmod.entity.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, Main.MODID);

    // Entity registrations
    public static final Supplier<EntityType<EntityJenny>> JENNY = ENTITIES.register("jenny",
            () -> EntityType.Builder.of(EntityJenny::new, MobCategory.CREATURE)
                    .sized(0.6f, 1.8f).build("jenny"));

    public static final Supplier<EntityType<EntityEllie>> ELLIE = ENTITIES.register("ellie",
            () -> EntityType.Builder.of(EntityEllie::new, MobCategory.CREATURE)
                    .sized(0.6f, 1.8f).build("ellie"));

    public static final Supplier<EntityType<EntityBia>> BIA = ENTITIES.register("bia",
            () -> EntityType.Builder.of(EntityBia::new, MobCategory.CREATURE)
                    .sized(0.6f, 1.8f).build("bia"));

    public static final Supplier<EntityType<EntityAllie>> ALLIE = ENTITIES.register("allie",
            () -> EntityType.Builder.of(EntityAllie::new, MobCategory.CREATURE)
                    .sized(0.6f, 1.8f).build("allie"));

    public static final Supplier<EntityType<EntityBee>> BEE = ENTITIES.register("bee",
            () -> EntityType.Builder.of(EntityBee::new, MobCategory.CREATURE)
                    .sized(0.5f, 1.6f).build("bee"));

    public static final Supplier<EntityType<EntitySlime>> SLIME = ENTITIES.register("slime_girl",
            () -> EntityType.Builder.of(EntitySlime::new, MobCategory.CREATURE)
                    .sized(0.6f, 1.6f).build("slime_girl"));

    public static final Supplier<EntityType<EntityGoblin>> GOBLIN = ENTITIES.register("goblin",
            () -> EntityType.Builder.of(EntityGoblin::new, MobCategory.CREATURE)
                    .sized(0.5f, 1.5f).build("goblin"));

    public static final Supplier<EntityType<EntityKobold>> KOBOLD = ENTITIES.register("kobold",
            () -> EntityType.Builder.of(EntityKobold::new, MobCategory.CREATURE)
                    .sized(0.5f, 1.4f).build("kobold"));

    public static final Supplier<EntityType<EntityGalath>> GALATH = ENTITIES.register("galath",
            () -> EntityType.Builder.of(EntityGalath::new, MobCategory.CREATURE)
                    .sized(0.7f, 2.0f).build("galath"));

    public static final Supplier<EntityType<EntityManglelie>> MANGLELIE = ENTITIES.register("manglelie",
            () -> EntityType.Builder.of(EntityManglelie::new, MobCategory.CREATURE)
                    .sized(0.6f, 1.8f).build("manglelie"));

    public static final Supplier<EntityType<EntityCat>> CAT_GIRL = ENTITIES.register("cat_girl",
            () -> EntityType.Builder.of(EntityCat::new, MobCategory.CREATURE)
                    .sized(0.5f, 1.7f).build("cat_girl"));

    public static void register(IEventBus bus) {
        ENTITIES.register(bus);
    }

    public static void registerSpawnPlacements() {
        // Spawn placement rules are configured via entity attributes
    }
}
