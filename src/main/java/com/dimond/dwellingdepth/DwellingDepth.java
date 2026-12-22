
package com.dimond.dwellingdepth;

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

        // Register the common configuration
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        LOGGER.info("Dwelling Depth initialized.");
    }
}

