package androsa.gaiadimension.data.provider;

import com.google.common.collect.ImmutableList;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.concurrent.CompletableFuture;

public abstract class GaiaItemTagsProvider extends ItemTagsProvider {

    public GaiaItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, String modid) {
        super(output, provider, modid);
    }

    @Override
    protected BlockToItemTagProvider<Item> tag(TagKey<Item> tag) {
        return new BlockToItemTagProvider<>(super.tag(tag));
    }

    protected void addTag(TagKey<Item> tag, ImmutableList<DeferredItem<Item>> list) {
        TagAppender<Item> builder = this.tag(tag);
        for (DeferredItem<Item> item : list) {
            builder.add(item.getKey());
        }
    }

    public ResourceKey<Item> block(DeferredBlock<Block> block) {
        return ResourceKey.create(Registries.ITEM, block.getKey().identifier());
    }
}
