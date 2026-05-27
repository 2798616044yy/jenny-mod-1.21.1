package com.trolmastercard.sexmod.entity;

import com.trolmastercard.sexmod.Main;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.NeoForge;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.util.GeckoLibUtil;

public class EntityJenny extends TamableAnimal implements GeoEntity {

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    private static final EntityDataAccessor<Boolean> IS_SITTING =
            SynchedEntityData.defineId(EntityJenny.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> IS_FOLLOWING =
            SynchedEntityData.defineId(EntityJenny.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> OUTFIT_STATE =
            SynchedEntityData.defineId(EntityJenny.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> MOOD =
            SynchedEntityData.defineId(EntityJenny.class, EntityDataSerializers.INT);

    public int interactionCooldown = 0;
    public int animationTick = 0;
    private int sitTick = 0;

    public EntityJenny(EntityType<? extends TamableAnimal> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(2, new FollowOwnerGoal(this, 1.0, 10.0f, 2.0f));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0f));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 40.0)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FOLLOW_RANGE, 32.0)
                .add(Attributes.ATTACK_DAMAGE, 2.0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(IS_SITTING, false);
        builder.define(IS_FOLLOWING, true);
        builder.define(OUTFIT_STATE, 0);
        builder.define(MOOD, 0);
    }

    @Override
    public void tick() {
        super.tick();
        if (interactionCooldown > 0) interactionCooldown--;
        if (animationTick > 0) animationTick--;
        if (isSitting()) sitTick++;
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);

        if (this.isTame() && this.getOwnerUUID() != null && this.getOwnerUUID().equals(player.getUUID())) {
            if (interactionCooldown > 0) return InteractionResult.SUCCESS;

            if (held.isEmpty()) {
                if (player.isShiftKeyDown()) {
                    // Toggle sitting
                    setSitting(!isSitting());
                    return InteractionResult.SUCCESS;
                } else {
                    // Start interaction
                    interactionCooldown = 20;
                    return InteractionResult.SUCCESS;
                }
            }

            // Taming with specific items can go here
        }

        return super.mobInteract(player, hand);
    }

    public boolean isSitting() { return entityData.get(IS_SITTING); }
    public void setSitting(boolean sit) {
        entityData.set(IS_SITTING, sit);
        setOrderedToSit(sit);
    }
    public boolean isFollowing() { return entityData.get(IS_FOLLOWING); }
    public void setFollowing(boolean follow) { entityData.set(IS_FOLLOWING, follow); }
    public int getOutfitState() { return entityData.get(OUTFIT_STATE); }
    public void setOutfitState(int state) { entityData.set(OUTFIT_STATE, state); }
    public int getMood() { return entityData.get(MOOD); }
    public void setMood(int mood) { entityData.set(MOOD, mood); }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Sitting", isSitting());
        tag.putBoolean("Following", isFollowing());
        tag.putInt("Outfit", getOutfitState());
        tag.putInt("Mood", getMood());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setSitting(tag.getBoolean("Sitting"));
        setFollowing(tag.getBoolean("Following"));
        setOutfitState(tag.getInt("Outfit"));
        setMood(tag.getInt("Mood"));
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(Level level, AgeableMob otherParent) {
        return null;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "controller", 0, this::predicate));
    }

    private PlayState predicate(AnimationState<EntityJenny> state) {
        if (animationTick > 0) {
            state.getController().setAnimation(RawAnimation.begin().then("animation.interact", Animation.LoopType.PLAY_ONCE));
            return PlayState.CONTINUE;
        }
        if (isSitting()) {
            state.getController().setAnimation(RawAnimation.begin().then("animation.sit", Animation.LoopType.LOOP));
            return PlayState.CONTINUE;
        }
        if (state.isMoving()) {
            state.getController().setAnimation(RawAnimation.begin().then("animation.walk", Animation.LoopType.LOOP));
            return PlayState.CONTINUE;
        }
        state.getController().setAnimation(RawAnimation.begin().then("animation.idle", Animation.LoopType.LOOP));
        return PlayState.CONTINUE;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public double getTick(Object o) {
        return tickCount;
    }
}
