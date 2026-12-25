package dwellingdepth.worldgen.terrain;

import com.mojang.serialization.MapCodec;

import dwellingdepth.worldgen.biome.DwellingDepthBiomes;
import net.minecraft.core.QuartPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.DensityFunction;

public record AbyssalBiomeGateDensityFunction()
        implements DensityFunction.SimpleFunction {

    public static final KeyDispatchDataCodec<AbyssalBiomeGateDensityFunction> CODEC =
            KeyDispatchDataCodec.of(
                    MapCodec.unit(AbyssalBiomeGateDensityFunction::new)
            );

    @Override
    public double compute(FunctionContext context) {
        TerrainBiomeContext.Context biomeContext =
                TerrainBiomeContext.resolve(context);

        if (biomeContext == null || !biomeContext.enabled()) {
            return 0.0;
        }

        int quartX = QuartPos.fromBlock(context.blockX());
        int quartY = QuartPos.fromBlock(context.blockY());
        int quartZ = QuartPos.fromBlock(context.blockZ());

        var biome = biomeContext.source().getNoiseBiome(
                quartX,
                quartY,
                quartZ,
                biomeContext.sampler()
        );

        if (!biome.unwrapKey()
                .map(DwellingDepthBiomes.ABYSSAL_WATERS::equals)
                .orElse(false)) {
            return 0.0;
        }

        // Full strength below Y=-24, smoothly fading out at Y=-16.
        return 1.0 - smoothstep(
                -24.0,
                -16.0,
                context.blockY()
        );
    }

    @Override
    public double minValue() {
        return 0.0;
    }

    @Override
    public double maxValue() {
        return 1.0;
    }

    @Override
    public KeyDispatchDataCodec<? extends DensityFunction> codec() {
        return CODEC;
    }

    private static double smoothstep(
            double edge0,
            double edge1,
            double value
    ) {
        double t = Math.max(
                0.0,
                Math.min(1.0, (value - edge0) / (edge1 - edge0))
        );

        return t * t * (3.0 - 2.0 * t);
    }
}
