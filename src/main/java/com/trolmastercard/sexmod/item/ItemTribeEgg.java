package com.trolmastercard.sexmod.item;

import com.trolmastercard.sexmod.init.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.EntityType;

public class ItemTribeEgg extends Item {

    public ItemTribeEgg(Properties props) {
        super(props);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (level.isClientSide) return InteractionResult.SUCCESS;

        BlockPos pos = context.getClickedPos().relative(context.getClickedFace());
        Player player = context.getPlayer();

        int choice = level.random.nextInt(6);
        EntityType<?> type = switch (choice) {
            case 0 -> ModEntities.JENNY.get();
            case 1 -> ModEntities.ELLIE.get();
            case 2 -> ModEntities.BIA.get();
            case 3 -> ModEntities.ALLIE.get();
            case 4 -> ModEntities.SLIME.get();
            default -> ModEntities.CAT_GIRL.get();
        };

        var entity = type.create(level);
        if (entity != null) {
            entity.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
            level.addFreshEntity(entity);
            if (player != null && !player.isCreative()) {
                context.getItemInHand().shrink(1);
            }
        }

        return InteractionResult.SUCCESS;
    }
}
