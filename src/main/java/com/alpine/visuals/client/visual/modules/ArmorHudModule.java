package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class ArmorHudModule extends VisualModule {
    public static boolean active = false;
    public final Setting showpct;
    public final Setting horizontal;

    public ArmorHudModule() {
        super("Armor HUD", "Armor + durability", Category.HUD);
        showpct = addSetting("Show %", true);
        horizontal = addSetting("Horizontal", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
