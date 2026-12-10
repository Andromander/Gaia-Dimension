package androsa.gaiadimension.data;

import androsa.gaiadimension.GaiaDimensionMod;
import androsa.gaiadimension.data.provider.GaiaItemTagsProvider;
import androsa.gaiadimension.registry.registration.ModBlocks;
import androsa.gaiadimension.registry.registration.ModItems;
import androsa.gaiadimension.registry.values.GaiaTags;
import com.google.common.collect.ImmutableList;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BlockItemTagsProvider;
import net.minecraft.tags.*;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.concurrent.CompletableFuture;

public class GaiaItemTags extends GaiaItemTagsProvider {
    ImmutableList<DeferredItem<Item>> BEACON_PAYMENTS = ImmutableList.of(
            ModItems.sugilite, ModItems.hematite, ModItems.cinnabar, ModItems.labradorite, ModItems.moonstone, ModItems.red_opal, ModItems.blue_opal, ModItems.green_opal,
            ModItems.white_opal, ModItems.stibnite, ModItems.proustite, ModItems.euclase, ModItems.albite, ModItems.carnelian, ModItems.benitoite, ModItems.diopside,
            ModItems.goshenite, ModItems.pyrite, ModItems.tektite, ModItems.goldstone, ModItems.aura_cluster, ModItems.bismuth_crystal, ModItems.opalite, ModItems.celestine, ModItems.magnetite
    );
    ImmutableList<TagKey<Item>> GEM_TAGS = ImmutableList.of(
            GaiaTags.Items.GEMS_SUGILITE, GaiaTags.Items.GEMS_HEMATITE, GaiaTags.Items.GEMS_CINNABAR, GaiaTags.Items.GEMS_LABRADORITE, GaiaTags.Items.GEMS_MOONSTONE,
            GaiaTags.Items.GEMS_RED_OPAL, GaiaTags.Items.GEMS_BLUE_OPAL, GaiaTags.Items.GEMS_GREEN_OPAL, GaiaTags.Items.GEMS_WHITE_OPAL, GaiaTags.Items.GEMS_STIBNITE,
            GaiaTags.Items.GEMS_PROUSTITE, GaiaTags.Items.GEMS_EUCLASE, GaiaTags.Items.GEMS_ALBITE, GaiaTags.Items.GEMS_CARNELIAN, GaiaTags.Items.GEMS_BENITOITE,
            GaiaTags.Items.GEMS_DIOPSIDE, GaiaTags.Items.GEMS_GOSHENITE, GaiaTags.Items.GEMS_PYRITE, GaiaTags.Items.GEMS_TEKTITE, GaiaTags.Items.GEMS_GOLDSTONE,
            GaiaTags.Items.GEMS_AURA, GaiaTags.Items.GEMS_BISMUTH, GaiaTags.Items.GEMS_OPALITE, GaiaTags.Items.GEMS_CELESTINE
    );
    ImmutableList<TagKey<Item>> ORE_TAGS = ImmutableList.of(
            GaiaTags.Items.ORES_SUGILITE, GaiaTags.Items.ORES_HEMATITE, GaiaTags.Items.ORES_CINNABAR, GaiaTags.Items.ORES_LABRADORITE, GaiaTags.Items.ORES_MOONSTONE,
            GaiaTags.Items.ORES_RED_OPAL, GaiaTags.Items.ORES_BLUE_OPAL, GaiaTags.Items.ORES_GREEN_OPAL, GaiaTags.Items.ORES_WHITE_OPAL, GaiaTags.Items.ORES_PYRITE
    );
    ImmutableList<TagKey<Item>> STORAGE_TAGS = ImmutableList.of(
            GaiaTags.Items.STORAGE_BLOCKS_SUGILITE, GaiaTags.Items.STORAGE_BLOCKS_HEMATITE, GaiaTags.Items.STORAGE_BLOCKS_CINNABAR, GaiaTags.Items.STORAGE_BLOCKS_LABRADORITE,
            GaiaTags.Items.STORAGE_BLOCKS_MOONSTONE, GaiaTags.Items.STORAGE_BLOCKS_RED_OPAL, GaiaTags.Items.STORAGE_BLOCKS_BLUE_OPAL, GaiaTags.Items.STORAGE_BLOCKS_GREEN_OPAL,
            GaiaTags.Items.STORAGE_BLOCKS_WHITE_OPAL, GaiaTags.Items.STORAGE_BLOCKS_PYRITE, GaiaTags.Items.STORAGE_BLOCKS_TEKTITE, GaiaTags.Items.STORAGE_BLOCKS_GOLDSTONE,
            GaiaTags.Items.STORAGE_BLOCKS_AURA_CRYSTAL, GaiaTags.Items.STORAGE_BLOCKS_BISMUTH, GaiaTags.Items.STORAGE_BLOCKS_STIBNITE, GaiaTags.Items.STORAGE_BLOCKS_PROUSTITE,
            GaiaTags.Items.STORAGE_BLOCKS_EUCLASE, GaiaTags.Items.STORAGE_BLOCKS_ALBITE, GaiaTags.Items.STORAGE_BLOCKS_CARNELIAN, GaiaTags.Items.STORAGE_BLOCKS_BENITOITE,
            GaiaTags.Items.STORAGE_BLOCKS_DIOPSIDE, GaiaTags.Items.STORAGE_BLOCKS_GOSHENITE
    );

    public GaiaItemTags(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(output, provider, GaiaDimensionMod.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        new GaiaBlockItemTags(tagId -> BlockItemTagsProvider.wrapForItems(this.tag(tagId.item()))).run();

        tag(ItemTags.ARROWS).add(ModItems.agate_arrow);
        addTag(ItemTags.BEACON_PAYMENT_ITEMS, BEACON_PAYMENTS);
        addTag(GaiaTags.Items.GEM_POUCH_ITEMS, BEACON_PAYMENTS);
        tag(GaiaTags.Items.CRUDE_STORAGE_BLACKLIST).addTag(ItemTags.SHULKER_BOXES).add(block(ModBlocks.crude_storage_crate), block(ModBlocks.mega_storage_crate));
        tag(GaiaTags.Items.MEGA_STORAGE_BLACKLIST).addTag(ItemTags.SHULKER_BOXES).add(block(ModBlocks.mega_storage_crate));

        tag(GaiaTags.Items.DUSTS_FINE).add(ModItems.fine_dust);
        tag(GaiaTags.Items.DUSTS_GOLDSTONE).add(ModItems.goldstone_dust);
        tag(GaiaTags.Items.DUSTS_HOT).add(ModItems.hot_dust);
        tag(GaiaTags.Items.INGOTS_SCAYNYX).add(ModItems.scaynyx_ingot);
        tag(GaiaTags.Items.RODS_AGATE).add(ModItems.agate_stick);
        tag(GaiaTags.Items.GEMS_SUGILITE).add(ModItems.sugilite);
        tag(GaiaTags.Items.GEMS_HEMATITE).add(ModItems.hematite);
        tag(GaiaTags.Items.GEMS_CINNABAR).add(ModItems.cinnabar);
        tag(GaiaTags.Items.GEMS_LABRADORITE).add(ModItems.labradorite);
        tag(GaiaTags.Items.GEMS_MOONSTONE).add(ModItems.moonstone);
        tag(GaiaTags.Items.GEMS_RED_OPAL).add(ModItems.red_opal);
        tag(GaiaTags.Items.GEMS_BLUE_OPAL).add(ModItems.blue_opal);
        tag(GaiaTags.Items.GEMS_GREEN_OPAL).add(ModItems.green_opal);
        tag(GaiaTags.Items.GEMS_WHITE_OPAL).add(ModItems.white_opal);
        tag(GaiaTags.Items.GEMS_STIBNITE).add(ModItems.stibnite);
        tag(GaiaTags.Items.GEMS_PROUSTITE).add(ModItems.proustite);
        tag(GaiaTags.Items.GEMS_EUCLASE).add(ModItems.euclase);
        tag(GaiaTags.Items.GEMS_ALBITE).add(ModItems.albite);
        tag(GaiaTags.Items.GEMS_CARNELIAN).add(ModItems.carnelian);
        tag(GaiaTags.Items.GEMS_BENITOITE).add(ModItems.benitoite);
        tag(GaiaTags.Items.GEMS_DIOPSIDE).add(ModItems.diopside);
        tag(GaiaTags.Items.GEMS_GOSHENITE).add(ModItems.goshenite);
        tag(GaiaTags.Items.GEMS_PYRITE).add(ModItems.pyrite);
        tag(GaiaTags.Items.GEMS_TEKTITE).add(ModItems.tektite);
        tag(GaiaTags.Items.GEMS_GOLDSTONE).add(ModItems.goldstone);
        tag(GaiaTags.Items.GEMS_AURA).add(ModItems.aura_cluster);
        tag(GaiaTags.Items.GEMS_BISMUTH).add(ModItems.bismuth_crystal);
        tag(GaiaTags.Items.GEMS_OPALITE).add(ModItems.opalite);
        tag(GaiaTags.Items.GEMS_CELESTINE).add(ModItems.celestine);
        tag(GaiaTags.Items.GEMS_MAGNETITE).add(ModItems.magnetite);

        tag(GaiaTags.Items.AGATE_TOOL_MATERIAL).addTags(GaiaTags.Items.TILES);
        tag(GaiaTags.Items.SUGILITE_TOOL_MATERIAL).addTags(GaiaTags.Items.GEMS_SUGILITE);
        tag(GaiaTags.Items.STIBNITE_TOOL_MATERIAL).addTags(GaiaTags.Items.GEMS_STIBNITE);
        tag(GaiaTags.Items.EUCLASE_TOOL_MATERIAL).addTags(GaiaTags.Items.GEMS_EUCLASE);
        tag(GaiaTags.Items.CARNELIAN_TOOL_MATERIAL).addTags(GaiaTags.Items.GEMS_CARNELIAN);
        tag(GaiaTags.Items.BENITOITE_TOOL_MATERIAL).addTags(GaiaTags.Items.GEMS_BENITOITE);
        tag(GaiaTags.Items.GOSHENITE_TOOL_MATERIAL).addTags(GaiaTags.Items.GEMS_GOSHENITE);

        tag(Tags.Items.BONES).add(ModItems.shiny_bone);
        tag(Tags.Items.DUSTS).addTags(GaiaTags.Items.DUSTS_FINE, GaiaTags.Items.DUSTS_GOLDSTONE, GaiaTags.Items.DUSTS_HOT);
        for (TagKey<Item> tag : GEM_TAGS) {
            tag(Tags.Items.GEMS).addTag(tag);
        }
        tag(Tags.Items.INGOTS).addTag(GaiaTags.Items.INGOTS_SCAYNYX);
        tag(Tags.Items.RODS).addTag(GaiaTags.Items.RODS_AGATE);
        tag(Tags.Items.SLIME_BALLS).add(ModItems.sweet_muckball);
        for (TagKey<Item> tag : ORE_TAGS) {
            tag(Tags.Items.ORES).addTag(tag);
        }
        for (TagKey<Item> tag : STORAGE_TAGS) {
            tag(Tags.Items.STORAGE_BLOCKS).addTag(tag);
        }
    }
}
