package com.alpine.visuals.client.visual.modules;
import com.alpine.visuals.client.visual.VisualModule;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
public class ZoomModule extends VisualModule {
    public static boolean active = false, zooming = false;
    public static double zoomFactor = 4.0;
    public final Setting factor, smooth;
    public ZoomModule() {
        super("Zoom", "Hold C to zoom", Category.PLAYER);
        factor = addSetting("Factor", 4.0f, 1.5f, 10.0f);
        smooth = addSetting("Smooth", 0.5f, 0.0f, 1.0f);
    }
    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; zooming = false; }
    @Override public void onTick(MinecraftClient c) {
        if (c.getWindow()==null) return;
        zooming = GLFW.glfwGetKey(c.getWindow().getHandle(), GLFW.GLFW_KEY_C)==1;
        zoomFactor = factor.value;
    }
}
