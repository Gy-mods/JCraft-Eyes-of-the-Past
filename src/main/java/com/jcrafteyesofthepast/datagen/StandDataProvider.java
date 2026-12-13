package com.jcrafteyesofthepast.datagen;

import net.arna.jcraft.api.stand.StandData;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.function.BiConsumer;

/**
 * Generates {@code data/jcraft_eyes_of_the_past/stands/<stand>.json}: the name, description and other
 * {@link StandData} JCraft shows for each stand (for example in /stand about).
 */
public final class StandDataProvider extends CodecDataProvider<StandData> {
    public StandDataProvider(final PackOutput output) {
        super(output, "stands", StandData.CODEC, "JCraft: Eyes of the Past stand data");
    }

    @Override
    protected void configure(final BiConsumer<ResourceLocation, StandData> consumer) {
        // One line per stand, for example:
        // consumer.accept(StandTypeRegistry.HEROBRINE.getId(), HerobrineEntity.DATA);
    }
}
