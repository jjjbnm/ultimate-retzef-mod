package com.retzef.ultimate;

import net.fabricmc.api.ModInitializer;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UltimateRetzefMod implements ModInitializer {
    public static final String MOD_ID = "ultimate_retzef_mod";
    public static final Logger LOGGER = LoggerFactory.getLogger("Ultimate Retzef Mod");

    public static final Block RUBY_ORE = registerBlock("ruby_ore");
    public static final Block SAPPHIRE_ORE = registerBlock("sapphire_ore");
    public static final Block RETZEFIUM_ORE = registerBlock("retzefium_ore");

    public static final Block RUBY_BLOCK = registerBlock("ruby_block");
    public static final Block SAPPHIRE_BLOCK = registerBlock("sapphire_block");
    public static final Block RETZEFIUM_BLOCK = registerBlock("retzefium_block");

    private static Block registerBlock(String name) {
        Identifier id = Identifier.of(MOD_ID, name);
        Block block = new Block(Block.Settings.copy(Blocks.DIAMOND_ORE));
        Registry.register(Registries.BLOCK, id, block);
        Registry.register(Registries.ITEM, id, new BlockItem(block, new Item.Settings()));
        return block;
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Ultimate Retzef Mod initialized!");
    }
}
