package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class ViewModel extends VisualModule {
    public static boolean active = false;
    public final Setting scale;
    public final Setting x;
    public final Setting y;
    public final Setting z;

    public ViewModel() {
        super("View Model", "Hand position + scale", Category.PLAYER);
        scale = addSetting("Scale", 1.0f, 0.5f, 2.0f);
        x = addSetting("X", 0.0f, -1.0f, 1.0f);
        y = addSetting("Y", 0.0f, -1.0f, 1.0f);
        z = addSetting("Z", 0.0f, -1.0f, 1.0f);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
