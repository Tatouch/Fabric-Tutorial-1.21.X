package com.tatriel.firstmod.item;

import com.tatriel.firstmod.FirstMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    // create item "pink garnet"
    public static final Item PINK_GARNET = registerItem("pink_garnet", new Item(new Item.Settings()));

    // helper functions for registry
    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(FirstMod.MOD_ID, name), item);
    };

    // registry functions
    public static void registerModItems() {
        FirstMod.LOGGER.info("Registering items for " + FirstMod.MOD_ID);

        // change item settings (add them to an ingredients group)
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
           entries.add(PINK_GARNET);
        });
    }
}
