package com.tatriel.firstmod.item;

import com.tatriel.firstmod.FirstMod;
import com.tatriel.firstmod.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    // Item Group 1
    public static final ItemGroup PINK_GARNET_ITEMS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(FirstMod.MOD_ID, "pink_garnet_items"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.PINK_GARNET))
                    // Define translatable key, that we are going to define later in lang file
                    .displayName(Text.translatable("itemgroup.firstmod.pink_garnet_items"))
                    // add specific items to this item group
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.PINK_GARNET);
                        entries.add(ModItems.RAW_PINK_GARNET);

                        entries.add(ModBlocks.PINK_GARNET_BLOCK);
                        entries.add(ModBlocks.RAW_PINK_GARNET_BLOCK);

                        entries.add(ModBlocks.PINK_GARNET_ORE);
                        entries.add(ModBlocks.PINK_GARNET_DEEPSLATE_ORE);
                    })
                    .build());

    // Item Group 2
    public static final ItemGroup FIRST_MOD_ITEMS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(FirstMod.MOD_ID, "first_mod_items"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.PORK_HAM))
                    .displayName(Text.translatable("itemgroup.firstmod.first_mod_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.PORK_HAM);
                        entries.add(ModItems.GOLD_COIN);
                        entries.add(ModItems.DAGGER);
                        entries.add(ModItems.SUSPICIOUS_SUBSTANCE);

                        entries.add(ModBlocks.CONDENSED_DIRT);

                    })
                    .build());


    // called from main - logger
    public static void registerItemGroups(){
        FirstMod.LOGGER.info("Registering Item Groups for " + FirstMod.MOD_ID);


    }
}
