package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class CompassModule extends VisualModule {
    public static boolean active = false;
    public final Setting width;

    public CompassModule() {
        super("Compass", "Direction bar", Category.HUD);
        width = addSetting("Width", 220f, 100f, 400f);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
