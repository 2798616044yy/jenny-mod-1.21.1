package com.trolmastercard.sexmod.item;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;

public class ItemNpcEditorWand extends Item {

    public ItemNpcEditorWand(Properties props) {
        super(props);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (context.getLevel().isClientSide) {
            return InteractionResult.SUCCESS;
        }

        BlockPos pos = context.getClickedPos();
        // NPC editor logic - would open GUI to configure nearby NPCs
        context.getPlayer().displayClientMessage(
                net.minecraft.network.chat.Component.literal("NPC Editor: Click an NPC to configure it."),
                true);

        return InteractionResult.SUCCESS;
    }
}
