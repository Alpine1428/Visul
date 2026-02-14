package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class InventoryBlurModule extends VisualModule {
    public static boolean active = false;
    public final Setting strength;

    public InventoryBlurModule() {
        super("Inv Blur", "Blur inventory background", Category.MISC);
        strength = addSetting("Strength", 5f, 1f, 20f);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
