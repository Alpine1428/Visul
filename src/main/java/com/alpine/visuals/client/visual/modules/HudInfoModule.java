package com.alpine.visuals.client.visual.modules;
import com.alpine.visuals.client.visual.VisualModule;
public class HudInfoModule extends VisualModule {
    public static boolean active = false;
    public HudInfoModule() {
        super("HUD Info", "FPS, ping, biome, direction", Category.HUD);
        addSetting("Show FPS", true); addSetting("Show Ping", true);
        addSetting("Show Biome", true); addSetting("Show Server", true);
        setEnabled(true);
    }
    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
