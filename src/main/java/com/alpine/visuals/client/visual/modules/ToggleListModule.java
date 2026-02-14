package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class ToggleListModule extends VisualModule {
    public static boolean active = false;
    public final Setting rainbow;
    public final Setting background;

    public ToggleListModule() {
        super("Toggles", "Show all enabled modules", Category.HUD);
        rainbow = addSetting("Rainbow", true);
        background = addSetting("Background", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
