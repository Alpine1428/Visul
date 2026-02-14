package com.alpine.visuals.mixin;

import com.alpine.visuals.client.visual.modules.NoFogModule;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.BackgroundRenderer;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BackgroundRenderer.class)
public class BackgroundRendererMixin {
    @Inject(method = "applyFog", at = @At("TAIL"))
    private static void onFog(Camera c, BackgroundRenderer.FogType ft, float vd, boolean th, float td, CallbackInfo ci) {
        if (NoFogModule.active) { RenderSystem.setShaderFogStart(Float.MAX_VALUE); RenderSystem.setShaderFogEnd(Float.MAX_VALUE); }
    }
}
