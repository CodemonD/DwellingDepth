package dwellingdepth.mixin;

import dwellingdepth.worldgen.biome.DwellingDepthBiomes;
import dwellingdepth.worldgen.terrain.NoiseChunkBiomeContext;
import dwellingdepth.worldgen.terrain.TerrainBiomeContext;

import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.StructureManager;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(NoiseBasedChunkGenerator.class)
public abstract class NoiseBasedChunkGeneratorMixin {

    @Inject(
            method = "createNoiseChunk",
            at = @At("HEAD")
    )
    private void dwellingdepth$beginBiomeContext(
            ChunkAccess chunk,
            StructureManager structureManager,
            Blender blender,
            RandomState random,
            CallbackInfoReturnable<NoiseChunk> cir
    ) {
        NoiseBasedChunkGenerator generator =
                (NoiseBasedChunkGenerator) (Object) this;

        var source = generator.getBiomeSource();

        boolean enabled = source.possibleBiomes().stream()
                .anyMatch(holder -> holder.unwrapKey()
                        .map(DwellingDepthBiomes.ABYSSAL_WATERS::equals)
                        .orElse(false));

        TerrainBiomeContext.push(
                new TerrainBiomeContext.Context(
                        source,
                        random.sampler(),
                        enabled
                )
        );
    }

    @Inject(
            method = "createNoiseChunk",
            at = @At("RETURN")
    )
    private void dwellingdepth$attachBiomeContext(
            ChunkAccess chunk,
            StructureManager structureManager,
            Blender blender,
            RandomState random,
            CallbackInfoReturnable<NoiseChunk> cir
    ) {
        TerrainBiomeContext.Context context =
                TerrainBiomeContext.current();

        ((NoiseChunkBiomeContext) (Object) cir.getReturnValue())
                .dwellingdepth$setContext(context);

        TerrainBiomeContext.pop();
    }
}
