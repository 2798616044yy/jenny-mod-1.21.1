package com.trolmastercard.sexmod.item;

import com.trolmastercard.sexmod.init.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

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

        // Spawn a random friendly NPC
        var entityTypes = new java.util.function.Supplier[]{
                ModEntities.JENNY, ModEntities.ELLIE, ModEntities.BIA,
                ModEntities.ALLIE, ModEntities.SLIME, ModEntities.CAT_GIRL
        };
        var chosen = entityTypes[level.random.nextInt(entityTypes.length)];
        var entity = chosen.get().create(level);

        if (entity != null) {
            entity.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
            level.addFreshEntity(entity);

            if (!player.isCreative()) {
                context.getItemInHand().shrink(1);
            }
        }

        return InteractionResult.SUCCESS;
    }
}
