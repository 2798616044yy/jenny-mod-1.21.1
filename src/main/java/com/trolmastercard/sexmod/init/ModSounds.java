package com.trolmastercard.sexmod.init;

import com.trolmastercard.sexmod.Main;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModSounds {

    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, Main.MODID);

    // Generic
    public static final Supplier<SoundEvent> MOAN = registerSound("girls.generic.moan");

    // Jenny
    public static final Supplier<SoundEvent> JENNY_LIVING = registerSound("girls.jenny.living");
    public static final Supplier<SoundEvent> JENNY_HURT = registerSound("girls.jenny.hurt");
    public static final Supplier<SoundEvent> JENNY_DEATH = registerSound("girls.jenny.death");

    // Ellie
    public static final Supplier<SoundEvent> ELLIE_LIVING = registerSound("girls.ellie.living");
    public static final Supplier<SoundEvent> ELLIE_HURT = registerSound("girls.ellie.hurt");
    public static final Supplier<SoundEvent> ELLIE_DEATH = registerSound("girls.ellie.death");

    // Bia
    public static final Supplier<SoundEvent> BIA_LIVING = registerSound("girls.bia.living");
    public static final Supplier<SoundEvent> BIA_HURT = registerSound("girls.bia.hurt");
    public static final Supplier<SoundEvent> BIA_DEATH = registerSound("girls.bia.death");

    // Allie
    public static final Supplier<SoundEvent> ALLIE_LIVING = registerSound("girls.allie.living");
    public static final Supplier<SoundEvent> ALLIE_HURT = registerSound("girls.allie.hurt");

    // Slime
    public static final Supplier<SoundEvent> SLIME_LIVING = registerSound("girls.slime.living");
    public static final Supplier<SoundEvent> SLIME_HURT = registerSound("girls.slime.hurt");

    // Goblin
    public static final Supplier<SoundEvent> GOBLIN_LIVING = registerSound("girls.goblin.living");
    public static final Supplier<SoundEvent> GOBLIN_HURT = registerSound("girls.goblin.hurt");

    // Kobold
    public static final Supplier<SoundEvent> KOBOLD_LIVING = registerSound("girls.kobold.living");
    public static final Supplier<SoundEvent> KOBOLD_HURT = registerSound("girls.kobold.hurt");

    // Galath
    public static final Supplier<SoundEvent> GALATH_LIVING = registerSound("girls.galath.living");

    // Cat
    public static final Supplier<SoundEvent> CAT_LIVING = registerSound("girls.cat.living");

    // Items
    public static final Supplier<SoundEvent> WINCHESTER_SHOOT = registerSound("items.winchester.shoot");
    public static final Supplier<SoundEvent> WINCHESTER_RELOAD = registerSound("items.winchester.reload");

    private static Supplier<SoundEvent> registerSound(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(Main.MODID, name);
        return SOUNDS.register(name.replace('.', '_'),
                () -> SoundEvent.createVariableRangeEvent(id));
    }

    public static void register(IEventBus bus) {
        SOUNDS.register(bus);
    }
}
