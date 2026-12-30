package dev.live.spyglasszoom.mixin;

import dev.live.spyglasszoom.config.ZoomConfig;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpyglassItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Adjusts vanilla spyglass zoom without changing the Astrolabe's separate FOV path. */
@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    private static final ResourceLocation ASTRAL_ASTROLABE =
            ResourceLocation.fromNamespaceAndPath("astralsorcery", "astrolabe");
    private static final double VANILLA_FULL_ZOOM = 0.1D;

    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void spyglasszoomconfiguration$adjustSpyglassFov(
            Camera camera, float partialTick, boolean useFovSetting,
            CallbackInfoReturnable<Double> cir) {
        Player player = Minecraft.getInstance().player;
        if (player == null || !player.isUsingItem()) return;

        Item usedItem = player.getUseItem().getItem();
        if (!(usedItem instanceof SpyglassItem)) return;

        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(usedItem);
        if (ASTRAL_ASTROLABE.equals(itemId)) return;

        double configured = ZoomConfig.SPYGLASS_FACTOR.get();
        cir.setReturnValue(cir.getReturnValue() * (configured / VANILLA_FULL_ZOOM));
    }
}
