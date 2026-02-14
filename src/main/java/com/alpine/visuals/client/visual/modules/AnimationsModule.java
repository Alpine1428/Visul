package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class AnimationsModule extends VisualModule {
    public static boolean active = false;
    public final Setting oldswing;
    public final Setting smoothsneak;

    public AnimationsModule() {
        super("Animations", "1.7 swing and smooth sneak", Category.MISC);
        oldswing = addSetting("Old Swing", true);
        smoothsneak = addSetting("Smooth Sneak", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
