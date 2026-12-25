package dwellingdepth.mixin;

import dwellingdepth.worldgen.terrain.NoiseChunkBiomeContext;
import dwellingdepth.worldgen.terrain.TerrainBiomeContext;

import net.minecraft.world.level.levelgen.NoiseChunk;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(NoiseChunk.class)
public abstract class NoiseChunkMixin implements NoiseChunkBiomeContext {

    @Unique
    private TerrainBiomeContext.Context dwellingdepth$context;

    @Override
    public TerrainBiomeContext.Context dwellingdepth$getContext() {
        return this.dwellingdepth$context;
    }

    @Override
    public void dwellingdepth$setContext(
            TerrainBiomeContext.Context context
    ) {
        this.dwellingdepth$context = context;
    }

    @Inject(
            method = "preliminarySurfaceLevel",
            at = @At("HEAD")
    )
    private void dwellingdepth$pushSurfaceContext(
            int x,
            int z,
            CallbackInfoReturnable<Integer> cir
    ) {
        if (this.dwellingdepth$context != null
                && this.dwellingdepth$context.enabled()) {
            TerrainBiomeContext.push(this.dwellingdepth$context);
        }
    }

    @Inject(
            method = "preliminarySurfaceLevel",
            at = @At("RETURN")
    )
    private void dwellingdepth$popSurfaceContext(
            int x,
            int z,
            CallbackInfoReturnable<Integer> cir
    ) {
        if (this.dwellingdepth$context != null
                && this.dwellingdepth$context.enabled()) {
            TerrainBiomeContext.pop();
        }
    }
}
