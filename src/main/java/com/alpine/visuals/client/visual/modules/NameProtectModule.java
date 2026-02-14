package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class NameProtectModule extends VisualModule {
    public static boolean active = false;
    public final Setting enabled;

    public NameProtectModule() {
        super("Name Protect", "Hide your name", Category.MISC);
        enabled = addSetting("Enabled", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
