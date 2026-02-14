package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class FogColorModule extends VisualModule {
    public static boolean active = false;
    public final Setting red;
    public final Setting green;
    public final Setting blue;

    public FogColorModule() {
        super("Fog Color", "Custom fog color", Category.WORLD);
        red = addSetting("Red", 0.5f, 0.0f, 1.0f);
        green = addSetting("Green", 0.6f, 0.0f, 1.0f);
        blue = addSetting("Blue", 0.8f, 0.0f, 1.0f);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
