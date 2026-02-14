package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class SneakAnimModule extends VisualModule {
    public static boolean active = false;
    public final Setting speed;

    public SneakAnimModule() {
        super("Sneak Anim", "Smooth sneak animation", Category.PLAYER);
        speed = addSetting("Speed", 0.3f, 0.05f, 1.0f);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
