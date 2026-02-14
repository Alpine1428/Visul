package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class ChamsModule extends VisualModule {
    public static boolean active = false;
    public final Setting red;
    public final Setting green;
    public final Setting blue;

    public ChamsModule() {
        super("Chams", "See entities through walls with color overlay", Category.RENDER);
        red = addSetting("Red", 0.5f, 0.0f, 1.0f);
        green = addSetting("Green", 0.2f, 0.0f, 1.0f);
        blue = addSetting("Blue", 0.8f, 0.0f, 1.0f);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
