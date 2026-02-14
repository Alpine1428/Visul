package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class WaypointsModule extends VisualModule {
    public static boolean active = false;
    public final Setting showdist;
    public final Setting deathpoint;

    public WaypointsModule() {
        super("Waypoints", "Visual markers", Category.WORLD);
        showdist = addSetting("Show Dist", true);
        deathpoint = addSetting("Death Point", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
