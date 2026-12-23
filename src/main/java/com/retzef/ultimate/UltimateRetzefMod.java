package com.retzef.ultimate;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UltimateRetzefMod implements ModInitializer {
    public static final String MOD_ID = "ultimate_retzef_mod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item RUBY = registerItem("ruby", new Item(new Item.Properties()));
    public static final Item SAPPHIRE = registerItem("sapphire", new Item(new Item.Properties()));
    public static final Item RETZEFIUM = registerItem("retzefium", new Item(new Item.Properties()));

    public static final Block RUBY_ORE = registerBlock("ruby_ore", new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 3.0F).requiresCorrectToolForDrops()));
    public static final Block SAPPHIRE_ORE = registerBlock("sapphire_ore", new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 3.0F).requiresCorrectToolForDrops()));
    public static final Block RETZEFIUM_ORE = registerBlock("retzefium_ore", new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.5F, 3.0F).requiresCorrectToolForDrops()));

    public static final Block RUBY_BLOCK = registerBlock("ruby_block", new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(5.0F, 6.0F).requiresCorrectToolForDrops()));
    public static final Block SAPPHIRE_BLOCK = registerBlock("sapphire_block", new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE).strength(5.0F, 6.0F).requiresCorrectToolForDrops()));
    public static final Block RETZEFIUM_BLOCK = registerBlock("retzefium_block", new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(5.0F, 6.0F).requiresCorrectToolForDrops()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(MOD_ID, name), item);
    }

    private static Block registerBlock(String name, Block block) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(MOD_ID, name);
        Registry.register(BuiltInRegistries.BLOCK, id, block);
        Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block, new Item.Properties()));
        return block;
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Ultimate Retzef Mod loaded: Ruby, Sapphire and Retzefium are ready!");
    }
}
