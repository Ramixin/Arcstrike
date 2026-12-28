package net.ramixin.arcstrike;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.effects.EnchantmentValueEffect;
import org.apache.commons.lang3.mutable.MutableFloat;

import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class ModEnchantments {

    public static final Supplier<DataComponentType<Unit>> BARBED = register("barbed", b -> b.persistent(Unit.CODEC));
    public static final Supplier<DataComponentType<Unit>> VOLLEY_DAGGER = register("volley_dagger", b -> b.persistent(Unit.CODEC));
    public static final Supplier<DataComponentType<EnchantmentValueEffect>> VOLLEY_COOLDOWN = register("volley_cooldown", (b) -> b.persistent(EnchantmentValueEffect.CODEC));
    public static final Supplier<DataComponentType<EnchantmentValueEffect>> LOYALTY_VOLLEY_COOLDOWN = register("loyalty_volley_cooldown", (b) -> b.persistent(EnchantmentValueEffect.CODEC));

    private static <T> Supplier<DataComponentType<T>> register(String path, final UnaryOperator<DataComponentType.Builder<T>> builder) {
        return Arcstrike.medium().register(BuiltInRegistries.ENCHANTMENT_EFFECT_COMPONENT_TYPE, Arcstrike.id(path), () -> builder.apply(DataComponentType.builder()).build());
    }

    public static float getLoyaltyVolleyReloadTimeModifier(ItemStack dagger, LivingEntity holder) {
        MutableFloat modifier = new MutableFloat(1);
        EnchantmentHelper.runIterationOnItem(dagger, (enchantment, level) -> modifyLoyaltyDaggerReloadTime(enchantment.value(), holder.getRandom(), level, modifier));
        return modifier.floatValue();
    }

    public static float getVolleyReloadTimeModifier(ItemStack dagger, LivingEntity holder) {
        MutableFloat modifier = new MutableFloat(1);
        EnchantmentHelper.runIterationOnItem(dagger, (enchantment, level) -> modifyDaggerReloadTime(enchantment.value(), holder.getRandom(), level, modifier));
        return modifier.floatValue();
    }

    private static void modifyLoyaltyDaggerReloadTime(Enchantment enchantment, RandomSource random, int enchantmentLevel, MutableFloat time) {
        enchantment.modifyUnfilteredValue(LOYALTY_VOLLEY_COOLDOWN.get(), random, enchantmentLevel, time);
    }

    private static void modifyDaggerReloadTime(Enchantment enchantment, RandomSource random, int enchantmentLevel, MutableFloat time) {
        enchantment.modifyUnfilteredValue(VOLLEY_COOLDOWN.get(), random, enchantmentLevel, time);
    }

    public static void onInitialize() {

    }

}
