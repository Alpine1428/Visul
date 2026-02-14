package com.alpine.visuals.client.visual.modules;
import com.alpine.visuals.client.visual.VisualModule;
public class CustomCrosshairModule extends VisualModule {
    public static boolean active = false;
    public final Setting rainbow, dynamicGap, style, thickness;
    public CustomCrosshairModule() {
        super("Crosshair+", "Animated crosshair with multiple styles", Category.RENDER);
        rainbow = addSetting("Rainbow", true);
        dynamicGap = addSetting("Dynamic Gap", true);
        style = addSetting("Style", 0, 0, 4);
        thickness = addSetting("Thickness", 1, 1, 3);
    }
    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
