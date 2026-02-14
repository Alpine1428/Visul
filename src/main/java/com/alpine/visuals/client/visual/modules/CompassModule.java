package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class CompassModule extends VisualModule {
    public static boolean active = false;

    public CompassModule() {
        super("Compass", "Direction compass bar", Category.HUD);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
