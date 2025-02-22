package net.ramixin.arcstrike;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.EnchantmentEvents;
import net.fabricmc.fabric.api.util.TriState;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.util.Identifier;
import net.ramixin.arcstrike.items.ModItems;
import net.ramixin.arcstrike.util.ModExtraResources;
import net.ramixin.mixson.debug.DebugMode;
import net.ramixin.mixson.inline.Mixson;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Arcstrike implements ModInitializer {

    public static final String MOD_ID = "arcstrike";

    public static final Logger LOGGER = LoggerFactory.getLogger("Arcstrike");

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Arcstrike (2/2)");
        ModExtraResources.onInitialize();
        ModItems.onInitialize();

        EnchantmentEvents.ALLOW_ENCHANTING.register((registryEntry, itemStack, enchantingContext) -> {
            if(registryEntry.matchesKey(Enchantments.LOYALTY) && itemStack.isIn(ModExtraResources.DAGGERS)) return TriState.TRUE;
            return TriState.DEFAULT;
        });

        Mixson.setDebugMode(DebugMode.EXPORT);
    }

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}
