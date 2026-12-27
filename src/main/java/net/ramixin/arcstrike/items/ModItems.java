package net.ramixin.arcstrike.items;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.ramixin.arcstrike.Arcstrike;

import java.util.function.Function;
import java.util.function.Supplier;

public class ModItems {

    public interface Ids {
        ResourceKey<Item> WOODEN_DAGGER = id("wooden_dagger");
        ResourceKey<Item> STONE_DAGGER = id("stone_dagger");
        ResourceKey<Item> COPPER_DAGGER = id("copper_dagger");
        ResourceKey<Item> IRON_DAGGER = id("iron_dagger");
        ResourceKey<Item> GOLDEN_DAGGER = id("golden_dagger");
        ResourceKey<Item> DIAMOND_DAGGER = id("diamond_dagger");
        ResourceKey<Item> NETHERITE_DAGGER = id("netherite_dagger");
    }

    public static final Supplier<Item> WOODEN_DAGGER = register(Ids.WOODEN_DAGGER, DaggerItem::new, new Item.Properties().sword(ToolMaterial.WOOD, 1.0F, -1.2F));
    public static final Supplier<Item> STONE_DAGGER = register(Ids.STONE_DAGGER, DaggerItem::new, new Item.Properties().sword(ToolMaterial.STONE, 0.5F, -1.2F));
    public static final Supplier<Item> COPPER_DAGGER = register(Ids.COPPER_DAGGER, DaggerItem::new, new Item.Properties().sword(ToolMaterial.COPPER, 0.5F, -1.2F));
    public static final Supplier<Item> IRON_DAGGER = register(Ids.IRON_DAGGER, DaggerItem::new, new Item.Properties().sword(ToolMaterial.IRON, 0F, -1.2F));
    public static final Supplier<Item> GOLDEN_DAGGER = register(Ids.GOLDEN_DAGGER, DaggerItem::new, new Item.Properties().sword(ToolMaterial.GOLD, 1.0F, -1.2F));
    public static final Supplier<Item> DIAMOND_DAGGER = register(Ids.DIAMOND_DAGGER, DaggerItem::new, new Item.Properties().sword(ToolMaterial.DIAMOND, -0.5F, -1.2F));
    public static final Supplier<Item> NETHERITE_DAGGER = register(Ids.NETHERITE_DAGGER, DaggerItem::new, new Item.Properties().sword(ToolMaterial.NETHERITE, -1F, -1.2F));

    public static final TagKey<Item> DAGGER_TAG = TagKey.create(Registries.ITEM, Arcstrike.DAGGER_ID);

    public static void onInitialize() {}

    private static <T extends Item> Supplier<T> register(ResourceKey<Item> key, Function<Item.Properties, T> constructor, Item.Properties properties) {
        return Arcstrike.medium().register(BuiltInRegistries.ITEM, key.identifier(), () -> constructor.apply(properties.setId(key)));
    }

    private static ResourceKey<Item> id(String path) {
        return ResourceKey.create(Registries.ITEM, Arcstrike.id(path));
    }
}
