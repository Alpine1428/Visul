package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class ScreenshotModule extends VisualModule {
    public static boolean active = false;
    public final Setting sound;
    public final Setting preview;

    public ScreenshotModule() {
        super("Screenshot+", "Enhanced screenshots", Category.MISC);
        sound = addSetting("Sound", true);
        preview = addSetting("Preview", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
