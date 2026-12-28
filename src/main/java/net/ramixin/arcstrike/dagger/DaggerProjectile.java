package net.ramixin.arcstrike.dagger;

import net.minecraft.core.UUIDUtil;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.ramixin.arcstrike.ModEnchantments;
import net.ramixin.arcstrike.ModEntities;
import net.ramixin.arcstrike.items.ModItems;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class DaggerProjectile extends AbstractArrow {


    private static final EntityDataAccessor<Integer> LOYALTY_LEVEL = SynchedEntityData.defineId(DaggerProjectile.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<ItemStack> DAGGER_STACK = SynchedEntityData.defineId(DaggerProjectile.class, EntityDataSerializers.ITEM_STACK);
    private boolean dealtDamage = false;
    private boolean loyaltyActive = false;
    private int entitiesPierced = 0;
    private List<UUID> entitiesHit = new ArrayList<>();

    public DaggerProjectile(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    public DaggerProjectile(LivingEntity shooter, Level level, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(ModEntities.DAGGER.get(), shooter, level, pickupItemStack, firedFromWeapon);
        this.entityData.set(DAGGER_STACK, pickupItemStack);
        if(level instanceof ServerLevel serverLevel)
            this.entityData.set(LOYALTY_LEVEL, EnchantmentHelper.getTridentReturnToOwnerAcceleration(serverLevel, pickupItemStack, this));
    }

    @Override
    public void tick() {
        if(inGroundTime > 4) dealtDamage = true;
        int loyalty = this.entityData.get(LOYALTY_LEVEL);
        Entity currentOwner = this.getOwner();
        if(loyalty > 0 && (dealtDamage || isNoPhysics()) && currentOwner != null) {
            boolean closEnough = this.position().distanceTo(currentOwner.getEyePosition()) < currentOwner.getBbWidth() + 1.0;
            if(closEnough && (!(currentOwner instanceof Player) || this.pickup == Pickup.CREATIVE_ONLY)) {
                this.discard();
                return;
            }
            this.setNoPhysics(true);
            Vec3 vec = currentOwner.getEyePosition().subtract(this.position());
            this.setPosRaw(this.getX(), this.getY() + vec.y * 0.015 * (double)loyalty, this.getZ());
            double accel = 0.05 * (double)loyalty;
            this.setDeltaMovement(this.getDeltaMovement().scale(0.95).add(vec.normalize().scale(accel)));
            this.loyaltyActive = true;
        }
        super.tick();
    }

    @Override
    protected void onHitEntity(@NonNull EntityHitResult hitResult) {
        if(dealtDamage) return;
        Entity entity = hitResult.getEntity();
        this.entitiesHit.add(entity.getUUID());
        Entity owner = this.getOwner();
        DamageSource source = this.damageSources().trident(this, owner == null ? this : owner);
        double damage = 1.5 * (owner instanceof Player player ? player.getAttributeValue(Attributes.ATTACK_DAMAGE) : 1);
        boolean wasHurt = entity.hurtOrSimulate(source, (float) damage);
        if(++entitiesPierced <= getPierceLevel()) return;
        if(!entity.projectileReceivesSideEffectsOnHit(wasHurt)) return;

        if(EnchantmentHelper.has(getDaggerStack(), ModEnchantments.BARBED.get()))
            stickInEntity(entity, hitResult.getLocation());
        else
            deflect(ProjectileDeflection.REVERSE, entity, this.owner, false, new Vec3(0.02, 0.2, 0.02));

    }

    private void stickInEntity(Entity entity, Vec3 hitPosition) {
        Vec3 velocity = this.getDeltaMovement();
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder entityData) {
        super.defineSynchedData(entityData.define(LOYALTY_LEVEL, 0).define(DAGGER_STACK, getDefaultPickupItem()));
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        output.putInt("loyalty_level", this.entityData.get(LOYALTY_LEVEL));
        output.putBoolean("dealt_damage", this.dealtDamage);
        output.store("entities_hit", UUIDUtil.CODEC.listOf(), this.entitiesHit);
        super.addAdditionalSaveData(output);
    }

    @Override
    protected void readAdditionalSaveData(@NonNull ValueInput input) {
        super.readAdditionalSaveData(input);
        this.entityData.set(LOYALTY_LEVEL, input.getIntOr("loyalty_level", 0));
        this.dealtDamage = input.getBooleanOr("dealt_damage", false);
        this.entitiesHit = input.read("entities_hit", UUIDUtil.CODEC.listOf()).orElse(new ArrayList<>());
        this.entityData.set(DAGGER_STACK, getPickupItem());
    }

    @Override
    protected @NonNull ItemStack getDefaultPickupItem() {
        return ModItems.IRON_DAGGER.get().getDefaultInstance();
    }

    public List<UUID> getEntitiesHit() {
        return this.entitiesHit;
    }

    public ItemStack getDaggerStack() {
        return this.entityData.get(DAGGER_STACK);
    }

    public boolean hasGlint() {
        return this.entityData.get(DAGGER_STACK).hasFoil();
    }

    public int getLoyaltyLevel() {
        return this.entityData.get(LOYALTY_LEVEL);
    }

    public boolean isLoyaltyActive() {
        return this.loyaltyActive;
    }
}
