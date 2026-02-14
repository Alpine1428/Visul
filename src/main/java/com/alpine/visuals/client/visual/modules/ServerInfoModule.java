package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class ServerInfoModule extends VisualModule {
    public static boolean active = false;
    public final Setting showip;
    public final Setting showtps;

    public ServerInfoModule() {
        super("Server Info", "Server IP, TPS, players", Category.HUD);
        showip = addSetting("Show IP", true);
        showtps = addSetting("Show TPS", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
