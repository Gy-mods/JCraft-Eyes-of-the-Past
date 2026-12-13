package com.jcrafteyesofthepast.common.register;

import com.jcrafteyesofthepast.JCraftEyesOfThePast;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.arna.jcraft.api.JRegistries;
import net.arna.jcraft.api.stand.StandEntity;
import net.arna.jcraft.api.stand.StandType;
import net.minecraft.world.entity.EntityType;

import java.util.function.Supplier;

/**
 * Puts the addon's stands into JCraft's stand type registry. That is what makes JCraft treat an
 * entity as a stand: its moveset and stand data get loaded, and /stand commands can give it.
 */
public final class StandTypeRegistry {
    public static final DeferredRegister<StandType> REGISTRY =
            DeferredRegister.create(JCraftEyesOfThePast.MOD_ID, JRegistries.STAND_TYPE_REGISTRY_KEY);

    // Stands go here, for example:
    // public static final RegistrySupplier<StandType> HEROBRINE = stand("herobrine", EntityTypeRegistry.HEROBRINE);

    private StandTypeRegistry() {
    }

    private static RegistrySupplier<StandType> stand(final String name,
            final Supplier<? extends EntityType<? extends StandEntity<?, ?>>> entityType) {
        return REGISTRY.register(name, () -> StandType.of(JCraftEyesOfThePast.id(name), entityType));
    }
}
