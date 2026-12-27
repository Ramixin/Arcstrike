package net.ramixin.arcstrike.fabric;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.ramixin.arcstrike.ModEntities;
import net.ramixin.arcstrike.dagger.DaggerModel;
import net.ramixin.arcstrike.items.ModItems;

public class Arcstrike implements ModInitializer {

    @Override
    public void onInitialize() {
        net.ramixin.arcstrike.Arcstrike.onInitialize(new FabricMedium());

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(output ->
            output.insertAfter(Items.NETHERITE_SWORD,
                    ModItems.WOODEN_DAGGER.get(),
                    ModItems.STONE_DAGGER.get(),
                    ModItems.IRON_DAGGER.get(),
                    ModItems.COPPER_DAGGER.get(),
                    ModItems.GOLDEN_DAGGER.get(),
                    ModItems.DIAMOND_DAGGER.get(),
                    ModItems.NETHERITE_DAGGER.get())
        );

        ModelLayerRegistry.registerModelLayer(ModEntities.DAGGER_MODEL, DaggerModel::createLayer);

    }
}
