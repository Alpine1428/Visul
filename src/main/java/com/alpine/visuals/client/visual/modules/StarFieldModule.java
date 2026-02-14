package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class StarFieldModule extends VisualModule {
    public static boolean active = false;
    public final Setting brightness;

    public StarFieldModule() {
        super("Stars+", "More visible stars at night", Category.WORLD);
        brightness = addSetting("Brightness", 1.5f, 0.5f, 3.0f);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
