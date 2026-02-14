package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class ArmorHudModule extends VisualModule {
    public static boolean active = false;
    public final Setting showpct;

    public ArmorHudModule() {
        super("Armor HUD", "Armor with durability bars", Category.HUD);
        showpct = addSetting("Show %", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
