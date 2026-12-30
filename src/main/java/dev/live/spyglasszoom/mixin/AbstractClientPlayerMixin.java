package dev.live.spyglasszoom.mixin;

import dev.live.spyglasszoom.config.ZoomConfig;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpyglassItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = AbstractClientPlayer.class, priority = 1100)
public abstract class AbstractClientPlayerMixin {
    private static final ResourceLocation ASTRAL_ASTROLABE = ResourceLocation.fromNamespaceAndPath("astralsorcery", "astrolabe");

    @Inject(method = "getFieldOfViewModifier", at = @At("RETURN"), cancellable = true)
    private void spyglasszoomconfiguration$applyConfiguredZoom(CallbackInfoReturnable<Float> cir) {
        AbstractClientPlayer player = (AbstractClientPlayer) (Object) this;
        if (!player.isUsingItem()) return;

        Item usedItem = player.getUseItem().getItem();
        if (!(usedItem instanceof SpyglassItem)) return;

        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(usedItem);
        // Astral Sorcery applies its Astrolabe FOV override through this method.
        // Vanilla spyglass zoom is handled separately in GameRenderer#getFov.
        if (ASTRAL_ASTROLABE.equals(itemId)) {
            cir.setReturnValue(ZoomConfig.ASTROLABE_FACTOR.get().floatValue());
        }
    }
}
