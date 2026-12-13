package com.jcrafteyesofthepast.common.register;

import com.jcrafteyesofthepast.JCraftEyesOfThePast;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.arna.jcraft.api.stand.StandEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.Level;

import java.util.function.Function;

/**
 * Entity types of the addon. A stand is an entity, so every stand needs an entry here
 * and a matching one in {@link StandTypeRegistry}.
 */
public final class EntityTypeRegistry {
    public static final DeferredRegister<EntityType<?>> REGISTRY =
            DeferredRegister.create(JCraftEyesOfThePast.MOD_ID, Registries.ENTITY_TYPE);

    // Stands go here, for example:
    // public static final RegistrySupplier<EntityType<HerobrineEntity>> HEROBRINE =
    //         stand("herobrine", HerobrineEntity::new, 0.6f, 1.8f);

    private EntityTypeRegistry() {
    }

    /**
     * Registers the entity type of a stand.
     *
     * @param width  hitbox width in blocks (JCraft's humanoid stands use 0.6)
     * @param height hitbox height in blocks (JCraft's humanoid stands use 1.8)
     */
    private static <T extends StandEntity<?, ?>> RegistrySupplier<EntityType<T>> stand(
            final String name, final Function<Level, T> factory, final float width, final float height) {
        return REGISTRY.register(name, () -> EntityType.Builder.<T>of((type, level) -> factory.apply(level), MobCategory.CREATURE)
                .sized(width, height)
                .build(JCraftEyesOfThePast.id(name).toString()));
    }

    /**
     * Stands are living entities, so each one needs attributes. Called once from the mod constructor.
     */
    public static void registerAttributes() {
        // dev.architectury.registry.level.entity.EntityAttributeRegistry
        //         .register(HEROBRINE, HerobrineEntity::createMobAttributes);
    }
}
