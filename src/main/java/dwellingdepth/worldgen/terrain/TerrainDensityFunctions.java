package dwellingdepth.worldgen.terrain;

import com.mojang.serialization.MapCodec;

import dwellingdepth.DwellingDepth;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.DensityFunctions;
import net.neoforged.neoforge.registries.RegisterEvent;

public final class TerrainDensityFunctions {

    private TerrainDensityFunctions() {}

    public static void register(RegisterEvent event) {
        event.register(Registries.DENSITY_FUNCTION_TYPE, registry -> {
            registry.register(
                    id("abyssal_basin_noise"),
                    BasinNoiseDensityFunction.CODEC.codec()
            );

            registry.register(
                    id("abyssal_biome_gate"),
                    AbyssalBiomeGateDensityFunction.CODEC.codec()
            );
        });
    }

    public static DensityFunction createOffset(
            long seed,
            boolean useNoiseChunkCaches
    ) {
        DensityFunction basin =
                new BasinNoiseDensityFunction(seed);

        DensityFunction gate =
                new AbyssalBiomeGateDensityFunction();

        if (useNoiseChunkCaches) {
            basin = DensityFunctions.cache2d(basin);
            gate = DensityFunctions.cacheAllInCell(gate);
        }

        return DensityFunctions.mul(
                DensityFunctions.constant(-0.35),
                DensityFunctions.mul(basin, gate)
        );
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(
                DwellingDepth.MODID,
                path
        );
    }
}
