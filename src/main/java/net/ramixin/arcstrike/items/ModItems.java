package net.ramixin.arcstrike.items;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.ramixin.arcstrike.Arcstrike;

import java.util.function.Function;

public class ModItems {

    private static final float ATTACK_SPEED = -2F;
    public static final float ATTACK_DAMAGE_OFFSET = 0F;

    public static final DaggerItem DIAMOND_DAGGER = registerItem("diamond_dagger", settings -> new DaggerItem(DaggerItem.DaggerType.DIAMOND, ToolMaterial.DIAMOND, ATTACK_DAMAGE_OFFSET, ATTACK_SPEED, settings));
    public static final DaggerItem WOODEN_DAGGER = registerItem("wooden_dagger", settings -> new DaggerItem(DaggerItem.DaggerType.WOODEN, ToolMaterial.WOOD, ATTACK_DAMAGE_OFFSET, ATTACK_SPEED, settings));
    public static final DaggerItem STONE_DAGGER = registerItem("stone_dagger", settings -> new DaggerItem(DaggerItem.DaggerType.STONE, ToolMaterial.STONE, ATTACK_DAMAGE_OFFSET, ATTACK_SPEED, settings));
    public static final DaggerItem IRON_DAGGER = registerItem("iron_dagger", settings -> new DaggerItem(DaggerItem.DaggerType.IRON, ToolMaterial.IRON, ATTACK_DAMAGE_OFFSET, ATTACK_SPEED, settings));
    public static final DaggerItem GOLDEN_DAGGER = registerItem("golden_dagger", settings -> new DaggerItem(DaggerItem.DaggerType.GOLD, ToolMaterial.GOLD, ATTACK_DAMAGE_OFFSET, ATTACK_SPEED, settings));
    public static final DaggerItem NETHERITE_DAGGER = registerItem("netherite_dagger", settings -> new DaggerItem(DaggerItem.DaggerType.NETHERITE, ToolMaterial.NETHERITE, ATTACK_DAMAGE_OFFSET, ATTACK_SPEED, settings));


    private static <T extends Item> T registerItem(String name, Function<Item.Settings, T> itemSupplier) {
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, Arcstrike.id(name));
        T item = itemSupplier.apply(new Item.Settings().registryKey(key));
        Registry.register(Registries.ITEM, key, item);
        return item;
    }

    public static void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(
                fabricItemGroupEntries -> fabricItemGroupEntries.addAfter(
                        new ItemStack(Items.NETHERITE_AXE),
                        WOODEN_DAGGER,
                        STONE_DAGGER,
                        IRON_DAGGER,
                        GOLDEN_DAGGER,
                        DIAMOND_DAGGER,
                        NETHERITE_DAGGER
                ));

    }
}
