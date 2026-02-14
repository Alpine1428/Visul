package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class NameTagsModule extends VisualModule {
    public static boolean active = false;
    public final Setting scale;
    public final Setting showhp;
    public final Setting showdist;

    public NameTagsModule() {
        super("Name Tags+", "Enhanced nametags", Category.RENDER);
        scale = addSetting("Scale", 1.5f, 0.5f, 3.0f);
        showhp = addSetting("Show HP", true);
        showdist = addSetting("Show Dist", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
