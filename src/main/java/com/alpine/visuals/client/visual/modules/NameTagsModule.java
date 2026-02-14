package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class NameTagsModule extends VisualModule {
    public static boolean active = false;
    public final Setting scale;
    public final Setting showhealth;
    public final Setting showdist;

    public NameTagsModule() {
        super("Name Tags+", "Enhanced nametags with health & distance", Category.RENDER);
        scale = addSetting("Scale", 1.5f, 0.5f, 3.0f);
        showhealth = addSetting("Show Health", true);
        showdist = addSetting("Show Dist", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
