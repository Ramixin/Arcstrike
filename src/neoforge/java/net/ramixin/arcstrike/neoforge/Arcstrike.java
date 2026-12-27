package net.ramixin.arcstrike.neoforge;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.ramixin.arcstrike.ModEntities;
import net.ramixin.arcstrike.dagger.DaggerModel;
import net.ramixin.arcstrike.items.ModItems;

@Mod("arcstrike")
public class Arcstrike {

    public Arcstrike(IEventBus modBus) {
        net.ramixin.arcstrike.Arcstrike.onInitialize(new NeoForgeMedium(modBus));
        modBus.addListener(this::creativeTabEvent);
        modBus.addListener(this::daggerModelRegistrationEvent);
    }

    private void creativeTabEvent(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() != CreativeModeTabs.COMBAT) return;
        event.insertAfter(Items.NETHERITE_SWORD.getDefaultInstance(), ModItems.NETHERITE_DAGGER.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        event.insertAfter(Items.NETHERITE_SWORD.getDefaultInstance(), ModItems.DIAMOND_DAGGER.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        event.insertAfter(Items.NETHERITE_SWORD.getDefaultInstance(), ModItems.GOLDEN_DAGGER.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        event.insertAfter(Items.NETHERITE_SWORD.getDefaultInstance(), ModItems.IRON_DAGGER.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        event.insertAfter(Items.NETHERITE_SWORD.getDefaultInstance(), ModItems.COPPER_DAGGER.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        event.insertAfter(Items.NETHERITE_SWORD.getDefaultInstance(), ModItems.STONE_DAGGER.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        event.insertAfter(Items.NETHERITE_SWORD.getDefaultInstance(), ModItems.WOODEN_DAGGER.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
    }

    private void daggerModelRegistrationEvent(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModEntities.DAGGER_MODEL, DaggerModel::createLayer);
    }

}
