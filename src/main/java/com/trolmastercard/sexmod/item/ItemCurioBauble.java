package com.trolmastercard.sexmod.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

/**
 * Curios-compatible bauble item. Replaces the old Baubles IBauble interface.
 * Supports all standard Curios slot types (ring, necklace, head, body, etc.)
 */
public class ItemCurioBauble extends Item implements ICurioItem {

    private final String modelId;

    public ItemCurioBauble(Properties props, String modelId) {
        super(props);
        this.modelId = modelId;
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        // Tick effect while equipped
    }

    @Override
    public void onEquip(SlotContext slotContext, ItemStack prevStack, ItemStack stack) {
        // Called when equipped
    }

    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
        // Called when unequipped
    }

    @Override
    public boolean canEquip(SlotContext slotContext, ItemStack stack) {
        return true;
    }

    @Override
    public boolean canUnequip(SlotContext slotContext, ItemStack stack) {
        return true;
    }

    public String getModelId() {
        return modelId;
    }
}
