package dev.live.spyglasszoom;

import dev.live.spyglasszoom.config.ZoomConfig;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;

@Mod(SpyglassZoomConfiguration.MOD_ID)
public final class SpyglassZoomConfiguration {
    public static final String MOD_ID = "spyglasszoomconfiguration";

    public SpyglassZoomConfiguration(ModContainer container) {
        container.registerConfig(ModConfig.Type.CLIENT, ZoomConfig.SPEC);
    }
}
