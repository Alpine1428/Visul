package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class InventoryBlurModule extends VisualModule {
    public static boolean active = false;

    public InventoryBlurModule() {
        super("Inv Blur", "Blur background when inventory open", Category.MISC);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
