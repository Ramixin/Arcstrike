package net.ramixin.arcstrike.util;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.ramixin.arcstrike.Arcstrike;

public interface ModExtraResources {

    TagKey<Item> DAGGERS = TagKey.of(RegistryKeys.ITEM, Arcstrike.id("daggers"));

    RegistryKey<Enchantment> BLADE_BOLT = RegistryKey.of(RegistryKeys.ENCHANTMENT, Arcstrike.id("blade_bolt"));
    RegistryKey<Enchantment> VOLLEY = RegistryKey.of(RegistryKeys.ENCHANTMENT, Arcstrike.id("volley"));

    SoundEvent DAGGER_HIT_SOUND = register(Arcstrike.id("item.dagger.hit"));
    SoundEvent DAGGER_HIT_GROUND_SOUND = register(Arcstrike.id("item.dagger.hit_ground"));
    SoundEvent DAGGER_RETURN = register(Arcstrike.id("item.dagger.return"));


    private static SoundEvent register(Identifier id) {
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    static void onInitialize() {}
}
