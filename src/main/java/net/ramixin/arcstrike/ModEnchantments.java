package net.ramixin.arcstrike;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.effects.EnchantmentValueEffect;
import org.apache.commons.lang3.mutable.MutableFloat;

import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class ModEnchantments {

    public static final ResourceKey<Enchantment> VOLLEY = ResourceKey.create(Registries.ENCHANTMENT, Arcstrike.id("volley"));

    public static final Supplier<DataComponentType<EnchantmentValueEffect>> LOYALTY_VOLLEY_COOLDOWN = register("loyalty_volley_cooldown", (b) -> b.persistent(EnchantmentValueEffect.CODEC));

    private static <T> Supplier<DataComponentType<T>> register(String path, final UnaryOperator<DataComponentType.Builder<T>> builder) {
        return Arcstrike.medium().register(BuiltInRegistries.ENCHANTMENT_EFFECT_COMPONENT_TYPE, Arcstrike.id(path), () -> builder.apply(DataComponentType.builder()).build());
    }

    public static float getLoyaltyVolleyReloadTimeModifier(ItemStack dagger, LivingEntity holder) {
        MutableFloat modifier = new MutableFloat(1.25);
        EnchantmentHelper.runIterationOnItem(dagger, (enchantment, level) -> modifyCrossbowDaggerReloadTime(enchantment.value(), holder.getRandom(), level, modifier));
        return modifier.floatValue();
    }

    private static void modifyCrossbowDaggerReloadTime(Enchantment enchantment, RandomSource random, int enchantmentLevel, MutableFloat time) {
        enchantment.modifyUnfilteredValue(LOYALTY_VOLLEY_COOLDOWN.get(), random, enchantmentLevel, time);
    }

    public static void onInitialize() {

    }

}
