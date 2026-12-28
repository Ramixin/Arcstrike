package net.ramixin.arcstrike.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.ramixin.arcstrike.ModEnchantments;
import net.ramixin.arcstrike.dagger.DaggerProjectile;
import net.ramixin.arcstrike.items.DaggerItem;
import net.ramixin.arcstrike.items.components.ModDataComponents;
import net.ramixin.arcstrike.items.components.VolleyId;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;
import java.util.UUID;

@Mixin(AbstractArrow.class)
public class AbstractArrowMixin {

    @WrapOperation(method = "tryPickup", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Inventory;add(Lnet/minecraft/world/item/ItemStack;)Z"))
    private boolean applyVolleyIfDaggerHitEntities(Inventory instance, ItemStack itemStack, Operation<Boolean> original, @Local(argsOnly = true, name = "player") Player player) {
        block: {
            AbstractArrow self = (AbstractArrow) (Object) this;
            if(!(self instanceof DaggerProjectile dagger) || dagger.level().isClientSide()) break block;
            VolleyId volleyId = itemStack.get(ModDataComponents.VOLLEY_ID.get());
            if(volleyId == null) break block;
            List<UUID> entitiesHit = dagger.getEntitiesHit();
            if(entitiesHit.isEmpty()) break block;
            if(!EnchantmentHelper.has(itemStack, ModEnchantments.VOLLEY_DAGGER.get())) break block;

            float reloadModifier;
            if(dagger.isLoyaltyActive())
                reloadModifier = ModEnchantments.getLoyaltyVolleyReloadTimeModifier(itemStack, player);
            else
                reloadModifier = ModEnchantments.getVolleyReloadTimeModifier(itemStack, player);

            int cooldownTime = (int) (20 * 8 * reloadModifier);
            if(cooldownTime > 0) {
                DaggerItem.updateCooldownComponent(itemStack);
                player.getCooldowns().addCooldown(itemStack, cooldownTime);
                return original.call(instance, itemStack);
            } else if(DaggerItem.tryLoad(player.getInventory(), volleyId, itemStack))
                return true;
        }

        itemStack.remove(ModDataComponents.VOLLEY_ID.get());
        return original.call(instance, itemStack);
    }

}
