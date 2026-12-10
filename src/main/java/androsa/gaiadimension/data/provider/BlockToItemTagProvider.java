package androsa.gaiadimension.data.provider;

import net.minecraft.data.tags.TagAppender;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagEntry;
import net.minecraft.tags.TagKey;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.Objects;

public class BlockToItemTagProvider<T> implements TagAppender<T> {

    private final TagAppender<T> appender;

    public BlockToItemTagProvider(TagAppender<T> itemAppender) {
        this.appender = itemAppender;
    }

    public TagAppender<T> add(DeferredHolder<T, T> key) {
        this.appender.add(key.getKey());
        return this;
    }

    @Override
    public TagAppender<T> add(ResourceKey<T> key) {
        this.appender.add(Objects.requireNonNull(key));
        return this;
    }

    @Override
    public TagAppender<T> addOptional(ResourceKey<T> key) {
        this.appender.addOptional(Objects.requireNonNull(key));
        return this;
    }

    @Override
    public TagAppender<T> addTag(TagKey<T> tag) {
        this.appender.addTag(tag);
        return this;
    }

    @Override
    public TagAppender<T> addOptionalTag(TagKey<T> tag) {
        this.appender.addOptionalTag(tag);
        return this;
    }

    @Override
    public TagAppender<T> add(TagEntry entry) {
        this.appender.add(entry);
        return this;
    }

    @Override
    public TagAppender<T> replace(boolean value) {
        this.appender.replace(value);
        return this;
    }

    @Override
    public TagAppender<T> remove(ResourceKey<T> key) {
        this.appender.remove(key);
        return this;
    }

    @Override
    public TagAppender<T> remove(TagKey<T> tag) {
        this.appender.remove(tag);
        return this;
    }
}
