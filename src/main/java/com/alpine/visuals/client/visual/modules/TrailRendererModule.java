package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class TrailRendererModule extends VisualModule {
    public static boolean active = false;
    public final Setting length;

    public TrailRendererModule() {
        super("Trail Render", "Smooth movement trail", Category.RENDER);
        length = addSetting("Length", 20f, 5f, 50f);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
