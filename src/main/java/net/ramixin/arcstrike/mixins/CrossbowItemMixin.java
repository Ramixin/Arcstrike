package net.ramixin.arcstrike.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.ramixin.arcstrike.ModEnchantments;
import net.ramixin.arcstrike.dagger.DaggerProjectile;
import net.ramixin.arcstrike.items.ModItems;
import net.ramixin.arcstrike.items.components.ModDataComponents;
import net.ramixin.arcstrike.items.components.VolleyId;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Predicate;

@Mixin(CrossbowItem.class)
public class CrossbowItemMixin {

    @ModifyReturnValue(method = "getSupportedHeldProjectiles", at = @At("RETURN"))
    private Predicate<ItemStack> addDaggerToCorrectProjectileCheck(Predicate<ItemStack> original) {
        return original.or(stack -> stack.is(ModItems.DAGGER_TAG));
    }

    @WrapMethod(method = "createProjectile")
    private Projectile shootDaggerIfLoaded(Level level, LivingEntity shooter, ItemStack heldItem, ItemStack projectile, boolean isCrit, Operation<Projectile> original) {
        if(!projectile.is(ModItems.DAGGER_TAG)) return original.call(level, shooter, heldItem, projectile, isCrit);

        ItemStack projectileStack;
        if(!EnchantmentHelper.has(projectile, ModEnchantments.LOYALTY_VOLLEY_COOLDOWN.get()))
            projectileStack = projectile;
        else {
            VolleyId id = VolleyId.get(heldItem);
            ItemStack copy = projectile.copy();
            copy.set(ModDataComponents.VOLLEY_ID.get(), id);
            projectileStack = copy;
        }
        return new DaggerProjectile(shooter, level, projectileStack, heldItem);
    }

}
