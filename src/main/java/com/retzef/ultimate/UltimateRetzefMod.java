package com.retzef.ultimate;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.core.Registry;

public class UltimateRetzefMod implements ModInitializer {
    public static final String MOD_ID = "ultimate-retzef-mod";

    public static final Block RUBY_ORE = registerBlock("ruby_ore",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE)));
    public static final Block DEEPSLATE_RUBY_ORE = registerBlock("deepslate_ruby_ore",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_IRON_ORE)));
    public static final Block SAPPHIRE_ORE = registerBlock("sapphire_ore",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE)));
    public static final Block DEEPSLATE_SAPPHIRE_ORE = registerBlock("deepslate_sapphire_ore",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_IRON_ORE)));
    public static final Block RETZEFIUM_ORE = registerBlock("retzefium_ore",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_ORE)));
    public static final Block DEEPSLATE_RETZEFIUM_ORE = registerBlock("deepslate_retzefium_ore",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_DIAMOND_ORE)));

    public static final Block RUBY_BLOCK = registerBlock("ruby_block",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.EMERALD_BLOCK)));
    public static final Block SAPPHIRE_BLOCK = registerBlock("sapphire_block",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.EMERALD_BLOCK)));
    public static final Block RETZEFIUM_BLOCK = registerBlock("retzefium_block",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.EMERALD_BLOCK)));

    public static final Item RUBY = registerItem("ruby");
    public static final Item SAPPHIRE = registerItem("sapphire");
    public static final Item RETZEFIUM_INGOT = registerItem("retzefium_ingot");

    public static final ResourceKey<CreativeModeTab> ITEM_GROUP_KEY =
            ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(MOD_ID, "main"));

    private static Block registerBlock(String name, Block block) {
        Identifier id = Identifier.fromNamespaceAndPath(MOD_ID, name);
        Registry.register(BuiltInRegistries.BLOCK, id, block);
        Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block, new Item.Properties()));
        return block;
    }

    private static Item registerItem(String name) {
        return Registry.register(BuiltInRegistries.ITEM,
                Identifier.fromNamespaceAndPath(MOD_ID, name), new Item.Properties());
    }

    @Override
    public void onInitialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, ITEM_GROUP_KEY,
                FabricItemGroup.builder()
                        .title(Component.translatable("itemGroup.ultimate-retzef-mod.main"))
                        .icon(() -> new ItemStack(RETZEFIUM_INGOT))
                        .displayItems((parameters, output) -> {
                            output.accept(RUBY);
                            output.accept(SAPPHIRE);
                            output.accept(RETZEFIUM_INGOT);
                            output.accept(RUBY_ORE);
                            output.accept(DEEPSLATE_RUBY_ORE);
                            output.accept(SAPPHIRE_ORE);
                            output.accept(DEEPSLATE_SAPPHIRE_ORE);
                            output.accept(RETZEFIUM_ORE);
                        }).build());
    }
}
