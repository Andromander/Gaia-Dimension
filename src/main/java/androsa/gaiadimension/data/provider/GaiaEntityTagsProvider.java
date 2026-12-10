package androsa.gaiadimension.data.provider;

import com.google.common.collect.ImmutableList;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.concurrent.CompletableFuture;

public class GaiaEntityTagsProvider extends EntityTypeTagsProvider {
    public GaiaEntityTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, String modid) {
        super(output, provider, modid);
    }

    protected void addTag(TagKey<EntityType<?>> tag, ImmutableList<DeferredHolder<EntityType<?>, ? extends EntityType<?>>> list) {
        TagAppender<EntityType<?>> builder = this.tag(tag);
        for (DeferredHolder<EntityType<?>, ? extends EntityType<?>> entity : list) {
            builder.add(entity.getKey());
        }
    }
}
