package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class PacketCounterModule extends VisualModule {
    public static boolean active = false;

    public PacketCounterModule() {
        super("Packets", "Network packet counter", Category.HUD);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
