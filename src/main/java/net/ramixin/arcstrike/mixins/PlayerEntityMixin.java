package net.ramixin.arcstrike.mixins;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.World;
import net.ramixin.arcstrike.util.ModExtraResources;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin extends LivingEntity {

    protected PlayerEntityMixin(EntityType<? extends LivingEntity> entityType, World world) {
        super(entityType, world);
    }

    @Inject(method = "getProjectileType", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;isEmpty()Z"), cancellable = true)
    private void cancelLoadingDaggerIfCrossbowIsNotEnchanted(ItemStack stack, CallbackInfoReturnable<ItemStack> cir, @Local(index = 3) ItemStack loadedStack) {
        if (!loadedStack.isIn(ModExtraResources.DAGGERS)) return;
        if (!stack.hasEnchantments()) { cir.setReturnValue(ItemStack.EMPTY); return; }
        ItemEnchantmentsComponent enchantments = stack.getEnchantments();
        if (enchantments.getLevel(getWorld().getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(ModExtraResources.BLADE_BOLT)) < 1) { cir.setReturnValue(ItemStack.EMPTY); }
    }
}
