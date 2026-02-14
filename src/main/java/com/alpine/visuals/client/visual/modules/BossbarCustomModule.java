package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class BossbarCustomModule extends VisualModule {
    public static boolean active = false;
    public final Setting rainbow;
    public final Setting minimal;

    public BossbarCustomModule() {
        super("Bossbar+", "Customizable boss bar style", Category.MISC);
        rainbow = addSetting("Rainbow", false);
        minimal = addSetting("Minimal", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
