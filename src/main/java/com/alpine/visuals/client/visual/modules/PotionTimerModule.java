package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class PotionTimerModule extends VisualModule {
    public static boolean active = false;
    public final Setting flashexpire;

    public PotionTimerModule() {
        super("Potions", "Effect timers", Category.HUD);
        flashexpire = addSetting("Flash Expire", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
