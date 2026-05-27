package com.trolmastercard.sexmod.init;

import com.trolmastercard.sexmod.Main;
import com.trolmastercard.sexmod.item.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(BuiltInRegistries.ITEM, Main.MODID);

    // Spawn eggs
    public static final Supplier<Item> JENNY_SPAWN_EGG = ITEMS.register("jenny_spawn_egg",
            () -> new Item(new Item.Properties()));
    public static final Supplier<Item> ELLIE_SPAWN_EGG = ITEMS.register("ellie_spawn_egg",
            () -> new Item(new Item.Properties()));
    public static final Supplier<Item> BIA_SPAWN_EGG = ITEMS.register("bia_spawn_egg",
            () -> new Item(new Item.Properties()));
    public static final Supplier<Item> ALLIE_SPAWN_EGG = ITEMS.register("allie_spawn_egg",
            () -> new Item(new Item.Properties()));

    // Weapons and tools
    public static final Supplier<Item> WINCHESTER = ITEMS.register("winchester",
            () -> new ItemWinchester(new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> DRAGON_STAFF = ITEMS.register("dragon_staff",
            () -> new ItemDragonStaff(new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> NPC_EDITOR_WAND = ITEMS.register("npc_editor_wand",
            () -> new ItemNpcEditorWand(new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> NPC_EDITOR_WAND_ACTIVE = ITEMS.register("npc_editor_wand_active",
            () -> new Item(new Item.Properties().stacksTo(1)));

    // Special items
    public static final Supplier<Item> KOBOLD_EGG = ITEMS.register("kobold_egg",
            () -> new ItemKoboldEgg(new Item.Properties().stacksTo(16)));
    public static final Supplier<Item> TRIBE_EGG = ITEMS.register("tribe_egg",
            () -> new ItemTribeEgg(new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> GALATH_COIN = ITEMS.register("galath_coin",
            () -> new ItemGalathCoin(new Item.Properties().stacksTo(64)));
    public static final Supplier<Item> ALLIES_LAMP = ITEMS.register("allies_lamp",
            () -> new ItemAlliesLamp(new Item.Properties().stacksTo(1)));

    // Bauble items (Curios integration)
    public static final Supplier<Item> CUSTOM_MODEL = ITEMS.register("custom_model",
            () -> new ItemCurioBauble(new Item.Properties().stacksTo(1), "custom_model"));

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
