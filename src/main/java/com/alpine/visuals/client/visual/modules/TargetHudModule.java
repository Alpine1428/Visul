package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class TargetHudModule extends VisualModule {
    public static boolean active = false;
    public final Setting healthbar;
    public final Setting showarmor;

    public TargetHudModule() {
        super("Target HUD", "Entity info panel", Category.HUD);
        healthbar = addSetting("Health Bar", true);
        showarmor = addSetting("Show Armor", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
