package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class ItemModelModule extends VisualModule {
    public static boolean active = false;
    public final Setting scale;

    public ItemModelModule() {
        super("Item Model", "Custom held item size", Category.MISC);
        scale = addSetting("Scale", 1.0f, 0.5f, 2.0f);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
