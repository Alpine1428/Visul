package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class MemoryBarModule extends VisualModule {
    public static boolean active = false;

    public MemoryBarModule() {
        super("Memory", "RAM usage bar", Category.HUD);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
