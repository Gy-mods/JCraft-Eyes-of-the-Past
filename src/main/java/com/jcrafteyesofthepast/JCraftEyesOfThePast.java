package com.jcrafteyesofthepast;

import com.jcrafteyesofthepast.common.register.EntityTypeRegistry;
import com.jcrafteyesofthepast.common.register.StandTypeRegistry;
import com.mojang.logging.LogUtils;
import dev.architectury.platform.forge.EventBuses;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

/**
 * Entry point of the addon: Forge creates this once while the game loads.
 */
@Mod(JCraftEyesOfThePast.MOD_ID)
public final class JCraftEyesOfThePast {
    public static final String MOD_ID = "jcraft_eyes_of_the_past";
    public static final Logger LOGGER = LogUtils.getLogger();

    public JCraftEyesOfThePast(final FMLJavaModLoadingContext context) {
        // JCraft's registries go through Architectury, which needs to know our mod event bus.
        EventBuses.registerModEventBus(MOD_ID, context.getModEventBus());

        EntityTypeRegistry.REGISTRY.register();
        StandTypeRegistry.REGISTRY.register();
        EntityTypeRegistry.registerAttributes();

        LOGGER.info("JCraft: Eyes of the Past is loading");
    }

    public static ResourceLocation id(final String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
