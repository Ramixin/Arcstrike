package net.ramixin.arcstrike.mixins;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.ramixin.arcstrike.DaggerEntity;
import net.ramixin.arcstrike.items.DaggerItem;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(CrossbowItem.class)
public class CrossbowItemMixin {

    @WrapMethod(method = "createArrowEntity")
    private ProjectileEntity shootDaggers(World world, LivingEntity shooter, ItemStack weaponStack, ItemStack projectileStack, boolean critical, Operation<ProjectileEntity> original) {
        if(projectileStack.getItem() instanceof DaggerItem) {

            int selectedSlot;
            if(shooter instanceof PlayerEntity player) {
                projectileStack.damage(2, player);
                selectedSlot = player.getInventory().selectedSlot;
            } else selectedSlot = -1;
            return new DaggerEntity(world, projectileStack, shooter, shooter.getX(), shooter.getEyeY() - (double) 0.15F, shooter.getZ(), selectedSlot);
        }
        return original.call(world, shooter, weaponStack, projectileStack, critical);
    }
}
