package com.trolmastercard.sexmod.init;

import com.trolmastercard.sexmod.Main;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(BuiltInRegistries.CREATIVE_MODE_TAB, Main.MODID);

    public static final Supplier<CreativeModeTab> FAPCRAFT_TAB = CREATIVE_TABS.register("fapcraft",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.sexmod"))
                    .icon(() -> new ItemStack(ModItems.WINCHESTER.get()))
                    .displayItems((params, output) -> {
                        ModItems.ITEMS.getEntries().forEach(item -> output.accept(item.get()));
                        ModBlocks.BLOCKS.getEntries().forEach(block -> output.accept(block.get()));
                    })
                    .build());

    public static void register(IEventBus bus) {
        CREATIVE_TABS.register(bus);
    }
}
