package com.retzef.ultimate;

import java.util.Map;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.material.MapColor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UltimateRetzefMod implements ModInitializer {
    public static final String MOD_ID = "ultimate_retzef_mod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item RUBY = registerItem("ruby", new Item.Properties());
    public static final Item SAPPHIRE = registerItem("sapphire", new Item.Properties());
    public static final Item RETZEFIUM = registerItem("retzefium", new Item.Properties());

    private static final TagKey<Block> INCORRECT_FOR_RUBY_TOOL = TagKey.create(
            Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, "incorrect_for_ruby_tool"));

    private static final ToolMaterial RUBY_TOOL_MATERIAL = new ToolMaterial(
            INCORRECT_FOR_RUBY_TOOL, 1200, 7.0F, 2.0F, 18, ItemTags.REPAIRS_IRON_ARMOR);
    private static final ToolMaterial SAPPHIRE_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1750, 8.5F, 2.5F, 22, ItemTags.REPAIRS_DIAMOND_ARMOR);
    private static final ToolMaterial RETZEFIUM_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 12.0F, 3.0F, 25, ItemTags.REPAIRS_NETHERITE_ARMOR);

    public static final Item RUBY_PICKAXE = registerItem("ruby_pickaxe",
            new Item.Properties().pickaxe(RUBY_TOOL_MATERIAL, 1.0F, -2.8F));
    public static final Item SAPPHIRE_PICKAXE = registerItem("sapphire_pickaxe",
            new Item.Properties().pickaxe(SAPPHIRE_TOOL_MATERIAL, 1.0F, -2.8F));
    public static final Item RETZEFIUM_PICKAXE = registerItem("retzefium_pickaxe",
            new Item.Properties().pickaxe(RETZEFIUM_TOOL_MATERIAL, 1.0F, -2.8F));

    private static final ResourceKey<net.minecraft.world.item.equipment.EquipmentAsset> RUBY_EQUIPMENT =
            ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(MOD_ID, "ruby"));
    private static final ArmorMaterial RUBY_ARMOR = new ArmorMaterial(
            25, Map.of(ArmorType.BOOTS, 2, ArmorType.LEGGINGS, 5,
            ArmorType.CHESTPLATE, 6, ArmorType.HELMET, 2),
            12, SoundEvents.ARMOR_EQUIP_DIAMOND, 0.0F, 0.0F,
            ItemTags.REPAIRS_IRON_ARMOR, RUBY_EQUIPMENT
    );
    public static final Item RUBY_HELMET = registerItem("ruby_helmet",
            new Item.Properties().humanoidArmor(RUBY_ARMOR, ArmorType.HELMET));
    public static final Item RUBY_CHESTPLATE = registerItem("ruby_chestplate",
            new Item.Properties().humanoidArmor(RUBY_ARMOR, ArmorType.CHESTPLATE));
    public static final Item RUBY_LEGGINGS = registerItem("ruby_leggings",
            new Item.Properties().humanoidArmor(RUBY_ARMOR, ArmorType.LEGGINGS));
    public static final Item RUBY_BOOTS = registerItem("ruby_boots",
            new Item.Properties().humanoidArmor(RUBY_ARMOR, ArmorType.BOOTS));

    public static final Block RUBY_ORE = registerBlock("ruby_ore",
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 3.0F).requiresCorrectToolForDrops());
    public static final Block SAPPHIRE_ORE = registerBlock("sapphire_ore",
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.5F, 3.0F).requiresCorrectToolForDrops());
    public static final Block RETZEFIUM_ORE = registerBlock("retzefium_ore",
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(4.5F, 3.0F).requiresCorrectToolForDrops());

    public static final Block DEEPSLATE_RUBY_ORE = registerBlock("deepslate_ruby_ore",
            BlockBehaviour.Properties.of().mapColor(MapColor.DEEPSLATE).sound(SoundType.DEEPSLATE).strength(4.5F, 3.0F).requiresCorrectToolForDrops());
    public static final Block DEEPSLATE_SAPPHIRE_ORE = registerBlock("deepslate_sapphire_ore",
            BlockBehaviour.Properties.of().mapColor(MapColor.DEEPSLATE).sound(SoundType.DEEPSLATE).strength(5.0F, 3.0F).requiresCorrectToolForDrops());
    public static final Block DEEPSLATE_RETZEFIUM_ORE = registerBlock("deepslate_retzefium_ore",
            BlockBehaviour.Properties.of().mapColor(MapColor.DEEPSLATE).sound(SoundType.DEEPSLATE).strength(6.0F, 3.0F).requiresCorrectToolForDrops());

    public static final Block RUBY_BLOCK = registerBlock("ruby_block",
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(5.0F, 6.0F).requiresCorrectToolForDrops());
    public static final Block SAPPHIRE_BLOCK = registerBlock("sapphire_block",
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE).strength(5.0F, 6.0F).requiresCorrectToolForDrops());
    public static final Block RETZEFIUM_BLOCK = registerBlock("retzefium_block",
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(5.0F, 6.0F).requiresCorrectToolForDrops());

    private static Item registerItem(String name, Item.Properties properties) {
        Identifier id = Identifier.fromNamespaceAndPath(MOD_ID, name);
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);
        return Registry.register(BuiltInRegistries.ITEM, id, new Item(properties.setId(itemKey)));
    }

    private static Block registerBlock(String name, BlockBehaviour.Properties properties) {
        Identifier id = Identifier.fromNamespaceAndPath(MOD_ID, name);
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id);
        Block block = new Block(properties.setId(blockKey));
        Registry.register(BuiltInRegistries.BLOCK, id, block);
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);
        Item.Properties itemProperties = new Item.Properties().useBlockDescriptionPrefix().setId(itemKey);
        Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block, itemProperties));
        return block;
    }

    private static void addOreFeature(String name) {
        ResourceKey<PlacedFeature> key = ResourceKey.create(Registries.PLACED_FEATURE,
                Identifier.fromNamespaceAndPath(MOD_ID, name));
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES, key);
    }

    private static void registerCreativeInventory() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            entries.accept(new ItemStack(RUBY), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS).register(entries -> {
            entries.accept(new ItemStack(RUBY_ORE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE_ORE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM_ORE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(DEEPSLATE_RUBY_ORE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(DEEPSLATE_SAPPHIRE_ORE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(DEEPSLATE_RETZEFIUM_ORE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register(entries -> {
            entries.accept(new ItemStack(RUBY_BLOCK), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE_BLOCK), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM_BLOCK), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
            entries.accept(new ItemStack(RUBY_PICKAXE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE_PICKAXE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM_PICKAXE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.accept(new ItemStack(RUBY_HELMET), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RUBY_CHESTPLATE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RUBY_LEGGINGS), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RUBY_BOOTS), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        });
    }

    @Override
    public void onInitialize() {
        registerCreativeInventory();
        addOreFeature("ruby_ore");
        addOreFeature("sapphire_ore");
        addOreFeature("retzefium_ore");
        LOGGER.info("Ultimate Retzef Mod loaded with stone and deepslate gem ores.");
    }
}
