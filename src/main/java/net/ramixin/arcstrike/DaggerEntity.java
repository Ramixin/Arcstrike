package net.ramixin.arcstrike;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.ramixin.arcstrike.items.DaggerItem;
import net.ramixin.arcstrike.items.ModItems;
import net.ramixin.arcstrike.util.ModDamageManager;
import net.ramixin.arcstrike.util.ModExtraResources;
import org.jetbrains.annotations.Nullable;


public class DaggerEntity extends PersistentProjectileEntity {

    public static final EntityType<DaggerEntity> DAGGER_ENTITY_TYPE = register(EntityType.Builder.create(DaggerEntity::new, SpawnGroup.MISC));

    private static final TrackedData<Byte> LOYALTY = DataTracker.registerData(DaggerEntity.class, TrackedDataHandlerRegistry.BYTE);
    private static final TrackedData<String> DAGGER_TYPE = DataTracker.registerData(DaggerEntity.class, TrackedDataHandlerRegistry.STRING);

    private boolean dealtDamage = false;
    private int returnTimer = 0;
    private boolean rewardReload = false;
    private final int selectedSlot;

    protected DaggerEntity(EntityType<? extends DaggerEntity> entityType, World world) {
        super(entityType, world);
        setStack(new ItemStack(ModItems.IRON_DAGGER));
        this.dataTracker.set(LOYALTY, getLoyalty(getItemStack()));
        this.selectedSlot = -1;
    }

    public DaggerEntity(World world, LivingEntity owner, ItemStack stack, int selectedSlot) {
        super(DaggerEntity.DAGGER_ENTITY_TYPE, owner, world, stack, null);
        if(!(stack.getItem() instanceof DaggerItem dagger)) throw new IllegalArgumentException("stack must be an instance of DaggerItem");
        this.dataTracker.set(DAGGER_TYPE, dagger.getType().asString());
        this.dataTracker.set(LOYALTY, getLoyalty(stack));
        this.selectedSlot = selectedSlot;
    }

    public DaggerEntity(World world, ItemStack stack, LivingEntity owner, double x, double y, double z, int selectedSlot) {
        this(world, owner, stack, selectedSlot);
        setPos(x, y, z);
    }

    private byte getLoyalty(ItemStack stack) {
        World var3 = this.getWorld();
        if (var3 instanceof ServerWorld serverWorld) {
            return (byte) MathHelper.clamp(EnchantmentHelper.getTridentReturnAcceleration(serverWorld, stack, this), 0, 127);
        } else {
            return 0;
        }
    }

    public int getSelectedSlot() {
        return selectedSlot;
    }

    @Override
    protected @Nullable EntityHitResult getEntityCollision(Vec3d currentPosition, Vec3d nextPosition) {
        return dealtDamage ? null : super.getEntityCollision(currentPosition, nextPosition);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(DAGGER_TYPE, "iron");
        builder.add(LOYALTY, (byte) 0);
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        nbt.putString("stack", getDaggerType());
        nbt.putByte("loyalty", getLoyalty(getItemStack()));
        super.writeCustomDataToNbt(nbt);
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        this.dataTracker.set(DAGGER_TYPE, nbt.getString("stack"));
        this.dataTracker.set(LOYALTY, nbt.getByte("loyalty"));
        super.readCustomDataFromNbt(nbt);
    }

    public String getDaggerType() {
        return this.dataTracker.get(DAGGER_TYPE);
    }

    @Override
    public boolean shouldRender(double cameraX, double cameraY, double cameraZ) {
        return true;
    }

    @Override
    protected SoundEvent getHitSound() {
        return ModExtraResources.DAGGER_HIT_GROUND_SOUND;
    }



    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        if(!dealtDamage) rewardReload = true;
        dealtDamage = true;
        Entity victim = entityHitResult.getEntity();
        Entity owner = this.getOwner();
        World world = this.getWorld();
        ItemStack stack = getItemStack();
        DamageSource damageSource = ModDamageManager.slice(world.getDamageSources(), this, (owner == null ? this : owner));
        if (world instanceof ServerWorld server && stack.getItem() instanceof DaggerItem dagger && victim instanceof LivingEntity livingVictim) {
            float damage = dagger.getMaterialAttackBonus() + ModItems.ATTACK_DAMAGE_OFFSET + 1f;
            float postDamage = EnchantmentHelper.getDamage(server, stack, livingVictim, damageSource, damage);
            livingVictim.damage(server, damageSource, postDamage);
            EnchantmentHelper.onTargetDamaged(server, livingVictim, damageSource, stack);
            if (owner instanceof LivingEntity livingOwner) {
                if(stack.postHit(livingVictim, livingOwner)) stack.postDamageEntity(livingVictim, livingOwner);
            }
        }
        this.deflect(ProjectileDeflection.SIMPLE, victim, this.getOwner(), false);
        this.setVelocity(this.getVelocity().multiply(0.02, 0.2, 0.02));
        this.playSound(ModExtraResources.DAGGER_HIT_SOUND, 1.0F, 1.0F);
    }

    @Override
    protected void age() {
        int i = this.dataTracker.get(LOYALTY);
        if (this.pickupType != PickupPermission.ALLOWED || i <= 0) {
            super.age();
        }
    }

    @Override
    public void onPlayerCollision(PlayerEntity player) {
        if (this.isOwner(player) || this.getOwner() == null) super.onPlayerCollision(player);
    }

    @Override
    protected ItemStack getDefaultItemStack() {
        return new ItemStack(ModItems.IRON_DAGGER);
    }

    public boolean earnedInstantReload() {
        return rewardReload;
    }

    private static <T extends Entity> EntityType<T> register(EntityType.Builder<T> type) {
        return register(RegistryKey.of(RegistryKeys.ENTITY_TYPE, Arcstrike.id("dagger")), type.dimensions(0.25f,0.25f).dropsNothing());
    }

    private static <T extends Entity> EntityType<T> register(RegistryKey<EntityType<?>> key, EntityType.Builder<T> type) {
        return Registry.register(Registries.ENTITY_TYPE, key, type.build(key));
    }

    private boolean isOwnerAlive() {
        Entity entity = this.getOwner();
        if (entity != null && entity.isAlive()) {
            return !(entity instanceof ServerPlayerEntity) || !entity.isSpectator();
        } else {
            return false;
        }
    }

    @Override
    public void tick() {
        if (this.inGroundTime > 4) this.dealtDamage = true;

        Entity entity = this.getOwner();
        int i = this.dataTracker.get(LOYALTY);
        if (i > 0 && (this.dealtDamage || this.isNoClip()) && entity != null) {
            if (!this.isOwnerAlive()) {
                World d = this.getWorld();
                if (d instanceof ServerWorld serverWorld) {
                    if (this.pickupType == PickupPermission.ALLOWED) {
                        this.dropStack(serverWorld, this.asItemStack(), 0.1F);
                    }
                }

                this.discard();
            } else {
                if (!(entity instanceof PlayerEntity) && this.getPos().distanceTo(entity.getEyePos()) < (double) entity.getWidth() + (double) 1.0F) {
                    this.discard();
                    return;
                }

                this.setNoClip(true);
                Vec3d vec3d = entity.getEyePos().subtract(this.getPos());
                this.setPos(this.getX(), this.getY() + vec3d.y * 0.015 * (double) i, this.getZ());
                double d = 0.05 * (double) i;
                this.setVelocity(this.getVelocity().multiply(0.95).add(vec3d.normalize().multiply(d)));
                if (this.returnTimer == 0) {
                    this.playSound(ModExtraResources.DAGGER_RETURN, 10.0F, 1.0F);
                }

                ++this.returnTimer;
            }
        }
        super.tick();
    }
}
