package com.trolmastercard.sexmod.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;

public class ItemWinchester extends Item {

    private static final int MAX_AMMO = 6;

    public ItemWinchester(Properties props) {
        super(props);
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.BOW;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        int ammo = getAmmo(stack);

        if (ammo > 0) {
            if (!level.isClientSide) {
                setAmmo(stack, ammo - 1);
                level.playSound(null, player.getX(), player.getY(), player.getZ(),
                        SoundEvents.GENERIC_EXPLODE,
                        SoundSource.PLAYERS, 0.5f, 1.0f);
            }
            player.getCooldowns().addCooldown(this, 20);
            return InteractionResultHolder.success(stack);
        } else {
            if (!level.isClientSide) {
                setAmmo(stack, MAX_AMMO);
                level.playSound(null, player.getX(), player.getY(), player.getZ(),
                        SoundEvents.IRON_TRAPDOOR_CLOSE,
                        SoundSource.PLAYERS, 0.5f, 2.0f);
            }
            player.getCooldowns().addCooldown(this, 30);
            return InteractionResultHolder.success(stack);
        }
    }

    public static int getAmmo(ItemStack stack) {
        CustomData data = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
        return data.copyTag().getInt("Ammo");
    }

    public static void setAmmo(ItemStack stack, int ammo) {
        CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        tag.putInt("Ammo", Math.max(0, Math.min(MAX_AMMO, ammo)));
        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
    }
}
