package com.alpine.visuals.mixin;

import com.alpine.visuals.client.visual.modules.ZoomModule;
import com.alpine.visuals.client.visual.modules.NoHurtCamModule;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void onFov(Camera c, float td, boolean ch, CallbackInfoReturnable<Double> cir) {
        if (ZoomModule.active && ZoomModule.zooming) cir.setReturnValue(cir.getReturnValue() / ZoomModule.zoomFactor);
    }
    @Inject(method = "tiltViewWhenHurt", at = @At("HEAD"), cancellable = true)
    private void onHurt(MatrixStack ms, float td, CallbackInfo ci) {
        if (NoHurtCamModule.active) ci.cancel();
    }
}
