package com.alpine.visuals.mixin;
import com.alpine.visuals.client.visual.modules.FullbrightModule;
import net.minecraft.client.render.LightmapTextureManager; import net.minecraft.world.dimension.DimensionType;
import org.spongepowered.asm.mixin.Mixin; import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
@Mixin(LightmapTextureManager.class)
public class LightmapTextureManagerMixin {
    @Inject(method="getBrightness",at=@At("RETURN"),cancellable=true)
    private static void onB(DimensionType t,int l,CallbackInfoReturnable<Float> c){if(FullbrightModule.active)c.setReturnValue(1.0f);}
}
