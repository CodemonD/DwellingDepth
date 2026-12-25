package dwellingdepth.worldgen.terrain;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.world.level.levelgen.DensityFunction;

public record BasinNoiseDensityFunction(long seed)
        implements DensityFunction.SimpleFunction {

    public static final KeyDispatchDataCodec<BasinNoiseDensityFunction> CODEC =
            KeyDispatchDataCodec.of(
                    RecordCodecBuilder.mapCodec(instance ->
                            instance.group(
                                    Codec.LONG.fieldOf("seed")
                                            .forGetter(BasinNoiseDensityFunction::seed)
                            ).apply(instance, BasinNoiseDensityFunction::new)
                    )
            );

    @Override
    public double compute(FunctionContext context) {
        TerrainBiomeContext.Context biomeContext =
                TerrainBiomeContext.resolve(context);

        if (biomeContext == null || !biomeContext.enabled()) {
            return 0.0;
        }

        double x = context.blockX();
        double z = context.blockZ();

        double broad = valueNoise(x / 320.0, z / 320.0, seed);
        double medium = valueNoise(
                x / 144.0,
                z / 144.0,
                seed ^ 0x9E3779B97F4A7C15L
        );

        double field = broad * 0.72 + medium * 0.28;

        return smoothstep(-0.18, 0.42, field);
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

    private static double valueNoise(double x, double z, long seed) {
        int x0 = (int) Math.floor(x);
        int z0 = (int) Math.floor(z);

        double tx = smooth(x - x0);
        double tz = smooth(z - z0);

        double a = hash(x0, z0, seed);
        double b = hash(x0 + 1, z0, seed);
        double c = hash(x0, z0 + 1, seed);
        double d = hash(x0 + 1, z0 + 1, seed);

        double top = lerp(a, b, tx);
        double bottom = lerp(c, d, tx);

        return lerp(top, bottom, tz);
    }

    private static double hash(int x, int z, long seed) {
        long h = seed
                ^ ((long) x * 0x9E3779B97F4A7C15L)
                ^ ((long) z * 0xC2B2AE3D27D4EB4FL);

        h = (h ^ (h >>> 30)) * 0xBF58476D1CE4E5B9L;
        h = (h ^ (h >>> 27)) * 0x94D049BB133111EBL;
        h ^= h >>> 31;

        return ((h >>> 11) * 0x1.0p-53) * 2.0 - 1.0;
    }

    private static double smooth(double value) {
        return value * value * (3.0 - 2.0 * value);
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

    private static double lerp(double a, double b, double t) {
        return a + (b - a) * t;
    }
}