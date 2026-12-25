package dwellingdepth.worldgen.terrain;

import java.util.ArrayDeque;
import java.util.Deque;

import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate;

public final class TerrainBiomeContext {
    private static final ThreadLocal<Deque<Context>> ACTIVE =
            ThreadLocal.withInitial(ArrayDeque::new);

    private TerrainBiomeContext() {}

    public record Context(
            BiomeSource source,
            Climate.Sampler sampler,
            boolean enabled
    ) {}

    public static void push(Context context) {
        ACTIVE.get().push(context);
    }

    public static void pop() {
        Deque<Context> stack = ACTIVE.get();

        if (!stack.isEmpty()) {
            stack.pop();
        }

        if (stack.isEmpty()) {
            ACTIVE.remove();
        }
    }

    public static Context current() {
        return ACTIVE.get().peek();
    }

    public static Context resolve(
            net.minecraft.world.level.levelgen.DensityFunction.FunctionContext context
    ) {
        if (context instanceof NoiseChunkBiomeContext access) {
            Context stored = access.dwellingdepth$getContext();

            if (stored != null) {
                return stored;
            }
        }

        return current();
    }
}
