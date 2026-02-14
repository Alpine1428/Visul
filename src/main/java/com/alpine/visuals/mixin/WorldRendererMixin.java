package com.alpine.visuals.mixin;

import com.alpine.visuals.client.visual.modules.TimeChangerModule;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin {
    @Shadow private ClientWorld world;
    @Inject(method = "render", at = @At("HEAD"))
    private void onRender(MatrixStack ms, float td, long lt, boolean rb, Camera c,
        GameRenderer gr, LightmapTextureManager lm, Matrix4f p, CallbackInfo ci) {
        if (TimeChangerModule.active && world != null) world.setTimeOfDay(TimeChangerModule.clientTime);
    }
}
