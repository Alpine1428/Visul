package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class ClockModule extends VisualModule {
    public static boolean active = false;
    public final Setting 24h;

    public ClockModule() {
        super("Clock", "Real time + in-game time", Category.HUD);
        24h = addSetting("24h", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
