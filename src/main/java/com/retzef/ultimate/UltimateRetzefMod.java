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
import net.minecraft.world.item.BundleItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.WallBlock;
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
    public static final Item RETZEF_POUCH = registerBundle("retzef_pouch");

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

    // Complete tool sets for the three existing materials.
    public static final Item RUBY_SWORD = registerItem("ruby_sword", new Item.Properties().sword(RUBY_TOOL_MATERIAL, 3.0F, -2.4F));
    public static final Item RUBY_AXE = registerItem("ruby_axe", new Item.Properties().axe(RUBY_TOOL_MATERIAL, 6.0F, -3.1F));
    public static final Item RUBY_SHOVEL = registerItem("ruby_shovel", new Item.Properties().shovel(RUBY_TOOL_MATERIAL, 1.5F, -3.0F));
    public static final Item RUBY_HOE = registerItem("ruby_hoe", new Item.Properties().hoe(RUBY_TOOL_MATERIAL, -2.0F, -1.0F));

    public static final Item SAPPHIRE_SWORD = registerItem("sapphire_sword", new Item.Properties().sword(SAPPHIRE_TOOL_MATERIAL, 3.0F, -2.4F));
    public static final Item SAPPHIRE_AXE = registerItem("sapphire_axe", new Item.Properties().axe(SAPPHIRE_TOOL_MATERIAL, 6.0F, -3.1F));
    public static final Item SAPPHIRE_SHOVEL = registerItem("sapphire_shovel", new Item.Properties().shovel(SAPPHIRE_TOOL_MATERIAL, 1.5F, -3.0F));
    public static final Item SAPPHIRE_HOE = registerItem("sapphire_hoe", new Item.Properties().hoe(SAPPHIRE_TOOL_MATERIAL, -2.0F, -1.0F));

    public static final Item RETZEFIUM_SWORD = registerItem("retzefium_sword", new Item.Properties().sword(RETZEFIUM_TOOL_MATERIAL, 3.0F, -2.4F));
    public static final Item RETZEFIUM_AXE = registerItem("retzefium_axe", new Item.Properties().axe(RETZEFIUM_TOOL_MATERIAL, 6.0F, -3.1F));
    public static final Item RETZEFIUM_SHOVEL = registerItem("retzefium_shovel", new Item.Properties().shovel(RETZEFIUM_TOOL_MATERIAL, 1.5F, -3.0F));
    public static final Item RETZEFIUM_HOE = registerItem("retzefium_hoe", new Item.Properties().hoe(RETZEFIUM_TOOL_MATERIAL, -2.0F, -1.0F));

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

    private static final ResourceKey<net.minecraft.world.item.equipment.EquipmentAsset> SAPPHIRE_EQUIPMENT =
            ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(MOD_ID, "sapphire"));
    private static final ArmorMaterial SAPPHIRE_ARMOR = new ArmorMaterial(
            30, Map.of(ArmorType.BOOTS, 2, ArmorType.LEGGINGS, 6,
            ArmorType.CHESTPLATE, 7, ArmorType.HELMET, 3),
            16, SoundEvents.ARMOR_EQUIP_DIAMOND, 0.0F, 0.0F,
            ItemTags.REPAIRS_DIAMOND_ARMOR, SAPPHIRE_EQUIPMENT);
    public static final Item SAPPHIRE_HELMET = registerItem("sapphire_helmet", new Item.Properties().humanoidArmor(SAPPHIRE_ARMOR, ArmorType.HELMET));
    public static final Item SAPPHIRE_CHESTPLATE = registerItem("sapphire_chestplate", new Item.Properties().humanoidArmor(SAPPHIRE_ARMOR, ArmorType.CHESTPLATE));
    public static final Item SAPPHIRE_LEGGINGS = registerItem("sapphire_leggings", new Item.Properties().humanoidArmor(SAPPHIRE_ARMOR, ArmorType.LEGGINGS));
    public static final Item SAPPHIRE_BOOTS = registerItem("sapphire_boots", new Item.Properties().humanoidArmor(SAPPHIRE_ARMOR, ArmorType.BOOTS));

    private static final ResourceKey<net.minecraft.world.item.equipment.EquipmentAsset> RETZEFIUM_EQUIPMENT =
            ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(MOD_ID, "retzefium"));
    private static final ArmorMaterial RETZEFIUM_ARMOR = new ArmorMaterial(
            36, Map.of(ArmorType.BOOTS, 3, ArmorType.LEGGINGS, 7,
            ArmorType.CHESTPLATE, 8, ArmorType.HELMET, 3),
            22, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.1F, 0.1F,
            ItemTags.REPAIRS_NETHERITE_ARMOR, RETZEFIUM_EQUIPMENT);
    public static final Item RETZEFIUM_HELMET = registerItem("retzefium_helmet", new Item.Properties().humanoidArmor(RETZEFIUM_ARMOR, ArmorType.HELMET));
    public static final Item RETZEFIUM_CHESTPLATE = registerItem("retzefium_chestplate", new Item.Properties().humanoidArmor(RETZEFIUM_ARMOR, ArmorType.CHESTPLATE));
    public static final Item RETZEFIUM_LEGGINGS = registerItem("retzefium_leggings", new Item.Properties().humanoidArmor(RETZEFIUM_ARMOR, ArmorType.LEGGINGS));
    public static final Item RETZEFIUM_BOOTS = registerItem("retzefium_boots", new Item.Properties().humanoidArmor(RETZEFIUM_ARMOR, ArmorType.BOOTS));

    public static final Block RUBY_ORE = registerBlock("ruby_ore",
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 3.0F).requiresCorrectToolForDrops());
    public static final Block SAPPHIRE_ORE = registerBlock("sapphire_ore",
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.5F, 3.0F).requiresCorrectToolForDrops());
    public static final Block RETZEFIUM_ORE = registerBlock("retzefium_ore",
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(4.5F, 3.0F).requiresCorrectToolForDrops());

    public static final Block RUBY_BLOCK = registerBlock("ruby_block",
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(5.0F, 6.0F).requiresCorrectToolForDrops());
    public static final Block SAPPHIRE_BLOCK = registerBlock("sapphire_block",
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE).strength(5.0F, 6.0F).requiresCorrectToolForDrops());
    public static final Block RETZEFIUM_BLOCK = registerBlock("retzefium_block",
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(5.0F, 6.0F).requiresCorrectToolForDrops());

    public static final Block RUBY_STAIRS = registerStairs("ruby_stairs", RUBY_BLOCK);
    public static final Block RUBY_SLAB = registerSlab("ruby_slab", RUBY_BLOCK);
    public static final Block RUBY_WALL = registerWall("ruby_wall", RUBY_BLOCK);
    public static final Block SAPPHIRE_STAIRS = registerStairs("sapphire_stairs", SAPPHIRE_BLOCK);
    public static final Block SAPPHIRE_SLAB = registerSlab("sapphire_slab", SAPPHIRE_BLOCK);
    public static final Block SAPPHIRE_WALL = registerWall("sapphire_wall", SAPPHIRE_BLOCK);
    public static final Block RETZEFIUM_STAIRS = registerStairs("retzefium_stairs", RETZEFIUM_BLOCK);
    public static final Block RETZEFIUM_SLAB = registerSlab("retzefium_slab", RETZEFIUM_BLOCK);
    public static final Block RETZEFIUM_WALL = registerWall("retzefium_wall", RETZEFIUM_BLOCK);

    private static Block copyDecorativeBlock(String name, Block base, int type) {
        Identifier id = Identifier.fromNamespaceAndPath(MOD_ID, name);
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id);
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.ofFullCopy(base).setId(blockKey);
        Block block = switch (type) {
            case 0 -> new StairBlock(base.defaultBlockState(), properties);
            case 1 -> new SlabBlock(properties);
            default -> new WallBlock(properties);
        };
        Registry.register(BuiltInRegistries.BLOCK, id, block);
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);
        Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block,
                new Item.Properties().useBlockDescriptionPrefix().setId(itemKey)));
        return block;
    }

    private static Block registerStairs(String name, Block base) { return copyDecorativeBlock(name, base, 0); }
    private static Block registerSlab(String name, Block base) { return copyDecorativeBlock(name, base, 1); }
    private static Block registerWall(String name, Block base) { return copyDecorativeBlock(name, base, 2); }

    private static Item registerBundle(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(MOD_ID, name);
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);
        return Registry.register(BuiltInRegistries.ITEM, id, new BundleItem(new Item.Properties().stacksTo(1).setId(itemKey)));
    }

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
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register(entries -> {
            entries.accept(new ItemStack(RUBY_BLOCK), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE_BLOCK), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM_BLOCK), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RUBY_STAIRS), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RUBY_SLAB), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RUBY_WALL), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE_STAIRS), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE_SLAB), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE_WALL), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM_STAIRS), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM_SLAB), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM_WALL), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
            entries.accept(new ItemStack(RETZEF_POUCH), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RUBY_PICKAXE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE_PICKAXE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM_PICKAXE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RUBY_SWORD), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RUBY_AXE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RUBY_SHOVEL), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RUBY_HOE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE_SWORD), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE_AXE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE_SHOVEL), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE_HOE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM_SWORD), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM_AXE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM_SHOVEL), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM_HOE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.accept(new ItemStack(RUBY_HELMET), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RUBY_CHESTPLATE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RUBY_LEGGINGS), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RUBY_BOOTS), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE_HELMET), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE_CHESTPLATE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE_LEGGINGS), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(SAPPHIRE_BOOTS), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM_HELMET), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM_CHESTPLATE), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM_LEGGINGS), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.accept(new ItemStack(RETZEFIUM_BOOTS), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        });
    }

    @Override
    public void onInitialize() {
        registerCreativeInventory();
        addOreFeature("ruby_ore");
        addOreFeature("sapphire_ore");
        addOreFeature("retzefium_ore");
        LOGGER.info("Ultimate Retzef Mod 1.1.0 loaded: ores, recipes, creative tabs, custom pickaxes and Ruby armor!");
    }
}
