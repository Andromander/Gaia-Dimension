package androsa.gaiadimension.data.provider;

import com.google.common.collect.ImmutableList;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.concurrent.CompletableFuture;

public abstract class GaiaBlockTagsProvider extends BlockTagsProvider {

    public GaiaBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, String modid) {
        super(output, provider, modid);
    }

    protected void addTag(TagKey<Block> tag, ImmutableList<DeferredBlock<? extends Block>> list) {
        TagAppender<Block> builder = this.tag(tag);
        for (DeferredBlock<? extends Block> block : list) {
            builder.add(block.getKey());
        }
    }

    protected void addTag(TagKey<Block> tag, DeferredBlock<? extends Block> block) {
        TagAppender<Block> builder = this.tag(tag);
        builder.add(block.getKey());
    }

    protected ResourceKey<Block> block(DeferredBlock<Block> block) {
        return block.getKey();
    }
}
