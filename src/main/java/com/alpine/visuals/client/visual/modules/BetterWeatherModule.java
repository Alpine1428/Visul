package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class BetterWeatherModule extends VisualModule {
    public static boolean active = false;
    public final Setting density;

    public BetterWeatherModule() {
        super("Weather+", "Enhanced rain and snow particles", Category.WORLD);
        density = addSetting("Density", 2.0f, 0.5f, 5.0f);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
