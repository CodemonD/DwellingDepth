package dwellingdepth.worldgen.biome;

import com.mojang.serialization.MapCodec;
import com.teamabnormals.blueprint.core.registry.BlueprintBiomes;
import com.teamabnormals.blueprint.core.util.BiomeUtil;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;

import java.util.Set;

public class DwellingDepthBiomeProvider implements BiomeUtil.ModdedBiomeProvider {

    public static final MapCodec<DwellingDepthBiomeProvider> CODEC =
            MapCodec.unit(new DwellingDepthBiomeProvider());

    private static final Set<ResourceKey<Biome>> ELIGIBLE_BIOMES = Set.of(
            Biomes.DEEP_OCEAN,
            Biomes.DEEP_COLD_OCEAN,
            Biomes.DEEP_FROZEN_OCEAN
    );

    @Override
    public Holder<Biome> getNoiseBiome(
            int x, int y, int z,
            BiomeUtil.ScopedDensityFunctionContext context,
            BiomeSource original,
            Registry<Biome> registry
    ) {
        Holder<Biome> originalBiome =
                context.getOriginalBiome(x, y, z, original);

        ResourceKey<Biome> originalKey =
                originalBiome.unwrapKey().orElse(null);

        if (originalKey == null || !ELIGIBLE_BIOMES.contains(originalKey)) {
            return registry.getHolderOrThrow(
                    BlueprintBiomes.ORIGINAL_SOURCE_MARKER
            );
        }

        if (y < -4) {
            return registry.getHolderOrThrow(
                    DwellingDepthBiomes.ABYSSAL_WATERS
            );
        }

        if (y >= -4 && y < 4) {
            return registry.getHolderOrThrow(
                    DwellingDepthBiomes.MIDNIGHT_WATERS
            );
        }

        if (y >= 4 && y <= 9) {
            return registry.getHolderOrThrow(
                    DwellingDepthBiomes.TWILIGHT_WATERS
            );
        }

        return registry.getHolderOrThrow(BlueprintBiomes.ORIGINAL_SOURCE_MARKER);
    }

    @Override
    @Deprecated
    public Holder<Biome> getNoiseBiome(
            int x, int y, int z,
            Climate.Sampler sampler,
            BiomeSource original,
            Registry<Biome> registry
    ) {
        Holder<Biome> originalBiome =
                original.getNoiseBiome(x, y, z, sampler);

        ResourceKey<Biome> originalKey =
                originalBiome.unwrapKey().orElse(null);

        if (originalKey != null && ELIGIBLE_BIOMES.contains(originalKey)) {
            return registry.getHolderOrThrow(DwellingDepthBiomes.TWILIGHT_WATERS);
        }

        return registry.getHolderOrThrow(BlueprintBiomes.ORIGINAL_SOURCE_MARKER);
    }

    @Override
    public Set<Holder<Biome>> getAdditionalPossibleBiomes(Registry<Biome> registry) {
        return Set.of(
                registry.getHolderOrThrow(DwellingDepthBiomes.TWILIGHT_WATERS),
                registry.getHolderOrThrow(DwellingDepthBiomes.MIDNIGHT_WATERS),
                registry.getHolderOrThrow(DwellingDepthBiomes.ABYSSAL_WATERS)
        );
    }

    @Override
    public MapCodec<? extends BiomeUtil.ModdedBiomeProvider> codec() {
        return CODEC;
    }
}


