package com.jcrafteyesofthepast.datagen;

import com.jcrafteyesofthepast.JCraftEyesOfThePast;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Runs with {@code gradlew runData} and writes the generated JSON to src/generated/resources.
 * Run it again after changing a stand's moves or stand data.
 */
@Mod.EventBusSubscriber(modid = JCraftEyesOfThePast.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class DataGenerators {
    private DataGenerators() {
    }

    @SubscribeEvent
    public static void gatherData(final GatherDataEvent event) {
        final DataGenerator generator = event.getGenerator();
        final PackOutput output = generator.getPackOutput();

        generator.addProvider(event.includeServer(), new StandDataProvider(output));

        // One moveset provider per stand, for example:
        // generator.addProvider(event.includeServer(),
        //         new MoveSetProvider<>(output, HerobrineEntity.State.class, HerobrineEntity.MOVE_SET));
    }
}
