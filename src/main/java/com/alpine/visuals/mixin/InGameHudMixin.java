package com.alpine.visuals.mixin;

import com.alpine.visuals.client.visual.modules.CustomCrosshairModule;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {
    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void onCross(DrawContext ctx, CallbackInfo ci) {
        if (CustomCrosshairModule.active) ci.cancel();
    }
}
