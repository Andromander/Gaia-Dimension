package androsa.gaiadimension.data;

import androsa.gaiadimension.registry.registration.ModBlocks;
import androsa.gaiadimension.registry.values.GaiaTags;
import com.google.common.collect.ImmutableList;
import net.minecraft.data.tags.BlockItemTagsProvider;
import net.minecraft.references.BlockItemId;
import net.minecraft.tags.*;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.apache.commons.compress.utils.Lists;

import java.util.List;
import java.util.function.Function;

public class GaiaBlockItemTags extends BlockItemTagsProvider {
    public GaiaBlockItemTags(Function<BlockItemTagId, BlockItemTagsProvider.CombinedAppender> tagSupplier) {
        super(tagSupplier);
    }

    public void run() {
        tag(BlockItemTags.LEAVES).add(array(GaiaBlockTags.LEAVES));
        tag(BlockItemTags.LOGS)
                .addTag(GaiaTags.BlockItems.PINK_AGATE_LOGS)
                .addTag(GaiaTags.BlockItems.BLUE_AGATE_LOGS)
                .addTag(GaiaTags.BlockItems.GREEN_AGATE_LOGS)
                .addTag(GaiaTags.BlockItems.PURPLE_AGATE_LOGS)
                .addTag(GaiaTags.BlockItems.FOSSILIZED_LOGS)
                .addTag(GaiaTags.BlockItems.CORRUPTED_LOGS)
                .addTag(GaiaTags.BlockItems.BURNT_LOGS)
                .addTag(GaiaTags.BlockItems.BURNING_LOGS)
                .addTag(GaiaTags.BlockItems.AURA_LOGS)
                .addTag(GaiaTags.BlockItems.GOLDEN_LOGS);
        tag(BlockItemTags.SAPLINGS).add(array(GaiaBlockTags.SAPLINGS));
        tag(BlockItemTags.SLABS).add(array(GaiaBlockTags.SLABS));
        tag(BlockItemTags.STAIRS).add(array(GaiaBlockTags.STAIRS));

        tag(GaiaTags.BlockItems.MOOKAITE)
                .add(array(ImmutableList.of(ModBlocks.scarlet_mookaite, ModBlocks.auburn_mookaite, ModBlocks.gold_mookaite, ModBlocks.mauve_mookaite, ModBlocks.beige_mookaite, ModBlocks.ivory_mookaite)));
        tag(GaiaTags.BlockItems.TILES).add(array(GaiaBlockTags.TILES));
        tag(GaiaTags.BlockItems.PINK_AGATE_LOGS).add(array(GaiaBlockTags.PINK_AGATE_LOGS));
        tag(GaiaTags.BlockItems.BLUE_AGATE_LOGS).add(array(GaiaBlockTags.BLUE_AGATE_LOGS));
        tag(GaiaTags.BlockItems.GREEN_AGATE_LOGS).add(array(GaiaBlockTags.GREEN_AGATE_LOGS));
        tag(GaiaTags.BlockItems.PURPLE_AGATE_LOGS).add(array(GaiaBlockTags.PURPLE_AGATE_LOGS));
        tag(GaiaTags.BlockItems.FOSSILIZED_LOGS).add(array(GaiaBlockTags.FOSSILIZED_LOGS));
        tag(GaiaTags.BlockItems.CORRUPTED_LOGS).add(array(GaiaBlockTags.CORRUPTED_LOGS));
        tag(GaiaTags.BlockItems.BURNT_LOGS).add(array(GaiaBlockTags.BURNT_LOGS));
        tag(GaiaTags.BlockItems.BURNING_LOGS).add(array(GaiaBlockTags.BURNING_LOGS));
        tag(GaiaTags.BlockItems.AURA_LOGS).add(array(GaiaBlockTags.AURA_LOGS));
        tag(GaiaTags.BlockItems.GOLDEN_LOGS).add(array(GaiaBlockTags.GOLDEN_LOGS));
        tag(GaiaTags.BlockItems.GAIA_BRICKS).add(array(GaiaBlockTags.GAIA_BRICKS));
        tag(GaiaTags.BlockItems.AMETHYST_BRICKS).add(array(GaiaBlockTags.AMETHYST_BRICKS));
        tag(GaiaTags.BlockItems.COPAL_BRICKS).add(array(GaiaBlockTags.COPAL_BRICKS));
        tag(GaiaTags.BlockItems.JADE_BRICKS).add(array(GaiaBlockTags.JADE_BRICKS));
        tag(GaiaTags.BlockItems.JET_BRICKS).add(array(GaiaBlockTags.JET_BRICKS));

        tag(GaiaTags.BlockItems.ORES_SUGILITE).add(convertId(ModBlocks.sugilite_ore));
        tag(GaiaTags.BlockItems.ORES_HEMATITE).add(convertId(ModBlocks.hematite_ore));
        tag(GaiaTags.BlockItems.ORES_CINNABAR).add(convertId(ModBlocks.cinnabar_ore));
        tag(GaiaTags.BlockItems.ORES_LABRADORITE).add(convertId(ModBlocks.labradorite_ore));
        tag(GaiaTags.BlockItems.ORES_MOONSTONE).add(convertId(ModBlocks.moonstone_ore));
        tag(GaiaTags.BlockItems.ORES_RED_OPAL).add(convertId(ModBlocks.red_opal_ore));
        tag(GaiaTags.BlockItems.ORES_BLUE_OPAL).add(convertId(ModBlocks.blue_opal_ore));
        tag(GaiaTags.BlockItems.ORES_GREEN_OPAL).add(convertId(ModBlocks.green_opal_ore));
        tag(GaiaTags.BlockItems.ORES_WHITE_OPAL).add(convertId(ModBlocks.white_opal_ore));
        tag(GaiaTags.BlockItems.ORES_PYRITE).add(convertId(ModBlocks.pyrite_ore));
        tag(GaiaTags.BlockItems.ORES_OPALITE)
                .add(array(ImmutableList.of(ModBlocks.scarlet_opalite_ore, ModBlocks.auburn_opalite_ore, ModBlocks.gold_opalite_ore, ModBlocks.mauve_opalite_ore, ModBlocks.beige_opalite_ore, ModBlocks.ivory_opalite_ore)));
        tag(GaiaTags.BlockItems.ORES_CELESTINE).add(convertId(ModBlocks.celestine_ore));

        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_SCAYNYX).add(convertId(ModBlocks.scaynyx_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_VUSTRYX).add(convertId(ModBlocks.vustryx_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_SUGILITE).add(convertId(ModBlocks.sugilite_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_HEMATITE).add(convertId(ModBlocks.hematite_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_CINNABAR).add(convertId(ModBlocks.cinnabar_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_LABRADORITE).add(convertId(ModBlocks.labradorite_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_MOONSTONE).add(convertId(ModBlocks.moonstone_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_RED_OPAL).add(convertId(ModBlocks.red_opal_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_BLUE_OPAL).add(convertId(ModBlocks.blue_opal_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_GREEN_OPAL).add(convertId(ModBlocks.green_opal_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_WHITE_OPAL).add(convertId(ModBlocks.white_opal_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_PYRITE).add(convertId(ModBlocks.pyrite_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_TEKTITE).add(convertId(ModBlocks.tektite_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_GOLDSTONE).add(convertId(ModBlocks.goldstone_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_AURA_CRYSTAL).add(convertId(ModBlocks.aura_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_BISMUTH).add(convertId(ModBlocks.bismuth_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_OPALITE).add(convertId(ModBlocks.opalite_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_STIBNITE).add(convertId(ModBlocks.stibnite_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_PROUSTITE).add(convertId(ModBlocks.proustite_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_EUCLASE).add(convertId(ModBlocks.euclase_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_ALBITE).add(convertId(ModBlocks.albite_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_CARNELIAN).add(convertId(ModBlocks.carnelian_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_BENITOITE).add(convertId(ModBlocks.benitoite_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_DIOPSIDE).add(convertId(ModBlocks.diopside_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_GOSHENITE).add(convertId(ModBlocks.goshenite_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_CELESTINE).add(convertId(ModBlocks.celestine_block));
        tag(GaiaTags.BlockItems.STORAGE_BLOCKS_MAGNETITE).add(convertId(ModBlocks.magnetite_block));
    }

    private BlockItemId convertId(DeferredBlock<? extends Block> blockIn) {
        return BlockItemId.create(blockIn.getId(), blockIn.getId());
    }

    private BlockItemId[] array(List<DeferredBlock<? extends Block>> arrayIn) {
        List<BlockItemId> arrayOut = Lists.newArrayList();

        for (DeferredBlock<? extends Block> block : arrayIn) {
            arrayOut.add(BlockItemId.create(block.getId(), block.getId()));
        }

        return arrayOut.toArray(arrayOut.toArray(new BlockItemId[0]));
    }
}
