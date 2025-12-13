package com.tatriel.firstmod.item;

import com.tatriel.firstmod.FirstMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {

    // constructor
    private ModItems() {}

    // ---- ITEMS ----
    public static final Item PINK_GARNET = registerItem("pink_garnet", new Item(
            new Item.Settings()
                    .rarity(Rarity.RARE))
    );
    public static final Item RAW_PINK_GARNET = registerItem("raw_pink_garnet", new Item(new Item.Settings()));
    public static final Item GOLD_COIN = registerItem("gold_coin", new Item(new Item.Settings()));
    public static final Item DAGGER = registerItem("dagger", new Item(
            new Item.Settings()
                    .maxDamage(10) // durability is 10, but it won't lose durability in-game, because it's just a plain item
                    .rarity(Rarity.UNCOMMON))
    );
    public static final Item PORK_HAM = registerItem("pork_ham", new Item(
            new Item.Settings()
                    .food(new FoodComponent.Builder()
                            .nutrition(4)
                            .saturationModifier(5.0f)
                            .alwaysEdible()
                            .build())
                    .maxCount(16)
    ));
    public static final Item SUSPICIOUS_SUBSTANCE = registerItem("suspicious_substance", new Item(new Item.Settings()));

    // ----------

    // helper functions for registry
    private static Item registerItem(String name, Item item) {
        // Registry.register(RegistriesType, ItemIdentifier, Item)
        return Registry.register(Registries.ITEM, Identifier.of(FirstMod.MOD_ID, name), item);
    };

    // called from main - logger & ItemGroup modifier
    public static void registerModItems() {
        FirstMod.LOGGER.info("Registering items for " + FirstMod.MOD_ID);

        // change item settings (add them to an ingredients group)
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
           entries.add(PINK_GARNET);
           entries.add(RAW_PINK_GARNET);
           entries.add(GOLD_COIN);
           entries.add(SUSPICIOUS_SUBSTANCE);
        });

        // add items to combat group
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(DAGGER);
        });

        // add items to food and drinks group
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
            entries.add(PORK_HAM);
        });
    }
}
