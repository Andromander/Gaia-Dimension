package androsa.gaiadimension.registry.values;

import androsa.gaiadimension.GaiaDimensionMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.*;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.timeline.Timeline;

public class GaiaTags {

    private static final String ID = GaiaDimensionMod.MODID;

    private static TagKey<Item> tagItem(String name) {
        return ItemTags.create(Identifier.fromNamespaceAndPath(ID, name));
    }

    private static TagKey<Item> tagItemCommon(String name) {
        return ItemTags.create(Identifier.fromNamespaceAndPath("c", name));
    }

    private static TagKey<Block> tagBlock(String name) {
        return BlockTags.create(Identifier.fromNamespaceAndPath(ID, name));
    }

    private static TagKey<Block> tagBlockCommon(String name) {
        return BlockTags.create(Identifier.fromNamespaceAndPath("c", name));
    }

    private static BlockItemTagId tagBlockItem(TagKey<Block> blockTag, TagKey<Item> itemTag) {
        return new BlockItemTagId(blockTag, itemTag);
    }

    private static TagKey<Fluid> tagFluid(String name) {
        return FluidTags.create(Identifier.fromNamespaceAndPath(ID, name));
    }

    private static TagKey<Biome> tagStructure(String name) {
        return tagBiome("has_structure/" + name);
    }

    private static TagKey<Biome> tagBiome(String name) {
        return TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(ID, name));
    }

    private static TagKey<EntityType<?>> tagEntity(String name) {
        return TagKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(GaiaDimensionMod.MODID, name));
    }

    private static TagKey<DamageType> tagDamage(String name) {
        return TagKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath("c", name));
    }

    private static TagKey<Timeline> tagTimeline(String name) {
        return TagKey.create(Registries.TIMELINE, Identifier.fromNamespaceAndPath(GaiaDimensionMod.MODID, name));
    }

    public static class Items {
        public static final TagKey<Item> ORES_SUGILITE = tagItemCommon("ore/sugilite");
        public static final TagKey<Item> ORES_HEMATITE = tagItemCommon("ore/hematite");
        public static final TagKey<Item> ORES_CINNABAR = tagItemCommon("ore/cinnabar");
        public static final TagKey<Item> ORES_LABRADORITE = tagItemCommon("ore/labradorite");
        public static final TagKey<Item> ORES_MOONSTONE = tagItemCommon("ore/moonstone");
        public static final TagKey<Item> ORES_RED_OPAL = tagItemCommon("ore/red_opal");
        public static final TagKey<Item> ORES_BLUE_OPAL = tagItemCommon("ore/blue_opal");
        public static final TagKey<Item> ORES_GREEN_OPAL = tagItemCommon("ore/green_opal");
        public static final TagKey<Item> ORES_WHITE_OPAL = tagItemCommon("ore/white_opal");
        public static final TagKey<Item> ORES_PYRITE = tagItemCommon("ore/pyrite");
        public static final TagKey<Item> ORES_OPALITE = tagItemCommon("ore/opalite");
        public static final TagKey<Item> ORES_CELESTINE = tagItemCommon("ore/celestine");
        public static final TagKey<Item> STORAGE_BLOCKS_SCAYNYX = tagItemCommon("storage_blocks/scaynyx");
        public static final TagKey<Item> STORAGE_BLOCKS_VUSTRYX = tagItemCommon("storage_blocks/vustryx");
        public static final TagKey<Item> STORAGE_BLOCKS_SUGILITE = tagItemCommon("storage_blocks/sugilite");
        public static final TagKey<Item> STORAGE_BLOCKS_HEMATITE = tagItemCommon("storage_blocks/hematite");
        public static final TagKey<Item> STORAGE_BLOCKS_CINNABAR = tagItemCommon("storage_blocks/cinnabar");
        public static final TagKey<Item> STORAGE_BLOCKS_LABRADORITE = tagItemCommon("storage_blocks/labradorite");
        public static final TagKey<Item> STORAGE_BLOCKS_MOONSTONE = tagItemCommon("storage_blocks/moonstone");
        public static final TagKey<Item> STORAGE_BLOCKS_RED_OPAL = tagItemCommon("storage_blocks/red_opal");
        public static final TagKey<Item> STORAGE_BLOCKS_BLUE_OPAL = tagItemCommon("storage_blocks/blue_opal");
        public static final TagKey<Item> STORAGE_BLOCKS_GREEN_OPAL = tagItemCommon("storage_blocks/green_opal");
        public static final TagKey<Item> STORAGE_BLOCKS_WHITE_OPAL = tagItemCommon("storage_blocks/white_opal");
        public static final TagKey<Item> STORAGE_BLOCKS_PYRITE = tagItemCommon("storage_blocks/pyrite");
        public static final TagKey<Item> STORAGE_BLOCKS_TEKTITE = tagItemCommon("storage_blocks/tektite");
        public static final TagKey<Item> STORAGE_BLOCKS_GOLDSTONE = tagItemCommon("storage_blocks/goldstone");
        public static final TagKey<Item> STORAGE_BLOCKS_AURA_CRYSTAL = tagItemCommon("storage_blocks/aura");
        public static final TagKey<Item> STORAGE_BLOCKS_BISMUTH = tagItemCommon("storage_blocks/bismuth");
        public static final TagKey<Item> STORAGE_BLOCKS_OPALITE = tagItemCommon("storage_blocks/opalite");
        public static final TagKey<Item> STORAGE_BLOCKS_STIBNITE = tagItemCommon("storage_blocks/stibnite");
        public static final TagKey<Item> STORAGE_BLOCKS_PROUSTITE = tagItemCommon("storage_blocks/proustite");
        public static final TagKey<Item> STORAGE_BLOCKS_EUCLASE = tagItemCommon("storage_blocks/euclase");
        public static final TagKey<Item> STORAGE_BLOCKS_ALBITE = tagItemCommon("storage_blocks/albite");
        public static final TagKey<Item> STORAGE_BLOCKS_CARNELIAN = tagItemCommon("storage_blocks/carnelian");
        public static final TagKey<Item> STORAGE_BLOCKS_BENITOITE = tagItemCommon("storage_blocks/benitoite");
        public static final TagKey<Item> STORAGE_BLOCKS_DIOPSIDE = tagItemCommon("storage_blocks/diopside");
        public static final TagKey<Item> STORAGE_BLOCKS_GOSHENITE = tagItemCommon("storage_blocks/goshenite");
        public static final TagKey<Item> STORAGE_BLOCKS_CELESTINE = tagItemCommon("storage_blocks/celestine");
        public static final TagKey<Item> STORAGE_BLOCKS_MAGNETITE = tagItemCommon("storage_blocks/magnetite");

        public static final TagKey<Item> DUSTS_FINE = tagItemCommon("dusts/fine");
        public static final TagKey<Item> DUSTS_GOLDSTONE = tagItemCommon("dusts/goldstone");
        public static final TagKey<Item> DUSTS_HOT = tagItemCommon("dusts/hot");
        public static final TagKey<Item> INGOTS_SCAYNYX = tagItemCommon("ingots/scaynyx");
        public static final TagKey<Item> RODS_AGATE = tagItemCommon("rods/agate");
        public static final TagKey<Item> GEMS_SUGILITE = tagItemCommon("gems/sugilite");
        public static final TagKey<Item> GEMS_HEMATITE = tagItemCommon("gems/hematite");
        public static final TagKey<Item> GEMS_CINNABAR = tagItemCommon("gems/cinnabar");
        public static final TagKey<Item> GEMS_LABRADORITE = tagItemCommon("gems/labradorite");
        public static final TagKey<Item> GEMS_MOONSTONE = tagItemCommon("gems/moonstone");
        public static final TagKey<Item> GEMS_RED_OPAL = tagItemCommon("gems/red_opal");
        public static final TagKey<Item> GEMS_BLUE_OPAL = tagItemCommon("gems/blue_opal");
        public static final TagKey<Item> GEMS_GREEN_OPAL = tagItemCommon("gems/green_opal");
        public static final TagKey<Item> GEMS_WHITE_OPAL = tagItemCommon("gems/white_opal");
        public static final TagKey<Item> GEMS_STIBNITE = tagItemCommon("gems/stibnite");
        public static final TagKey<Item> GEMS_PROUSTITE = tagItemCommon("gems/proustite");
        public static final TagKey<Item> GEMS_EUCLASE = tagItemCommon("gems/euclase");
        public static final TagKey<Item> GEMS_ALBITE = tagItemCommon("gems/albite");
        public static final TagKey<Item> GEMS_CARNELIAN = tagItemCommon("gems/carnelian");
        public static final TagKey<Item> GEMS_BENITOITE = tagItemCommon("gems/benitoite");
        public static final TagKey<Item> GEMS_DIOPSIDE = tagItemCommon("gems/diopside");
        public static final TagKey<Item> GEMS_GOSHENITE = tagItemCommon("gems/goshenite");
        public static final TagKey<Item> GEMS_PYRITE = tagItemCommon("gems/pyrite");
        public static final TagKey<Item> GEMS_TEKTITE = tagItemCommon("gems/tektite");
        public static final TagKey<Item> GEMS_GOLDSTONE = tagItemCommon("gems/goldstone");
        public static final TagKey<Item> GEMS_AURA = tagItemCommon("gems/aura");
        public static final TagKey<Item> GEMS_BISMUTH = tagItemCommon("gems/bismuth");
        public static final TagKey<Item> GEMS_OPALITE = tagItemCommon("gems/opalite");
        public static final TagKey<Item> GEMS_CELESTINE = tagItemCommon("gems/celestine");
        public static final TagKey<Item> GEMS_MAGNETITE = tagItemCommon("gems/magnetite");

        public static final TagKey<Item> SUGILITE_ARMOR_MATERIAL = tagItem("sugilite_armor_materials");
        public static final TagKey<Item> PROUSTITE_ARMOR_MATERIAL = tagItem("proustite_armor_materials");
        public static final TagKey<Item> ALBITE_ARMOR_MATERIAL = tagItem("albite_armor_materials");
        public static final TagKey<Item> CARNELIAN_ARMOR_MATERIAL = tagItem("carnelian_armor_materials");
        public static final TagKey<Item> DIOPSIDE_ARMOR_MATERIAL = tagItem("diopside_armor_materials");
        public static final TagKey<Item> GOSHENITE_ARMOR_MATERIAL = tagItem("goshenite_armor_materials");

        public static final TagKey<Item> AGATE_TOOL_MATERIAL = tagItem("agate_tool_materials");
        public static final TagKey<Item> SUGILITE_TOOL_MATERIAL = tagItem("sugilite_tool_materials");
        public static final TagKey<Item> STIBNITE_TOOL_MATERIAL = tagItem("stibnite_tool_materials");
        public static final TagKey<Item> EUCLASE_TOOL_MATERIAL = tagItem("euclase_tool_materials");
        public static final TagKey<Item> CARNELIAN_TOOL_MATERIAL = tagItem("carnelian_tool_materials");
        public static final TagKey<Item> BENITOITE_TOOL_MATERIAL = tagItem("benitoite_tool_materials");
        public static final TagKey<Item> GOSHENITE_TOOL_MATERIAL = tagItem("goshenite_tool_materials");

        public static final TagKey<Item> UNOBTAINIUM = tagItem("unobtainium");

        public static final TagKey<Item> MOOKAITE = tagItem("mookaite");
        public static final TagKey<Item> TILES = tagItem("agate_tiles");
        public static final TagKey<Item> PINK_AGATE_LOGS = tagItem("pink_agate_logs");
        public static final TagKey<Item> BLUE_AGATE_LOGS = tagItem("blue_agate_logs");
        public static final TagKey<Item> GREEN_AGATE_LOGS = tagItem("green_agate_logs");
        public static final TagKey<Item> PURPLE_AGATE_LOGS = tagItem("purple_agate_logs");
        public static final TagKey<Item> FOSSILIZED_LOGS = tagItem("fossilized_logs");
        public static final TagKey<Item> CORRUPTED_LOGS = tagItem("corrupted_logs");
        public static final TagKey<Item> BURNT_LOGS = tagItem("burnt_logs");
        public static final TagKey<Item> BURNING_LOGS = tagItem("burning_logs");
        public static final TagKey<Item> AURA_LOGS = tagItem("aura_logs");
        public static final TagKey<Item> GOLDEN_LOGS = tagItem("golden_logs");
        public static final TagKey<Item> GAIA_BRICKS = tagItem("gaia_bricks");
        public static final TagKey<Item> AMETHYST_BRICKS = tagItem("amethyst_bricks");
        public static final TagKey<Item> COPAL_BRICKS = tagItem("copal_bricks");
        public static final TagKey<Item> JADE_BRICKS = tagItem("jade_bricks");
        public static final TagKey<Item> JET_BRICKS = tagItem("jet_bricks");
        public static final TagKey<Item> GEM_POUCH_ITEMS = tagItem("gem_pouch_items");
        public static final TagKey<Item> CRUDE_STORAGE_BLACKLIST = tagItem("crude_storage_blacklist");
        public static final TagKey<Item> MEGA_STORAGE_BLACKLIST = tagItem("mega_storage_blacklist");
    }

    public static class Blocks {
        public static final TagKey<Block> GAIA_STONE = tagBlock("base_stone_gaia");
        public static final TagKey<Block> VOLCANIC = tagBlock("base_stone_volcanic");
        public static final TagKey<Block> STATIC = tagBlock("base_stone_static");
        public static final TagKey<Block> PRIMAL = tagBlock("base_stone_primal");
        public static final TagKey<Block> MOOKAITE = tagBlock("mookaite");
        public static final TagKey<Block> GAIA_CARVER_REPLACEABLES = tagBlock("gaia_carver_replaceables");
        public static final TagKey<Block> GAIA_GRASS = tagBlock("gaia_grass");
        public static final TagKey<Block> GAIA_SOIL = tagBlock("gaia_soil");
        public static final TagKey<Block> TILES = tagBlock("agate_tiles");
        public static final TagKey<Block> PINK_AGATE_LOGS = tagBlock("pink_agate_logs");
        public static final TagKey<Block> BLUE_AGATE_LOGS = tagBlock("blue_agate_logs");
        public static final TagKey<Block> GREEN_AGATE_LOGS = tagBlock("green_agate_logs");
        public static final TagKey<Block> PURPLE_AGATE_LOGS = tagBlock("purple_agate_logs");
        public static final TagKey<Block> FOSSILIZED_LOGS = tagBlock("fossilized_logs");
        public static final TagKey<Block> CORRUPTED_LOGS = tagBlock("corrupted_logs");
        public static final TagKey<Block> BURNT_LOGS = tagBlock("burnt_logs");
        public static final TagKey<Block> BURNING_LOGS = tagBlock("burning_logs");
        public static final TagKey<Block> AURA_LOGS = tagBlock("aura_logs");
        public static final TagKey<Block> GOLDEN_LOGS = tagBlock("golden_logs");
        public static final TagKey<Block> GAIA_BRICKS = tagBlock("gaia_bricks");
        public static final TagKey<Block> AMETHYST_BRICKS = tagBlock("amethyst_bricks");
        public static final TagKey<Block> COPAL_BRICKS = tagBlock("copal_bricks");
        public static final TagKey<Block> JADE_BRICKS = tagBlock("jade_bricks");
        public static final TagKey<Block> JET_BRICKS = tagBlock("jet_bricks");

        public static final TagKey<Block> ORES_SUGILITE = tagBlockCommon("ore/sugilite");
        public static final TagKey<Block> ORES_HEMATITE = tagBlockCommon("ore/hematite");
        public static final TagKey<Block> ORES_CINNABAR = tagBlockCommon("ore/cinnabar");
        public static final TagKey<Block> ORES_LABRADORITE = tagBlockCommon("ore/labradorite");
        public static final TagKey<Block> ORES_MOONSTONE = tagBlockCommon("ore/moonstone");
        public static final TagKey<Block> ORES_RED_OPAL = tagBlockCommon("ore/red_opal");
        public static final TagKey<Block> ORES_BLUE_OPAL = tagBlockCommon("ore/blue_opal");
        public static final TagKey<Block> ORES_GREEN_OPAL = tagBlockCommon("ore/green_opal");
        public static final TagKey<Block> ORES_WHITE_OPAL = tagBlockCommon("ore/white_opal");
        public static final TagKey<Block> ORES_PYRITE = tagBlockCommon("ore/pyrite");
        public static final TagKey<Block> ORES_OPALITE = tagBlockCommon("ore/opalite");
        public static final TagKey<Block> ORES_CELESTINE = tagBlockCommon("ore/celestine");
        public static final TagKey<Block> STORAGE_BLOCKS_SCAYNYX = tagBlockCommon("storage_blocks/scaynyx");
        public static final TagKey<Block> STORAGE_BLOCKS_VUSTRYX = tagBlockCommon("storage_blocks/vustryx");
        public static final TagKey<Block> STORAGE_BLOCKS_SUGILITE = tagBlockCommon("storage_blocks/sugilite");
        public static final TagKey<Block> STORAGE_BLOCKS_HEMATITE = tagBlockCommon("storage_blocks/hematite");
        public static final TagKey<Block> STORAGE_BLOCKS_CINNABAR = tagBlockCommon("storage_blocks/cinnabar");
        public static final TagKey<Block> STORAGE_BLOCKS_LABRADORITE = tagBlockCommon("storage_blocks/labradorite");
        public static final TagKey<Block> STORAGE_BLOCKS_MOONSTONE = tagBlockCommon("storage_blocks/moonstone");
        public static final TagKey<Block> STORAGE_BLOCKS_RED_OPAL = tagBlockCommon("storage_blocks/red_opal");
        public static final TagKey<Block> STORAGE_BLOCKS_BLUE_OPAL = tagBlockCommon("storage_blocks/blue_opal");
        public static final TagKey<Block> STORAGE_BLOCKS_GREEN_OPAL = tagBlockCommon("storage_blocks/green_opal");
        public static final TagKey<Block> STORAGE_BLOCKS_WHITE_OPAL = tagBlockCommon("storage_blocks/white_opal");
        public static final TagKey<Block> STORAGE_BLOCKS_PYRITE = tagBlockCommon("storage_blocks/pyrite");
        public static final TagKey<Block> STORAGE_BLOCKS_TEKTITE = tagBlockCommon("storage_blocks/tektite");
        public static final TagKey<Block> STORAGE_BLOCKS_GOLDSTONE = tagBlockCommon("storage_blocks/goldstone");
        public static final TagKey<Block> STORAGE_BLOCKS_AURA_CRYSTAL = tagBlockCommon("storage_blocks/aura");
        public static final TagKey<Block> STORAGE_BLOCKS_BISMUTH = tagBlockCommon("storage_blocks/bismuth");
        public static final TagKey<Block> STORAGE_BLOCKS_OPALITE = tagBlockCommon("storage_blocks/opalite");
        public static final TagKey<Block> STORAGE_BLOCKS_STIBNITE = tagBlockCommon("storage_blocks/stibnite");
        public static final TagKey<Block> STORAGE_BLOCKS_PROUSTITE = tagBlockCommon("storage_blocks/proustite");
        public static final TagKey<Block> STORAGE_BLOCKS_EUCLASE = tagBlockCommon("storage_blocks/euclase");
        public static final TagKey<Block> STORAGE_BLOCKS_ALBITE = tagBlockCommon("storage_blocks/albite");
        public static final TagKey<Block> STORAGE_BLOCKS_CARNELIAN = tagBlockCommon("storage_blocks/carnelian");
        public static final TagKey<Block> STORAGE_BLOCKS_BENITOITE = tagBlockCommon("storage_blocks/benitoite");
        public static final TagKey<Block> STORAGE_BLOCKS_DIOPSIDE = tagBlockCommon("storage_blocks/diopside");
        public static final TagKey<Block> STORAGE_BLOCKS_GOSHENITE = tagBlockCommon("storage_blocks/goshenite");
        public static final TagKey<Block> STORAGE_BLOCKS_CELESTINE = tagBlockCommon("storage_blocks/celestine");
        public static final TagKey<Block> STORAGE_BLOCKS_MAGNETITE = tagBlockCommon("storage_blocks/magnetite");

        public static final TagKey<Block> GAIA_PLANTS = tagBlock("gaia_plants");
        public static final TagKey<Block> GUMMY_BLOB_PLACEABLE = tagBlock("gummy_glitter_blob_placeable");
        public static final TagKey<Block> CRYSTAL_FUNGI_SURFACE_PLACEABLE = tagBlock("crystal_fungi_surface_placeable");
        public static final TagKey<Block> HUGE_CRYSTAL_FUNGI_REPLACEABLES = tagBlock("huge_crystal_fungi_replaceables");

        public static final TagKey<Block> INCORRECT_FOR_AGATE = tagBlock("incorrect_for_agate_tool");
        public static final TagKey<Block> INCORRECT_FOR_SUGILITE = tagBlock("incorrect_for_sugilite_tool");
        public static final TagKey<Block> INCORRECT_FOR_STIBNITE = tagBlock("incorrect_for_stibnite_tool");
        public static final TagKey<Block> INCORRECT_FOR_EUCLASE = tagBlock("incorrect_for_euclase_tool");
        public static final TagKey<Block> INCORRECT_FOR_CARNELIAN = tagBlock("incorrect_for_carnelian_tool");
        public static final TagKey<Block> INCORRECT_FOR_BENITOITE = tagBlock("incorrect_for_benitoite_tool");
        public static final TagKey<Block> INCORRECT_FOR_GOSHENITE = tagBlock("incorrect_for_goshenite_tool");
        public static final TagKey<Block> INCORRECT_FOR_MALACHITE = tagBlock("incorrect_for_malachite_tool");
        public static final TagKey<Block> INCORRECT_FOR_TIGER_EYE = tagBlock("incorrect_for_tiger_eye_tool");
        public static final TagKey<Block> INCORRECT_FOR_SPINEL = tagBlock("incorrect_for_spinel_tool");
        public static final TagKey<Block> INCORRECT_FOR_ZIRCON = tagBlock("incorrect_for_zircon_tool");
        public static final TagKey<Block> INCORRECT_FOR_CORRUPT = tagBlock("incorrect_for_corrupt_tool");
        public static final TagKey<Block> INCORRECT_FOR_BIXBITE = tagBlock("incorrect_for_bixbite_tool");
        public static final TagKey<Block> INCORRECT_FOR_TSAVORITE = tagBlock("incorrect_for_tsavorite_tool");
        public static final TagKey<Block> INCORRECT_FOR_LARVIKITE = tagBlock("incorrect_for_larvikite_tool");
        public static final TagKey<Block> INCORRECT_FOR_CHAMPION = tagBlock("incorrect_for_champion_tool");
    }

    public static class BlockItems {
        public static final BlockItemTagId MOOKAITE = tagBlockItem(GaiaTags.Blocks.MOOKAITE, GaiaTags.Items.MOOKAITE);
        public static final BlockItemTagId TILES = tagBlockItem(GaiaTags.Blocks.TILES, GaiaTags.Items.TILES);
        public static final BlockItemTagId PINK_AGATE_LOGS = tagBlockItem(GaiaTags.Blocks.PINK_AGATE_LOGS, GaiaTags.Items.PINK_AGATE_LOGS);
        public static final BlockItemTagId BLUE_AGATE_LOGS = tagBlockItem(GaiaTags.Blocks.BLUE_AGATE_LOGS, GaiaTags.Items.BLUE_AGATE_LOGS);
        public static final BlockItemTagId GREEN_AGATE_LOGS = tagBlockItem(GaiaTags.Blocks.GREEN_AGATE_LOGS, GaiaTags.Items.GREEN_AGATE_LOGS);
        public static final BlockItemTagId PURPLE_AGATE_LOGS = tagBlockItem(GaiaTags.Blocks.PURPLE_AGATE_LOGS, GaiaTags.Items.PURPLE_AGATE_LOGS);
        public static final BlockItemTagId FOSSILIZED_LOGS = tagBlockItem(GaiaTags.Blocks.FOSSILIZED_LOGS, GaiaTags.Items.FOSSILIZED_LOGS);
        public static final BlockItemTagId CORRUPTED_LOGS = tagBlockItem(GaiaTags.Blocks.CORRUPTED_LOGS, GaiaTags.Items.CORRUPTED_LOGS);
        public static final BlockItemTagId BURNT_LOGS = tagBlockItem(GaiaTags.Blocks.BURNT_LOGS, GaiaTags.Items.BURNT_LOGS);
        public static final BlockItemTagId BURNING_LOGS = tagBlockItem(GaiaTags.Blocks.BURNING_LOGS, GaiaTags.Items.BURNING_LOGS);
        public static final BlockItemTagId AURA_LOGS = tagBlockItem(GaiaTags.Blocks.AURA_LOGS, GaiaTags.Items.AURA_LOGS);
        public static final BlockItemTagId GOLDEN_LOGS = tagBlockItem(GaiaTags.Blocks.GOLDEN_LOGS, GaiaTags.Items.GOLDEN_LOGS);
        public static final BlockItemTagId GAIA_BRICKS = tagBlockItem(GaiaTags.Blocks.GAIA_BRICKS, GaiaTags.Items.GAIA_BRICKS);
        public static final BlockItemTagId AMETHYST_BRICKS = tagBlockItem(GaiaTags.Blocks.AMETHYST_BRICKS, GaiaTags.Items.AMETHYST_BRICKS);
        public static final BlockItemTagId COPAL_BRICKS = tagBlockItem(GaiaTags.Blocks.COPAL_BRICKS, GaiaTags.Items.COPAL_BRICKS);
        public static final BlockItemTagId JADE_BRICKS = tagBlockItem(GaiaTags.Blocks.JADE_BRICKS, GaiaTags.Items.JADE_BRICKS);
        public static final BlockItemTagId JET_BRICKS = tagBlockItem(GaiaTags.Blocks.JET_BRICKS, GaiaTags.Items.JET_BRICKS);
        public static final BlockItemTagId ORES_SUGILITE = tagBlockItem(GaiaTags.Blocks.ORES_SUGILITE, GaiaTags.Items.ORES_SUGILITE);
        public static final BlockItemTagId ORES_HEMATITE = tagBlockItem(GaiaTags.Blocks.ORES_HEMATITE, GaiaTags.Items.ORES_HEMATITE);
        public static final BlockItemTagId ORES_CINNABAR = tagBlockItem(GaiaTags.Blocks.ORES_CINNABAR, GaiaTags.Items.ORES_CINNABAR);
        public static final BlockItemTagId ORES_LABRADORITE = tagBlockItem(GaiaTags.Blocks.ORES_LABRADORITE, GaiaTags.Items.ORES_LABRADORITE);
        public static final BlockItemTagId ORES_MOONSTONE = tagBlockItem(GaiaTags.Blocks.ORES_MOONSTONE, GaiaTags.Items.ORES_MOONSTONE);
        public static final BlockItemTagId ORES_RED_OPAL = tagBlockItem(GaiaTags.Blocks.ORES_RED_OPAL, GaiaTags.Items.ORES_RED_OPAL);
        public static final BlockItemTagId ORES_BLUE_OPAL = tagBlockItem(GaiaTags.Blocks.ORES_BLUE_OPAL, GaiaTags.Items.ORES_BLUE_OPAL);
        public static final BlockItemTagId ORES_GREEN_OPAL = tagBlockItem(GaiaTags.Blocks.ORES_GREEN_OPAL, GaiaTags.Items.ORES_GREEN_OPAL);
        public static final BlockItemTagId ORES_WHITE_OPAL = tagBlockItem(GaiaTags.Blocks.ORES_WHITE_OPAL, GaiaTags.Items.ORES_WHITE_OPAL);
        public static final BlockItemTagId ORES_PYRITE = tagBlockItem(GaiaTags.Blocks.ORES_PYRITE, GaiaTags.Items.ORES_PYRITE);
        public static final BlockItemTagId ORES_OPALITE = tagBlockItem(GaiaTags.Blocks.ORES_OPALITE, GaiaTags.Items.ORES_OPALITE);
        public static final BlockItemTagId ORES_CELESTINE = tagBlockItem(GaiaTags.Blocks.ORES_CELESTINE, GaiaTags.Items.ORES_CELESTINE);
        public static final BlockItemTagId STORAGE_BLOCKS_SCAYNYX = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_SCAYNYX, GaiaTags.Items.STORAGE_BLOCKS_SCAYNYX);
        public static final BlockItemTagId STORAGE_BLOCKS_VUSTRYX = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_VUSTRYX, GaiaTags.Items.STORAGE_BLOCKS_VUSTRYX);
        public static final BlockItemTagId STORAGE_BLOCKS_SUGILITE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_SUGILITE, GaiaTags.Items.STORAGE_BLOCKS_SUGILITE);
        public static final BlockItemTagId STORAGE_BLOCKS_HEMATITE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_HEMATITE, GaiaTags.Items.STORAGE_BLOCKS_HEMATITE);
        public static final BlockItemTagId STORAGE_BLOCKS_CINNABAR = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_CINNABAR, GaiaTags.Items.STORAGE_BLOCKS_CINNABAR);
        public static final BlockItemTagId STORAGE_BLOCKS_LABRADORITE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_LABRADORITE, GaiaTags.Items.STORAGE_BLOCKS_LABRADORITE);
        public static final BlockItemTagId STORAGE_BLOCKS_MOONSTONE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_MOONSTONE, GaiaTags.Items.STORAGE_BLOCKS_MOONSTONE);
        public static final BlockItemTagId STORAGE_BLOCKS_RED_OPAL = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_RED_OPAL, GaiaTags.Items.STORAGE_BLOCKS_RED_OPAL);
        public static final BlockItemTagId STORAGE_BLOCKS_BLUE_OPAL = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_BLUE_OPAL, GaiaTags.Items.STORAGE_BLOCKS_BLUE_OPAL);
        public static final BlockItemTagId STORAGE_BLOCKS_GREEN_OPAL = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_GREEN_OPAL, GaiaTags.Items.STORAGE_BLOCKS_GREEN_OPAL);
        public static final BlockItemTagId STORAGE_BLOCKS_WHITE_OPAL = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_WHITE_OPAL, GaiaTags.Items.STORAGE_BLOCKS_WHITE_OPAL);
        public static final BlockItemTagId STORAGE_BLOCKS_PYRITE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_PYRITE, GaiaTags.Items.STORAGE_BLOCKS_PYRITE);
        public static final BlockItemTagId STORAGE_BLOCKS_TEKTITE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_TEKTITE, GaiaTags.Items.STORAGE_BLOCKS_TEKTITE);
        public static final BlockItemTagId STORAGE_BLOCKS_GOLDSTONE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_GOLDSTONE, GaiaTags.Items.STORAGE_BLOCKS_GOLDSTONE);
        public static final BlockItemTagId STORAGE_BLOCKS_AURA_CRYSTAL = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_AURA_CRYSTAL, GaiaTags.Items.STORAGE_BLOCKS_AURA_CRYSTAL);
        public static final BlockItemTagId STORAGE_BLOCKS_BISMUTH = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_BISMUTH, GaiaTags.Items.STORAGE_BLOCKS_BISMUTH);
        public static final BlockItemTagId STORAGE_BLOCKS_OPALITE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_OPALITE, GaiaTags.Items.STORAGE_BLOCKS_OPALITE);
        public static final BlockItemTagId STORAGE_BLOCKS_STIBNITE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_STIBNITE, GaiaTags.Items.STORAGE_BLOCKS_STIBNITE);
        public static final BlockItemTagId STORAGE_BLOCKS_PROUSTITE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_PROUSTITE, GaiaTags.Items.STORAGE_BLOCKS_PROUSTITE);
        public static final BlockItemTagId STORAGE_BLOCKS_EUCLASE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_EUCLASE, GaiaTags.Items.STORAGE_BLOCKS_EUCLASE);
        public static final BlockItemTagId STORAGE_BLOCKS_ALBITE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_ALBITE, GaiaTags.Items.STORAGE_BLOCKS_ALBITE);
        public static final BlockItemTagId STORAGE_BLOCKS_CARNELIAN = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_CARNELIAN, GaiaTags.Items.STORAGE_BLOCKS_CARNELIAN);
        public static final BlockItemTagId STORAGE_BLOCKS_BENITOITE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_BENITOITE, GaiaTags.Items.STORAGE_BLOCKS_BENITOITE);
        public static final BlockItemTagId STORAGE_BLOCKS_DIOPSIDE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_DIOPSIDE, GaiaTags.Items.STORAGE_BLOCKS_DIOPSIDE);
        public static final BlockItemTagId STORAGE_BLOCKS_GOSHENITE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_GOSHENITE, GaiaTags.Items.STORAGE_BLOCKS_GOSHENITE);
        public static final BlockItemTagId STORAGE_BLOCKS_CELESTINE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_CELESTINE, GaiaTags.Items.STORAGE_BLOCKS_CELESTINE);
        public static final BlockItemTagId STORAGE_BLOCKS_MAGNETITE = tagBlockItem(GaiaTags.Blocks.STORAGE_BLOCKS_MAGNETITE, GaiaTags.Items.STORAGE_BLOCKS_MAGNETITE);
    }

    public static class Fluids {
        public static final TagKey<Fluid> MINERAL_WATER = tagFluid("mineral_water");
        public static final TagKey<Fluid> SUPERHOT_MAGMA = tagFluid("superhot_magma");
        public static final TagKey<Fluid> SWEET_MUCK = tagFluid("sweet_muck");
        public static final TagKey<Fluid> LIQUID_BISMUTH = tagFluid("liquid_bismuth");
        public static final TagKey<Fluid> LIQUID_AURA = tagFluid("liquid_aura");
    }

    public static class Biomes {
        public static final TagKey<Biome> HAS_MINI_TOWER = tagStructure("mini_tower");
        public static final TagKey<Biome> HAS_MALACHITE_WATCHTOWER = tagStructure("malachite_watchtower");
        public static final TagKey<Biome> PORTAL_BIOMES = tagBiome("portal_biomes");
        public static final TagKey<Biome> GAIA_BIOMES = tagBiome("is_gaia");
        public static final TagKey<Biome> AGATE_BIOMES = tagBiome("is_agate");
        public static final TagKey<Biome> GOLDEN_BIOMES = tagBiome("is_golden");
    }

    public static class Entities {
        public static final TagKey<EntityType<?>> GAIAN = tagEntity("gaian");
        public static final TagKey<EntityType<?>> CORRUPT = tagEntity("corrupt");
        public static final TagKey<EntityType<?>> CORRUPTION_IMMUNE = tagEntity("corruption_immune");
    }

    public static class Damage {
        public static final TagKey<DamageType> IS_ELECTRIC = tagDamage("is_electric");
    }

    public static class Timelines {
        public static final TagKey<Timeline> IN_GAIA = tagTimeline("in_gaia");
    }
}
