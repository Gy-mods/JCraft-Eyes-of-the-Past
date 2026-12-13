package com.jcrafteyesofthepast.datagen;

import com.google.gson.JsonElement;
import com.jcrafteyesofthepast.JCraftEyesOfThePast;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

/**
 * Writes codec-serialized objects as JSON files to {@code data/<namespace>/<directory>/<path>.json}.
 * <p>
 * JCraft's own datagen helpers are built on Fabric's data generator, which does not exist on Forge;
 * this class does the same job with Forge's data generator.
 */
public abstract class CodecDataProvider<T> implements DataProvider {
    private final PackOutput.PathProvider paths;
    private final Codec<T> codec;
    private final String name;

    protected CodecDataProvider(final PackOutput output, final String directory, final Codec<T> codec, final String name) {
        this.paths = output.createPathProvider(PackOutput.Target.DATA_PACK, directory);
        this.codec = codec;
        this.name = name;
    }

    /**
     * Hands every file to write to the consumer: its id (namespace + path inside the directory) and its content.
     */
    protected abstract void configure(BiConsumer<ResourceLocation, T> consumer);

    @Override
    public CompletableFuture<?> run(final CachedOutput cache) {
        final Map<ResourceLocation, JsonElement> files = new LinkedHashMap<>();
        configure((id, value) -> {
            final JsonElement json = codec.encodeStart(JsonOps.INSTANCE, value).getOrThrow(false,
                    error -> JCraftEyesOfThePast.LOGGER.error("{}: could not encode {}: {}", name, id, error));
            if (files.put(id, json) != null) {
                throw new IllegalStateException(name + ": duplicate entry " + id);
            }
        });
        return CompletableFuture.allOf(files.entrySet().stream()
                .map(file -> DataProvider.saveStable(cache, file.getValue(), paths.json(file.getKey())))
                .toArray(CompletableFuture[]::new));
    }

    @Override
    public String getName() {
        return name;
    }
}
