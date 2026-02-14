package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class WaypointsModule extends VisualModule {
    public static boolean active = false;
    public final Setting showdist;

    public WaypointsModule() {
        super("Waypoints", "Visual waypoint markers", Category.WORLD);
        showdist = addSetting("Show Dist", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
