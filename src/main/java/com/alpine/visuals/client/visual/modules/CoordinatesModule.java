package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class CoordinatesModule extends VisualModule {
    public static boolean active = false;
    public final Setting nether;
    public final Setting chunk;

    public CoordinatesModule() {
        super("Coords", "XYZ + nether + chunk coords", Category.HUD);
        nether = addSetting("Nether", true);
        chunk = addSetting("Chunk", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
