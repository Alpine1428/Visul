package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class TargetHudModule extends VisualModule {
    public static boolean active = false;
    public final Setting healthbar;

    public TargetHudModule() {
        super("Target HUD", "Info about looked-at entity", Category.HUD);
        healthbar = addSetting("Health Bar", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
