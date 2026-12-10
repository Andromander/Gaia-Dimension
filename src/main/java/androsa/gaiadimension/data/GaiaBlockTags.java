package androsa.gaiadimension.data;

import androsa.gaiadimension.GaiaDimensionMod;
import androsa.gaiadimension.data.provider.GaiaBlockTagsProvider;
import androsa.gaiadimension.registry.registration.ModBlocks;
import androsa.gaiadimension.registry.values.GaiaTags;
import com.google.common.collect.ImmutableList;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BlockItemTagsProvider;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.concurrent.CompletableFuture;

public class GaiaBlockTags extends GaiaBlockTagsProvider {

    private static final ImmutableList<DeferredBlock<? extends Block>> BEACON_BASES = ImmutableList.of(
            ModBlocks.sugilite_block, ModBlocks.hematite_block, ModBlocks.cinnabar_block, ModBlocks.labradorite_block, ModBlocks.moonstone_block, ModBlocks.red_opal_block,
            ModBlocks.blue_opal_block, ModBlocks.green_opal_block,  ModBlocks.white_opal_block, ModBlocks.pyrite_block, ModBlocks.tektite_block, ModBlocks.goldstone_block,
            ModBlocks.aura_block, ModBlocks.bismuth_block, ModBlocks.stibnite_block, ModBlocks.proustite_block, ModBlocks.euclase_block, ModBlocks.albite_block,
            ModBlocks.carnelian_block, ModBlocks.benitoite_block, ModBlocks.diopside_block, ModBlocks.goshenite_block, ModBlocks.opalite_block, ModBlocks.celestine_block, ModBlocks.magnetite_block
    );
    private static final ImmutableList<DeferredBlock<? extends Block>> FLOWER_POTS = ImmutableList.of(
            ModBlocks.potted_thiscus, ModBlocks.potted_ouzium, ModBlocks.potted_agathum, ModBlocks.potted_varloom, ModBlocks.potted_corrupted_varloom, ModBlocks.potted_missingno_plant,
            ModBlocks.potted_spotted_kersei, ModBlocks.potted_thorny_wiltha, ModBlocks.potted_roofed_agaric, ModBlocks.potted_bulbous_hobina, ModBlocks.potted_stickly_cupsir,
            ModBlocks.potted_mystical_murgni, ModBlocks.potted_corrupted_gaia_eye, ModBlocks.potted_twinkling_gilsri, ModBlocks.potted_elder_imklia, ModBlocks.potted_gold_orb_tucher,
            ModBlocks.potted_missingno_fungus,ModBlocks.potted_pink_agate_sapling, ModBlocks.potted_blue_agate_sapling, ModBlocks.potted_green_agate_sapling, ModBlocks.potted_purple_agate_sapling,
            ModBlocks.potted_fossilized_sapling, ModBlocks.potted_corrupted_sapling, ModBlocks.potted_burnt_sapling, ModBlocks.potted_fire_agate_sapling, ModBlocks.potted_aura_sapling,
            ModBlocks.potted_golden_sapling
    );
    private static final ImmutableList<DeferredBlock<? extends Block>> GUARDED_BY_PIGLINS = ImmutableList.of(
            ModBlocks.crude_storage_crate, ModBlocks.mega_storage_crate
    );
    private static final ImmutableList<DeferredBlock<? extends Block>> IMPERMEABLE = ImmutableList.of(
            ModBlocks.foggy_glass, ModBlocks.cloudy_glass, ModBlocks.frail_glitter_block
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> GRASS_BLOCKS = ImmutableList.of(
            ModBlocks.glitter_grass, ModBlocks.corrupted_grass, ModBlocks.murky_grass, ModBlocks.soft_grass, ModBlocks.gilded_grass
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> DIRT_BLOCKS = ImmutableList.of(
            ModBlocks.heavy_soil, ModBlocks.corrupted_soil, ModBlocks.boggy_soil, ModBlocks.light_soil, ModBlocks.aurum_soil
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> LEAVES = ImmutableList.of(
            ModBlocks.pink_agate_leaves, ModBlocks.blue_agate_leaves, ModBlocks.green_agate_leaves, ModBlocks.purple_agate_leaves, ModBlocks.fossilized_leaves,
            ModBlocks.corrupted_leaves, ModBlocks.burnt_leaves, ModBlocks.fire_agate_leaves, ModBlocks.aura_leaves, ModBlocks.golden_leaves
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> PINK_AGATE_LOGS = ImmutableList.of(
            ModBlocks.pink_agate_log, ModBlocks.stripped_pink_agate_log, ModBlocks.pink_agate_wood, ModBlocks.stripped_pink_agate_wood
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> BLUE_AGATE_LOGS = ImmutableList.of(
            ModBlocks.blue_agate_log, ModBlocks.stripped_blue_agate_log, ModBlocks.blue_agate_wood, ModBlocks.stripped_blue_agate_wood
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> GREEN_AGATE_LOGS = ImmutableList.of(
            ModBlocks.green_agate_log, ModBlocks.stripped_green_agate_log, ModBlocks.green_agate_wood, ModBlocks.stripped_green_agate_wood
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> PURPLE_AGATE_LOGS = ImmutableList.of(
            ModBlocks.purple_agate_log, ModBlocks.stripped_purple_agate_log, ModBlocks.purple_agate_wood, ModBlocks.stripped_purple_agate_wood
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> FOSSILIZED_LOGS = ImmutableList.of(
            ModBlocks.fossilized_log, ModBlocks.stripped_fossilized_log, ModBlocks.fossilized_wood, ModBlocks.stripped_fossilized_wood
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> CORRUPTED_LOGS = ImmutableList.of(
            ModBlocks.corrupted_log, ModBlocks.stripped_corrupted_log, ModBlocks.corrupted_wood, ModBlocks.stripped_corrupted_wood
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> BURNT_LOGS = ImmutableList.of(
            ModBlocks.burnt_log, ModBlocks.stripped_burnt_log, ModBlocks.burnt_wood, ModBlocks.stripped_burnt_wood
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> BURNING_LOGS = ImmutableList.of(
            ModBlocks.fire_agate_log, ModBlocks.stripped_fire_agate_log, ModBlocks.fire_agate_wood, ModBlocks.stripped_fire_agate_wood
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> AURA_LOGS = ImmutableList.of(
            ModBlocks.aura_log, ModBlocks.stripped_aura_log, ModBlocks.aura_wood, ModBlocks.stripped_aura_wood
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> GOLDEN_LOGS = ImmutableList.of(
            ModBlocks.golden_log, ModBlocks.stripped_golden_log, ModBlocks.golden_wood, ModBlocks.stripped_golden_wood
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> TILES = ImmutableList.of(
            ModBlocks.pink_agate_tiles, ModBlocks.blue_agate_tiles, ModBlocks.green_agate_tiles, ModBlocks.purple_agate_tiles, ModBlocks.fossilized_tiles,
            ModBlocks.corrupted_tiles, ModBlocks.burnt_tiles, ModBlocks.fire_agate_tiles, ModBlocks.aura_tiles, ModBlocks.golden_tiles
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> SAPLINGS = ImmutableList.of(
            ModBlocks.pink_agate_sapling, ModBlocks.blue_agate_sapling, ModBlocks.green_agate_sapling, ModBlocks.purple_agate_sapling,
            ModBlocks.fossilized_sapling, ModBlocks.corrupted_sapling, ModBlocks.burnt_sapling, ModBlocks.fire_agate_sapling, ModBlocks.aura_sapling, ModBlocks.golden_sapling
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> SLABS = ImmutableList.of(
            ModBlocks.pink_agate_tile_slab, ModBlocks.blue_agate_tile_slab, ModBlocks.green_agate_tile_slab, ModBlocks.purple_agate_tile_slab, ModBlocks.fossilized_tile_slab,
            ModBlocks.corrupted_tile_slab, ModBlocks.burnt_tile_slab, ModBlocks.fire_agate_tile_slab, ModBlocks.aura_tile_slab, ModBlocks.golden_tile_slab, ModBlocks.jade_brick_slab,
            ModBlocks.cracked_jade_brick_slab, ModBlocks.crusted_jade_brick_slab, ModBlocks.copal_brick_slab, ModBlocks.cracked_copal_brick_slab,ModBlocks.crusted_copal_brick_slab,
            ModBlocks.jet_brick_slab, ModBlocks.cracked_jet_brick_slab, ModBlocks.crusted_jet_brick_slab, ModBlocks.amethyst_brick_slab,  ModBlocks.cracked_amethyst_brick_slab,
            ModBlocks.crusted_amethyst_brick_slab, ModBlocks.malachite_brick_slab, ModBlocks.malachite_cracked_brick_slab, ModBlocks.malachite_crusted_brick_slab, ModBlocks.malachite_tile_slab
    );
    private static final ImmutableList<DeferredBlock<? extends Block>> SMALL_FLOWERS = ImmutableList.of(
            ModBlocks.thiscus, ModBlocks.ouzium, ModBlocks.agathum, ModBlocks.varloom, ModBlocks.corrupted_varloom, ModBlocks.missingno_plant, ModBlocks.glamelea
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> STAIRS = ImmutableList.of(
            ModBlocks.pink_agate_tile_stairs, ModBlocks.blue_agate_tile_stairs, ModBlocks.green_agate_tile_stairs, ModBlocks.purple_agate_tile_stairs, ModBlocks.fossilized_tile_stairs,
            ModBlocks.corrupted_tile_stairs, ModBlocks.burnt_tile_stairs, ModBlocks.fire_agate_tile_stairs, ModBlocks.aura_tile_stairs, ModBlocks.golden_tile_stairs, ModBlocks.jade_brick_stairs,
            ModBlocks.cracked_jade_brick_stairs, ModBlocks.crusted_jade_brick_stairs, ModBlocks.copal_brick_stairs, ModBlocks.cracked_copal_brick_stairs, ModBlocks.crusted_copal_brick_stairs,
            ModBlocks.jet_brick_stairs, ModBlocks.cracked_jet_brick_stairs, ModBlocks.crusted_jet_brick_stairs, ModBlocks.amethyst_brick_stairs,  ModBlocks.cracked_amethyst_brick_stairs,
            ModBlocks.crusted_amethyst_brick_stairs, ModBlocks.malachite_brick_stairs, ModBlocks.malachite_cracked_brick_stairs, ModBlocks.malachite_crusted_brick_stairs, ModBlocks.malachite_tile_stairs,
            ModBlocks.malachite_chisel_stairs, ModBlocks.malachite_pulsing_brick_stairs, ModBlocks.malachite_pulsing_floor_stairs, ModBlocks.malachite_pulsing_chisel_stairs, ModBlocks.malachite_pillar_stairs
    );
    private static final ImmutableList<DeferredBlock<? extends Block>> DIRT = ImmutableList.of(
            ModBlocks.heavy_soil, ModBlocks.glitter_grass, ModBlocks.corrupted_soil, ModBlocks.corrupted_grass,
            ModBlocks.boggy_soil, ModBlocks.murky_grass, ModBlocks.light_soil, ModBlocks.soft_grass, ModBlocks.aurum_soil, ModBlocks.gilded_grass
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> GAIA_BRICKS = ImmutableList.of(
            ModBlocks.gaia_stone_bricks, ModBlocks.cracked_gaia_stone_bricks, ModBlocks.crusted_gaia_stone_bricks
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> AMETHYST_BRICKS = ImmutableList.of(
            ModBlocks.amethyst_bricks, ModBlocks.cracked_amethyst_bricks, ModBlocks.crusted_amethyst_bricks
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> COPAL_BRICKS = ImmutableList.of(
            ModBlocks.copal_bricks, ModBlocks.cracked_copal_bricks, ModBlocks.crusted_copal_bricks
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> JADE_BRICKS = ImmutableList.of(
            ModBlocks.jade_bricks, ModBlocks.cracked_jade_bricks, ModBlocks.crusted_jade_bricks
    );
    public static final ImmutableList<DeferredBlock<? extends Block>> JET_BRICKS = ImmutableList.of(
            ModBlocks.jet_bricks, ModBlocks.cracked_jet_bricks, ModBlocks.crusted_jet_bricks
    );
    private static final ImmutableList<DeferredBlock<? extends Block>> GAIA_PLANTS = ImmutableList.of(
            ModBlocks.thiscus, ModBlocks.ouzium, ModBlocks.agathum, ModBlocks.varloom, ModBlocks.corrupted_varloom, ModBlocks.missingno_plant, ModBlocks.glamelea,
            ModBlocks.spotted_kersei, ModBlocks.thorny_wiltha, ModBlocks.roofed_agaric, ModBlocks.bulbous_hobina, ModBlocks.stickly_cupsir, ModBlocks.corrupted_gaia_eye, ModBlocks.mystical_murgni,
            ModBlocks.pink_agate_sapling, ModBlocks.blue_agate_sapling, ModBlocks.green_agate_sapling, ModBlocks.purple_agate_sapling,
            ModBlocks.fossilized_sapling, ModBlocks.corrupted_sapling, ModBlocks.burnt_sapling, ModBlocks.fire_agate_sapling, ModBlocks.aura_sapling, ModBlocks.golden_sapling,
            ModBlocks.crystal_growth, ModBlocks.crystal_growth_mutant, ModBlocks.crystal_growth_black, ModBlocks.crystal_growth_red, ModBlocks.crystal_growth_seared, ModBlocks.crystal_growth_aura,
            ModBlocks.golden_grass, ModBlocks.tall_golden_grass, ModBlocks.twinkling_gilsri
    );

    private static final ImmutableList<DeferredBlock<? extends Block>> AXE_TOOL = ImmutableList.of(
            ModBlocks.agate_crafting_table, ModBlocks.crude_storage_crate, ModBlocks.mega_storage_crate, ModBlocks.pink_agate_log, ModBlocks.stripped_pink_agate_log, ModBlocks.pink_agate_wood,
            ModBlocks.stripped_pink_agate_wood, ModBlocks.blue_agate_log, ModBlocks.stripped_blue_agate_log, ModBlocks.blue_agate_wood, ModBlocks.stripped_blue_agate_wood, ModBlocks.green_agate_log,
            ModBlocks.stripped_green_agate_log, ModBlocks.green_agate_wood, ModBlocks.stripped_green_agate_wood, ModBlocks.purple_agate_log, ModBlocks.stripped_purple_agate_log, ModBlocks.purple_agate_wood,
            ModBlocks.stripped_purple_agate_wood, ModBlocks.fossilized_log, ModBlocks.stripped_fossilized_log, ModBlocks.fossilized_wood, ModBlocks.stripped_fossilized_wood, ModBlocks.corrupted_log,
            ModBlocks.stripped_corrupted_log, ModBlocks.corrupted_wood, ModBlocks.stripped_corrupted_wood, ModBlocks.burnt_log, ModBlocks.stripped_burnt_log, ModBlocks.burnt_wood, ModBlocks.stripped_burnt_wood,
            ModBlocks.fire_agate_log, ModBlocks.stripped_fire_agate_log, ModBlocks.fire_agate_wood, ModBlocks.stripped_fire_agate_wood, ModBlocks.aura_log, ModBlocks.stripped_aura_log, ModBlocks.aura_wood,
            ModBlocks.stripped_aura_wood, ModBlocks.golden_log, ModBlocks.stripped_golden_log, ModBlocks.golden_wood, ModBlocks.stripped_golden_wood, ModBlocks.pink_agate_tiles, ModBlocks.blue_agate_tiles,
            ModBlocks.green_agate_tiles, ModBlocks.purple_agate_tiles, ModBlocks.fossilized_tiles, ModBlocks.corrupted_tiles, ModBlocks.burnt_tiles, ModBlocks.fire_agate_tiles, ModBlocks.aura_tiles, ModBlocks.golden_tiles,
            ModBlocks.pink_agate_tile_stairs, ModBlocks.blue_agate_tile_stairs, ModBlocks.green_agate_tile_stairs, ModBlocks.purple_agate_tile_stairs, ModBlocks.fossilized_tile_stairs,
            ModBlocks.corrupted_tile_stairs, ModBlocks.burnt_tile_stairs, ModBlocks.fire_agate_tile_stairs, ModBlocks.aura_tile_stairs, ModBlocks.golden_tile_stairs, ModBlocks.pink_agate_tile_slab,
            ModBlocks.blue_agate_tile_slab, ModBlocks.green_agate_tile_slab, ModBlocks.purple_agate_tile_slab, ModBlocks.fossilized_tile_slab, ModBlocks.corrupted_tile_slab, ModBlocks.burnt_tile_slab,
            ModBlocks.fire_agate_tile_slab, ModBlocks.aura_tile_slab, ModBlocks.golden_tile_slab
    );
    private static final ImmutableList<DeferredBlock<? extends Block>> PICKAXE_TOOL = ImmutableList.of(
            ModBlocks.cloudy_glass, ModBlocks.foggy_glass, ModBlocks.gaia_stone_furnace, ModBlocks.augmenter, ModBlocks.saltstone, ModBlocks.scarlet_mookaite, ModBlocks.auburn_mookaite, ModBlocks.gold_mookaite,
            ModBlocks.mauve_mookaite, ModBlocks.beige_mookaite, ModBlocks.ivory_mookaite, ModBlocks.restructurer, ModBlocks.thick_glitter_block, ModBlocks.gaia_stone, ModBlocks.gaia_cobblestone,
            ModBlocks.charged_mineral, ModBlocks.geyser_block, ModBlocks.sparkling_rock, ModBlocks.golden_stone, ModBlocks.brilliant_stone, ModBlocks.aura_shoot, ModBlocks.raw_jade,
            ModBlocks.raw_copal, ModBlocks.raw_jet, ModBlocks.raw_amethyst, ModBlocks.reinforced_bricks, ModBlocks.sugilite_ore, ModBlocks.pyrite_ore, ModBlocks.speckled_rock, ModBlocks.gaia_stone_bricks,
            ModBlocks.cracked_gaia_stone_bricks, ModBlocks.crusted_gaia_stone_bricks, ModBlocks.jade_bricks, ModBlocks.jade_brick_stairs, ModBlocks.jade_brick_slab, ModBlocks.cracked_jade_bricks,
            ModBlocks.cracked_jade_brick_stairs, ModBlocks.cracked_jade_brick_slab, ModBlocks.crusted_jade_bricks, ModBlocks.crusted_jade_brick_stairs, ModBlocks.crusted_jade_brick_slab, ModBlocks.copal_bricks,
            ModBlocks.copal_brick_stairs, ModBlocks.copal_brick_slab, ModBlocks.cracked_copal_bricks, ModBlocks.cracked_copal_brick_stairs, ModBlocks.cracked_copal_brick_slab, ModBlocks.crusted_copal_bricks,
            ModBlocks.crusted_copal_brick_stairs, ModBlocks.crusted_copal_brick_slab, ModBlocks.jet_bricks, ModBlocks.jet_brick_stairs, ModBlocks.jet_brick_slab, ModBlocks.cracked_jet_bricks, ModBlocks.cracked_jet_brick_stairs,
            ModBlocks.cracked_jet_brick_slab, ModBlocks.crusted_jet_bricks, ModBlocks.crusted_jet_brick_stairs, ModBlocks.crusted_jet_brick_slab, ModBlocks.amethyst_bricks, ModBlocks.amethyst_brick_stairs, ModBlocks.amethyst_brick_slab,
            ModBlocks.cracked_amethyst_bricks, ModBlocks.cracked_amethyst_brick_stairs, ModBlocks.cracked_amethyst_brick_slab, ModBlocks.crusted_amethyst_bricks, ModBlocks.crusted_amethyst_brick_stairs,
            ModBlocks.crusted_amethyst_brick_slab, ModBlocks.keystone_block, ModBlocks.purifier, ModBlocks.wasteland_stone, ModBlocks.static_stone, ModBlocks.volcanic_rock, ModBlocks.searing_rock,
            ModBlocks.primal_mass, ModBlocks.impure_rock, ModBlocks.active_rock, ModBlocks.tough_golden_stone, ModBlocks.gilded_brilliant_stone, ModBlocks.bolstered_bricks, ModBlocks.hematite_ore,
            ModBlocks.cinnabar_ore, ModBlocks.labradorite_ore, ModBlocks.moonstone_ore, ModBlocks.red_opal_ore, ModBlocks.blue_opal_ore, ModBlocks.green_opal_ore, ModBlocks.coarse_rock, ModBlocks.malachite_bricks,
            ModBlocks.malachite_cracked_bricks, ModBlocks.malachite_crusted_bricks, ModBlocks.malachite_tiles, ModBlocks.malachite_chisel_bricks, ModBlocks.malachite_pulsing_bricks,
            ModBlocks.malachite_pulsing_tiles, ModBlocks.malachite_pulsing_chisel, ModBlocks.malachite_brick_slab, ModBlocks.malachite_cracked_brick_slab, ModBlocks.malachite_crusted_brick_slab,
            ModBlocks.malachite_tile_slab, ModBlocks.malachite_pillar, ModBlocks.malachite_brick_stairs, ModBlocks.malachite_cracked_brick_stairs, ModBlocks.malachite_crusted_brick_stairs,
            ModBlocks.malachite_tile_stairs, ModBlocks.malachite_chisel_stairs, ModBlocks.malachite_pulsing_brick_stairs, ModBlocks.malachite_pulsing_floor_stairs, ModBlocks.malachite_pulsing_chisel_stairs,
            ModBlocks.malachite_pillar_stairs, ModBlocks.scaynyx_block, ModBlocks.vustryx_block, ModBlocks.sugilite_block, ModBlocks.hematite_block, ModBlocks.cinnabar_block, ModBlocks.labradorite_block, ModBlocks.moonstone_block, ModBlocks.red_opal_block,
            ModBlocks.blue_opal_block, ModBlocks.green_opal_block, ModBlocks.white_opal_block, ModBlocks.pyrite_block, ModBlocks.tektite_block, ModBlocks.goldstone_block, ModBlocks.aura_block,
            ModBlocks.bismuth_block, ModBlocks.stibnite_block, ModBlocks.proustite_block, ModBlocks.euclase_block, ModBlocks.albite_block, ModBlocks.carnelian_block, ModBlocks.benitoite_block,
            ModBlocks.diopside_block, ModBlocks.goshenite_block, ModBlocks.nexustone, ModBlocks.white_opal_ore, ModBlocks.precious_rock, ModBlocks.scarlet_opalite_ore, ModBlocks.auburn_opalite_ore,
            ModBlocks.gold_opalite_ore, ModBlocks.mauve_opalite_ore, ModBlocks.beige_opalite_ore, ModBlocks.ivory_opalite_ore, ModBlocks.opalite_block, ModBlocks.celestine_block, ModBlocks.celestine_ore, ModBlocks.magnetite_block,
            ModBlocks.magnetic_generator, ModBlocks.hematite_lamp, ModBlocks.magnetite_lamp
    );
    private static final ImmutableList<DeferredBlock<? extends Block>> SHOVEL_TOOL = ImmutableList.of(
            ModBlocks.heavy_soil, ModBlocks.corrupted_soil, ModBlocks.boggy_soil, ModBlocks.light_soil, ModBlocks.aurum_soil, ModBlocks.glitter_grass, ModBlocks.corrupted_grass, ModBlocks.murky_grass,
            ModBlocks.soft_grass, ModBlocks.gilded_grass, ModBlocks.salt, ModBlocks.pebbles, ModBlocks.impure_sludge, ModBlocks.aurum_mud, ModBlocks.golden_sand
    );

    private static final ImmutableList<DeferredBlock<? extends Block>> NEEDS_STONE = ImmutableList.of(
            ModBlocks.augmenter, ModBlocks.restructurer, ModBlocks.thick_glitter_block, ModBlocks.gaia_stone, ModBlocks.gaia_cobblestone, ModBlocks.charged_mineral, ModBlocks.geyser_block, ModBlocks.sparkling_rock, ModBlocks.golden_stone,
            ModBlocks.brilliant_stone, ModBlocks.aura_shoot, ModBlocks.raw_jade, ModBlocks.raw_copal, ModBlocks.raw_jet, ModBlocks.raw_amethyst, ModBlocks.reinforced_bricks, ModBlocks.sugilite_ore,
            ModBlocks.pyrite_ore, ModBlocks.scarlet_opalite_ore, ModBlocks.auburn_opalite_ore, ModBlocks.gold_opalite_ore, ModBlocks.mauve_opalite_ore, ModBlocks.beige_opalite_ore, ModBlocks.ivory_opalite_ore,
            ModBlocks.speckled_rock, ModBlocks.gaia_stone_bricks, ModBlocks.cracked_gaia_stone_bricks, ModBlocks.crusted_gaia_stone_bricks, ModBlocks.jade_bricks, ModBlocks.jade_brick_stairs,
            ModBlocks.jade_brick_slab, ModBlocks.cracked_jade_bricks, ModBlocks.cracked_jade_brick_stairs, ModBlocks.cracked_jade_brick_slab, ModBlocks.crusted_jade_bricks, ModBlocks.crusted_jade_brick_stairs,
            ModBlocks.crusted_jade_brick_slab, ModBlocks.copal_bricks, ModBlocks.copal_brick_stairs, ModBlocks.copal_brick_slab, ModBlocks.cracked_copal_bricks, ModBlocks.cracked_copal_brick_stairs,
            ModBlocks.cracked_copal_brick_slab, ModBlocks.crusted_copal_bricks, ModBlocks.crusted_copal_brick_stairs, ModBlocks.crusted_copal_brick_slab, ModBlocks.jet_bricks, ModBlocks.jet_brick_stairs, ModBlocks.jet_brick_slab,
            ModBlocks.cracked_jet_bricks, ModBlocks.cracked_jet_brick_stairs, ModBlocks.cracked_jet_brick_slab, ModBlocks.crusted_jet_bricks, ModBlocks.crusted_jet_brick_stairs, ModBlocks.crusted_jet_brick_slab,
            ModBlocks.amethyst_bricks, ModBlocks.amethyst_brick_stairs, ModBlocks.amethyst_brick_slab, ModBlocks.cracked_amethyst_bricks, ModBlocks.cracked_amethyst_brick_stairs, ModBlocks.cracked_amethyst_brick_slab,
            ModBlocks.crusted_amethyst_bricks, ModBlocks.crusted_amethyst_brick_stairs, ModBlocks.crusted_amethyst_brick_slab, ModBlocks.scaynyx_block, ModBlocks.vustryx_block
    );
    private static final ImmutableList<DeferredBlock<? extends Block>> NEEDS_IRON = ImmutableList.of(
            ModBlocks.keystone_block, ModBlocks.purifier, ModBlocks.wasteland_stone, ModBlocks.static_stone, ModBlocks.volcanic_rock, ModBlocks.searing_rock, ModBlocks.primal_mass, ModBlocks.impure_rock,
            ModBlocks.active_rock, ModBlocks.tough_golden_stone, ModBlocks.gilded_brilliant_stone, ModBlocks.bolstered_bricks, ModBlocks.hematite_ore, ModBlocks.cinnabar_ore, ModBlocks.labradorite_ore, ModBlocks.moonstone_ore,
            ModBlocks.red_opal_ore, ModBlocks.blue_opal_ore, ModBlocks.green_opal_ore, ModBlocks.coarse_rock, ModBlocks.malachite_bricks, ModBlocks.malachite_cracked_bricks, ModBlocks.malachite_crusted_bricks,
            ModBlocks.malachite_tiles, ModBlocks.malachite_chisel_bricks, ModBlocks.malachite_pulsing_bricks, ModBlocks.malachite_pulsing_tiles, ModBlocks.malachite_pulsing_chisel, ModBlocks.malachite_brick_slab,
            ModBlocks.malachite_cracked_brick_slab, ModBlocks.malachite_crusted_brick_slab, ModBlocks.malachite_tile_slab, ModBlocks.malachite_pillar, ModBlocks.malachite_brick_stairs, ModBlocks.malachite_cracked_brick_stairs,
            ModBlocks.malachite_crusted_brick_stairs, ModBlocks.malachite_tile_stairs, ModBlocks.malachite_chisel_stairs, ModBlocks.malachite_pulsing_brick_stairs, ModBlocks.malachite_pulsing_floor_stairs,
            ModBlocks.malachite_pulsing_chisel_stairs, ModBlocks.malachite_pillar_stairs, ModBlocks.sugilite_block, ModBlocks.hematite_block, ModBlocks.cinnabar_block, ModBlocks.labradorite_block, ModBlocks.moonstone_block,
            ModBlocks.red_opal_block, ModBlocks.blue_opal_block, ModBlocks.green_opal_block, ModBlocks.white_opal_block, ModBlocks.pyrite_block, ModBlocks.tektite_block, ModBlocks.goldstone_block, ModBlocks.aura_block,
            ModBlocks.bismuth_block, ModBlocks.stibnite_block, ModBlocks.proustite_block, ModBlocks.euclase_block, ModBlocks.albite_block, ModBlocks.carnelian_block, ModBlocks.benitoite_block, ModBlocks.diopside_block,
            ModBlocks.goshenite_block, ModBlocks.opalite_block, ModBlocks.celestine_block, ModBlocks.magnetite_block
    );
    private static final ImmutableList<DeferredBlock<? extends Block>> NEEDS_DIAMOND = ImmutableList.of(
            ModBlocks.nexustone, ModBlocks.white_opal_ore, ModBlocks.precious_rock, ModBlocks.celestine_ore
    );

    public GaiaBlockTags(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(output, provider, GaiaDimensionMod.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        new GaiaBlockItemTags(blockItemTagId -> BlockItemTagsProvider.wrapForBlocks(this.tag(blockItemTagId.block()))).run();

        addTag(BlockTags.BEACON_BASE_BLOCKS, BEACON_BASES);
        addTag(BlockTags.CLIMBABLE, ModBlocks.golden_vine);
        tag(BlockTags.DIRT).addTags(GaiaTags.Blocks.GAIA_GRASS, GaiaTags.Blocks.GAIA_SOIL);
        addTag(BlockTags.FLOWER_POTS, FLOWER_POTS);
        addTag(BlockTags.GUARDED_BY_PIGLINS, GUARDED_BY_PIGLINS);
        addTag(BlockTags.IMPERMEABLE, IMPERMEABLE);
        addTag(BlockTags.PORTALS, ModBlocks.gaia_portal);
        addTag(BlockTags.SMALL_FLOWERS, SMALL_FLOWERS);

        addTag(BlockTags.MINEABLE_WITH_AXE, AXE_TOOL);
        addTag(BlockTags.MINEABLE_WITH_PICKAXE, PICKAXE_TOOL);
        addTag(BlockTags.MINEABLE_WITH_SHOVEL, SHOVEL_TOOL);
        addTag(BlockTags.NEEDS_STONE_TOOL, NEEDS_STONE);
        addTag(BlockTags.NEEDS_IRON_TOOL, NEEDS_IRON);
        addTag(BlockTags.NEEDS_DIAMOND_TOOL, NEEDS_DIAMOND);

        //addTag(Tags.Blocks.DIRT, DIRT);
        addTag(Tags.Blocks.GLASS_BLOCKS, ImmutableList.of(ModBlocks.foggy_glass, ModBlocks.cloudy_glass));
        tag(Tags.Blocks.ORES).addTags(
                GaiaTags.Blocks.ORES_SUGILITE, GaiaTags.Blocks.ORES_HEMATITE, GaiaTags.Blocks.ORES_CINNABAR, GaiaTags.Blocks.ORES_LABRADORITE, GaiaTags.Blocks.ORES_MOONSTONE,
                GaiaTags.Blocks.ORES_RED_OPAL, GaiaTags.Blocks.ORES_BLUE_OPAL, GaiaTags.Blocks.ORES_GREEN_OPAL, GaiaTags.Blocks.ORES_WHITE_OPAL, GaiaTags.Blocks.ORES_PYRITE, GaiaTags.Blocks.ORES_OPALITE);
        tag(Tags.Blocks.STORAGE_BLOCKS).addTags(
                GaiaTags.Blocks.STORAGE_BLOCKS_SUGILITE, GaiaTags.Blocks.STORAGE_BLOCKS_HEMATITE, GaiaTags.Blocks.STORAGE_BLOCKS_CINNABAR,GaiaTags.Blocks.STORAGE_BLOCKS_LABRADORITE,
                GaiaTags.Blocks.STORAGE_BLOCKS_MOONSTONE, GaiaTags.Blocks.STORAGE_BLOCKS_RED_OPAL, GaiaTags.Blocks.STORAGE_BLOCKS_BLUE_OPAL,GaiaTags.Blocks.STORAGE_BLOCKS_GREEN_OPAL,
                GaiaTags.Blocks.STORAGE_BLOCKS_WHITE_OPAL, GaiaTags.Blocks.STORAGE_BLOCKS_PYRITE, GaiaTags.Blocks.STORAGE_BLOCKS_TEKTITE, GaiaTags.Blocks.STORAGE_BLOCKS_GOLDSTONE,
                GaiaTags.Blocks.STORAGE_BLOCKS_AURA_CRYSTAL, GaiaTags.Blocks.STORAGE_BLOCKS_BISMUTH, GaiaTags.Blocks.STORAGE_BLOCKS_OPALITE, GaiaTags.Blocks.STORAGE_BLOCKS_STIBNITE,
                GaiaTags.Blocks.STORAGE_BLOCKS_PROUSTITE, GaiaTags.Blocks.STORAGE_BLOCKS_EUCLASE, GaiaTags.Blocks.STORAGE_BLOCKS_ALBITE, GaiaTags.Blocks.STORAGE_BLOCKS_CARNELIAN,
                GaiaTags.Blocks.STORAGE_BLOCKS_BENITOITE, GaiaTags.Blocks.STORAGE_BLOCKS_DIOPSIDE, GaiaTags.Blocks.STORAGE_BLOCKS_GOSHENITE, GaiaTags.Blocks.STORAGE_BLOCKS_CELESTINE);

        addTag(GaiaTags.Blocks.GAIA_STONE, ModBlocks.gaia_stone);
        addTag(GaiaTags.Blocks.STATIC, ImmutableList.of(ModBlocks.gaia_stone, ModBlocks.wasteland_stone));
        addTag(GaiaTags.Blocks.VOLCANIC, ImmutableList.of(ModBlocks.gaia_stone, ModBlocks.volcanic_rock));
        addTag(GaiaTags.Blocks.PRIMAL, ModBlocks.primal_mass);
        addTag(GaiaTags.Blocks.GAIA_GRASS, GRASS_BLOCKS);
        addTag(GaiaTags.Blocks.GAIA_SOIL, DIRT_BLOCKS);
        tag(GaiaTags.Blocks.GAIA_CARVER_REPLACEABLES).addTags(GaiaTags.Blocks.GAIA_GRASS, GaiaTags.Blocks.GAIA_SOIL, GaiaTags.Blocks.GAIA_STONE, GaiaTags.Blocks.PRIMAL)
                .add(block(ModBlocks.saltstone), block(ModBlocks.wasteland_stone), block(ModBlocks.volcanic_rock), block(ModBlocks.nexustone));
        tag(GaiaTags.Blocks.CRYSTAL_FUNGI_SURFACE_PLACEABLE).addTag(GaiaTags.Blocks.GAIA_SOIL).addTag(GaiaTags.Blocks.GAIA_GRASS);
        tag(GaiaTags.Blocks.HUGE_CRYSTAL_FUNGI_REPLACEABLES).addTag(BlockTags.REPLACEABLE_BY_MUSHROOMS);
        addTag(GaiaTags.Blocks.GAIA_PLANTS, GAIA_PLANTS);
        tag(GaiaTags.Blocks.GUMMY_BLOB_PLACEABLE).addTag(GaiaTags.Blocks.GAIA_SOIL).addTag(GaiaTags.Blocks.GAIA_GRASS).addTag(GaiaTags.Blocks.GAIA_STONE);

        tag(GaiaTags.Blocks.INCORRECT_FOR_AGATE).addTag(BlockTags.INCORRECT_FOR_STONE_TOOL);
        tag(GaiaTags.Blocks.INCORRECT_FOR_SUGILITE).addTag(BlockTags.INCORRECT_FOR_IRON_TOOL);
        tag(GaiaTags.Blocks.INCORRECT_FOR_STIBNITE).addTag(BlockTags.INCORRECT_FOR_IRON_TOOL);
        tag(GaiaTags.Blocks.INCORRECT_FOR_EUCLASE).addTag(BlockTags.INCORRECT_FOR_IRON_TOOL);
        tag(GaiaTags.Blocks.INCORRECT_FOR_CARNELIAN).addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);
        tag(GaiaTags.Blocks.INCORRECT_FOR_BENITOITE).addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);
        tag(GaiaTags.Blocks.INCORRECT_FOR_GOSHENITE).addTag(BlockTags.INCORRECT_FOR_NETHERITE_TOOL);
        tag(GaiaTags.Blocks.INCORRECT_FOR_MALACHITE).addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);
        tag(GaiaTags.Blocks.INCORRECT_FOR_TIGER_EYE).addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);
        tag(GaiaTags.Blocks.INCORRECT_FOR_SPINEL).addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);
        tag(GaiaTags.Blocks.INCORRECT_FOR_ZIRCON).addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);
        tag(GaiaTags.Blocks.INCORRECT_FOR_CORRUPT).addTag(BlockTags.INCORRECT_FOR_NETHERITE_TOOL);
        tag(GaiaTags.Blocks.INCORRECT_FOR_BIXBITE).addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);
        tag(GaiaTags.Blocks.INCORRECT_FOR_TSAVORITE).addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);
        tag(GaiaTags.Blocks.INCORRECT_FOR_LARVIKITE).addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);
        tag(GaiaTags.Blocks.INCORRECT_FOR_CHAMPION).addTag(BlockTags.INCORRECT_FOR_NETHERITE_TOOL);
    }
}
