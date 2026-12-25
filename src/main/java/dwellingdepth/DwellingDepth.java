
package dwellingdepth;

import com.teamabnormals.blueprint.core.util.BiomeUtil;
import dwellingdepth.worldgen.biome.DwellingDepthBiomeProvider;
import dwellingdepth.worldgen.terrain.TerrainDensityFunctions;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(DwellingDepth.MODID)
public class DwellingDepth {

    public static final String MODID = "dwellingdepth";
    public static final Logger LOGGER = LogUtils.getLogger();

    public DwellingDepth(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        BiomeUtil.registerBiomeProvider(
                ResourceLocation.fromNamespaceAndPath(MODID, "twilight_regions"),
                DwellingDepthBiomeProvider.CODEC
        );

        modEventBus.addListener(TerrainDensityFunctions::register);

        LOGGER.info("Dwelling Depth initialized.");
    }
}

