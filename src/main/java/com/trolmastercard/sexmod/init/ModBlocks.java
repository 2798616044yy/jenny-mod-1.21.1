package com.trolmastercard.sexmod.init;

import com.trolmastercard.sexmod.Main;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(BuiltInRegistries.BLOCK, Main.MODID);

    public static final Supplier<Block> FIRE_NO_SPREAD = BLOCKS.register("fire_no_spread",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.FIRE)
                    .sound(SoundType.WOOL)
                    .strength(0.2f)
                    .lightLevel(state -> 15)));

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
