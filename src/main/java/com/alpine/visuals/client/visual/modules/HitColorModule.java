package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class HitColorModule extends VisualModule {
    public static boolean active = false;
    public final Setting red;
    public final Setting green;
    public final Setting blue;
    public final Setting alpha;

    public HitColorModule() {
        super("Hit Color", "Custom damage flash color", Category.RENDER);
        red = addSetting("Red", 1.0f, 0.0f, 1.0f);
        green = addSetting("Green", 0.0f, 0.0f, 1.0f);
        blue = addSetting("Blue", 0.0f, 0.0f, 1.0f);
        alpha = addSetting("Alpha", 0.4f, 0.1f, 1.0f);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
