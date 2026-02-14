package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class SessionInfoModule extends VisualModule {
    public static boolean active = false;

    public SessionInfoModule() {
        super("Session", "Play time and session stats", Category.HUD);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
