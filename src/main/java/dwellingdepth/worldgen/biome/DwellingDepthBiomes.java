package dwellingdepth.worldgen.biome;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;

public final class DwellingDepthBiomes {

    public static final ResourceKey<Biome> TWILIGHT_WATERS =
            ResourceKey.create(
                    Registries.BIOME,
                    ResourceLocation.fromNamespaceAndPath(
                            "dwellingdepth",
                            "twilight_waters"
                    )
            );

    public static final ResourceKey<Biome> MIDNIGHT_WATERS =
            ResourceKey.create(
                    Registries.BIOME,
                    ResourceLocation.fromNamespaceAndPath(
                            "dwellingdepth",
                            "midnight_waters"
                    )
            );

    public static final ResourceKey<Biome> ABYSSAL_WATERS =
            ResourceKey.create(
                    Registries.BIOME,
                    ResourceLocation.fromNamespaceAndPath(
                            "dwellingdepth",
                            "abyssal_waters")
            );

    private DwellingDepthBiomes() {
    }
}