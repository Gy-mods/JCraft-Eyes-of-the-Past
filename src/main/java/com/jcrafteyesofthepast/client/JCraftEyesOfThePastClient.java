package com.jcrafteyesofthepast.client;

import com.jcrafteyesofthepast.JCraftEyesOfThePast;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Client-only setup: how the game draws the addon's stands.
 */
@Mod.EventBusSubscriber(modid = JCraftEyesOfThePast.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class JCraftEyesOfThePastClient {
    private JCraftEyesOfThePastClient() {
    }

    @SubscribeEvent
    public static void registerRenderers(final EntityRenderersEvent.RegisterRenderers event) {
        // Every stand needs a renderer. JCraft's StandEntityRenderer draws the model, animations and skins
        // from assets/jcraft_eyes_of_the_past/geo, animations and textures, for example:
        // event.registerEntityRenderer(EntityTypeRegistry.HEROBRINE.get(),
        //         context -> new StandEntityRenderer<>(context, StandTypeRegistry.HEROBRINE.get()));
    }
}
