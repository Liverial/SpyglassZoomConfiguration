package dev.live.spyglasszoom.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class ZoomConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.DoubleValue ASTROLABE_FACTOR;
    public static final ModConfigSpec.DoubleValue SPYGLASS_FACTOR;
    public static final ModConfigSpec SPEC;

    static {
        BUILDER.push("zoom");
        ASTROLABE_FACTOR = BUILDER
                .comment("FOV factor while using the Astral Sorcery Astrolabe. Lower = more zoom. Vanilla-like strong zoom is around 0.2.")
                .defineInRange("astrolabeFactor", 0.45D, 0.01D, 1.0D);
        SPYGLASS_FACTOR = BUILDER
                .comment("Full-use FOV multiplier for a normal spyglass (vanilla is approximately 0.1). Lower = more zoom; higher = less zoom.")
                .defineInRange("spyglassFactor", 0.10D, 0.01D, 1.0D);
        BUILDER.pop();
        SPEC = BUILDER.build();
    }

    private ZoomConfig() {}
}
