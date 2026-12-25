package dwellingdepth.mixin;

import dwellingdepth.worldgen.terrain.TerrainDensityFunctions;

import net.minecraft.core.HolderGetter;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.DensityFunctions;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseRouter;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RandomState.class)
public abstract class RandomStateMixin {

    @Shadow
    @Final
    @Mutable
    private NoiseRouter router;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void dwellingdepth$applyTerrainShape(
            NoiseGeneratorSettings settings,
            HolderGetter<NormalNoise.NoiseParameters> noiseParameters,
            long seed,
            CallbackInfo ci
    ) {
        NoiseRouter original = this.router;

        DensityFunction surfaceOffset =
                TerrainDensityFunctions.createOffset(seed, false);

        DensityFunction terrainOffset =
                TerrainDensityFunctions.createOffset(seed, true);

        this.router = new NoiseRouter(
                original.barrierNoise(),
                original.fluidLevelFloodednessNoise(),
                original.fluidLevelSpreadNoise(),
                original.lavaNoise(),
                original.temperature(),
                original.vegetation(),
                original.continents(),
                original.erosion(),
                original.depth(),
                original.ridges(),
                DensityFunctions.add(
                        original.initialDensityWithoutJaggedness(),
                        surfaceOffset
                ),
                DensityFunctions.add(
                        original.finalDensity(),
                        terrainOffset
                ),
                original.veinToggle(),
                original.veinRidged(),
                original.veinGap()
        );
    }
}
