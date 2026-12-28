package net.ramixin.arcstrike.items;

import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.item.component.UseCooldown;
import net.ramixin.arcstrike.Arcstrike;
import net.ramixin.arcstrike.items.components.ModDataComponents;
import net.ramixin.arcstrike.items.components.VolleyId;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class DaggerItem extends Item {

    public DaggerItem(Properties properties) {
        super(properties);
    }

    @Override
    public void inventoryTick(@NonNull ItemStack itemStack, @NonNull ServerLevel level, @NonNull Entity owner, @Nullable EquipmentSlot slot) {
        super.inventoryTick(itemStack, level, owner, slot);
        if(!(owner instanceof ServerPlayer player)) return;
        VolleyId id = itemStack.get(ModDataComponents.VOLLEY_ID.get());
        if(id == null) return;
        if(player.getCooldowns().isOnCooldown(itemStack)) return;

        if(!tryLoad(player.getInventory(), id, itemStack))
            itemStack.remove(ModDataComponents.VOLLEY_ID.get());
    }

    public static boolean tryLoad(Inventory inventory, VolleyId id, ItemStack daggerStack) {
        for(ItemStack inventoryStack : inventory.getNonEquipmentItems()) {
            if(inventoryStack.get(ModDataComponents.VOLLEY_ID.get()) != id) continue;
            if(!(inventoryStack.getItem() instanceof CrossbowItem)) continue;
            ChargedProjectiles projectiles = inventoryStack.get(DataComponents.CHARGED_PROJECTILES);
            if(projectiles != null && !projectiles.isEmpty()) return false;
            ItemStack daggerCopy = daggerStack.copyAndClear();
            daggerCopy.remove(ModDataComponents.VOLLEY_ID.get());
            inventoryStack.set(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.ofNonEmpty(List.of(daggerCopy)));
            return true;
        }
        return false;
    }

    public static void updateCooldownComponent(ItemStack stack) {
        UseCooldown cooldown = stack.get(DataComponents.USE_COOLDOWN);
        if(cooldown != null) return;
        String group = UUID.randomUUID().toString().toLowerCase();
        stack.set(DataComponents.USE_COOLDOWN, new UseCooldown(1f, Optional.of(Arcstrike.id(group))));
    }
}
