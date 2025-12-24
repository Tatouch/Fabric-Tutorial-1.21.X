package com.tatriel.firstmod.block;

import com.tatriel.firstmod.FirstMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.ExperienceDroppingBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;

public class ModBlocks {
    // constructor
    private ModBlocks() {}

    // ---- Blocks ----
    // pink garnet block - Kaupenkoe
    public static final Block PINK_GARNET_BLOCK = registerModBlock(true,"pink_garnet_block",
            new Block(AbstractBlock.Settings.create().strength(4f)
                    .requiresTool()
                    .sounds(BlockSoundGroup.AMETHYST_BLOCK)));

    // raw pink garnet block - Kaupenjoe
    public static final Block RAW_PINK_GARNET_BLOCK = registerModBlock(true, "raw_pink_garnet_block",
            new Block(AbstractBlock.Settings.create().strength(3f)
                    .requiresTool()));

    // condensed dirt block - fabric docs
    public static final Block CONDENSED_DIRT = registerModBlock(true, "condensed_dirt",
            new Block(AbstractBlock.Settings.create().sounds(BlockSoundGroup.GRASS)));

    // pink garnet ore - Kaupenjoe
    public static final Block PINK_GARNET_ORE = registerModBlock(true, "pink_garnet_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(2, 5),
                    AbstractBlock.Settings.create().strength(3f).requiresTool()));

    // pink garnet deepslate ore - Kaupenjoe
    public static final Block PINK_GARNET_DEEPSLATE_ORE = registerModBlock(true, "pink_garnet_deepslate_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(3, 6),
                    AbstractBlock.Settings.create().strength(4f).requiresTool().sounds(BlockSoundGroup.DEEPSLATE)));


    // ---- HELPER METHODS BELOW ----
    // helper function for registering **block**
    private static Block registerModBlock(boolean shouldRegisterItem, String name, Block block){
        // sometimes, we don't want to register an item for the block
        // Eg: if it's a technical block like 'minecraft:air'
        if(shouldRegisterItem){
            // register block as item as well
            registerModBlockItem(name, block);
        }

        // register actual block
        return Registry.register(Registries.BLOCK, Identifier.of(FirstMod.MOD_ID, name), block);
    }

    // helper function for registering **an item for the block item**
    private static void registerModBlockItem(String name, Block block){
        Registry.register(Registries.ITEM, Identifier.of(FirstMod.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }
    // ----------

    // called from main - logger & ItemGroups modifier
    public static void registerBlocks() {
        FirstMod.LOGGER.info("Registering blocks for " + FirstMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries ->{
            entries.add(ModBlocks.PINK_GARNET_BLOCK); //.asItem() is automatically called
            entries.add(ModBlocks.RAW_PINK_GARNET_BLOCK);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries ->{
            entries.add(ModBlocks.CONDENSED_DIRT);
        });
    }
}
