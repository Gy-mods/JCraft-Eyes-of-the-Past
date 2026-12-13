package com.jcrafteyesofthepast.datagen;

import net.arna.jcraft.api.IAttackerType;
import net.arna.jcraft.api.attack.IAttacker;
import net.arna.jcraft.api.attack.MoveMap;
import net.arna.jcraft.api.attack.MoveSet;
import net.arna.jcraft.api.attack.enums.MoveClass;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.BiConsumer;

/**
 * Generates the moveset files of one stand. JCraft loads stand moves from data packs, so a stand
 * without these files has no moves.
 * <p>
 * Files go to {@code data/<namespace>/movesets/stand/<stand>/<move set>/<move class>/<move>.json},
 * the layout JCraft's moveset loader reads.
 *
 * @param <A> the stand entity class
 * @param <S> the stand's animation state enum
 */
public final class MoveSetProvider<A extends IAttacker<A, S>, S extends Enum<S>> extends CodecDataProvider<MoveMap.Entry<A, S>> {
    private final List<MoveSet<A, S>> moveSets;

    @SafeVarargs
    public MoveSetProvider(final PackOutput output, final Class<S> stateClass, final MoveSet<A, S> moveSet,
                           final MoveSet<A, S>... moreMoveSets) {
        super(output, "movesets", MoveMap.Entry.codecFor(stateClass), "JCraft: Eyes of the Past move sets of " + moveSet.getType().getId());
        this.moveSets = new ArrayList<>();
        this.moveSets.add(moveSet);
        this.moveSets.addAll(List.of(moreMoveSets));
    }

    @Override
    protected void configure(final BiConsumer<ResourceLocation, MoveMap.Entry<A, S>> consumer) {
        for (final MoveSet<A, S> set : moveSets) {
            final IAttackerType type = set.getType();
            final ResourceLocation base = type.getId().withPath(path -> type.kind() + "/" + path + "/" + set.getName());

            for (final Map.Entry<MoveClass, MoveMap.Entry<A, S>> entry : set.save().getEntries().entries()) {
                final String moveName = entry.getValue().getMove().getName().getString()
                        .toLowerCase(Locale.ROOT).replace(' ', '_').replaceAll("[^a-z0-9/._-]", "");
                consumer.accept(base.withPath(path -> path + "/" + entry.getKey().getName() + "/" + moveName), entry.getValue());
            }
        }
    }
}
