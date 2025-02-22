package net.ramixin.arcstrike.mixins;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ChargedProjectilesComponent;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;
import net.ramixin.arcstrike.DaggerEntity;
import net.ramixin.arcstrike.util.ModExtraResources;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PersistentProjectileEntity.class)
public abstract class PersistentProjectileEntityMixin extends ProjectileEntity {

    @Shadow public PersistentProjectileEntity.PickupPermission pickupType;

    public PersistentProjectileEntityMixin(EntityType<? extends ProjectileEntity> entityType, World world) {
        super(entityType, world);
    }

    @Inject(method = "tryPickup", at = @At(value = "HEAD"), cancellable = true)
    private void instantReloadCrossbowIfRewarded(PlayerEntity player, CallbackInfoReturnable<Boolean> cir) {
        if(this.pickupType.ordinal() != 1) return;
        if(!((PersistentProjectileEntity)(Object)this instanceof DaggerEntity dagger)) return;
        ItemStack daggerStack = dagger.getItemStack();
        if(daggerStack.getMaxDamage() - daggerStack.getDamage() < 3) return;
        if(!dagger.earnedInstantReload()) return;
        if(!daggerStack.hasEnchantments()) return;
        ItemEnchantmentsComponent enchantments = daggerStack.getEnchantments();
        if(enchantments.getLevel(getWorld().getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(ModExtraResources.VOLLEY)) < 1) return;
        PlayerInventory inventory = player.getInventory();
        if(dagger.getSelectedSlot() != -1 && canFillCrossbowWithDagger(inventory, inventory.getStack(dagger.getSelectedSlot()), daggerStack)) {
            player.getWorld().playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.ITEM_CROSSBOW_LOADING_END, SoundCategory.PLAYERS, 1, 1);
            cir.setReturnValue(true);
            return;
        }
        if(canFillCrossbowWithDagger(inventory, inventory.offHand.getFirst(), daggerStack)) {
            cir.setReturnValue(true);
            player.getWorld().playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.ITEM_CROSSBOW_LOADING_END, SoundCategory.PLAYERS, 1, 1);
            return;
        }
        for (int i = 0; i < 27; i++) if(canFillCrossbowWithDagger(inventory, inventory.getStack(i), daggerStack)) {
            cir.setReturnValue(true);
            player.getWorld().playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.ITEM_CROSSBOW_LOADING_END, SoundCategory.PLAYERS, 1, 1);
            return;
        }
    }

    @Unique
    private static boolean canFillCrossbowWithDagger(PlayerInventory inventory, ItemStack stack, ItemStack daggerStack) {
        if(stack.getItem() != Items.CROSSBOW) return false;
        if(!stack.hasEnchantments()) return false;
        ItemEnchantmentsComponent enchantments = stack.getEnchantments();
        if (enchantments.getLevel(inventory.player.getWorld().getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(ModExtraResources.BLADE_BOLT)) < 1) return false;
        ChargedProjectilesComponent projectiles = stack.get(DataComponentTypes.CHARGED_PROJECTILES);
        if(projectiles != null && !projectiles.isEmpty()) return false;
        stack.set(DataComponentTypes.CHARGED_PROJECTILES, ChargedProjectilesComponent.of(daggerStack));
        return true;
    }

}
