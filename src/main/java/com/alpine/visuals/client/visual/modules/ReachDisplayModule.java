package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class ReachDisplayModule extends VisualModule {
    public static boolean active = false;

    public ReachDisplayModule() {
        super("Reach", "Hit distance display", Category.HUD);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
