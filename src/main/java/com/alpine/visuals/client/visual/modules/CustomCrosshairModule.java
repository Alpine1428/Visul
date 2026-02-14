package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class CustomCrosshairModule extends VisualModule {
    public static boolean active = false;
    public final Setting rainbow;
    public final Setting dynamicGap;
    public final Setting style;

    public CustomCrosshairModule() {
        super("Crosshair+", "Animated crosshair with styles", Category.RENDER);
        rainbow = addSetting("Rainbow", true);
        dynamicGap = addSetting("Dynamic Gap", true);
        style = addSetting("Style", 0, 0, 3);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
