package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class ScoreboardCleanModule extends VisualModule {
    public static boolean active = false;
    public final Setting removenumbers;
    public final Setting hideheader;

    public ScoreboardCleanModule() {
        super("Scoreboard-", "Clean scoreboard", Category.MISC);
        removenumbers = addSetting("Remove Numbers", true);
        hideheader = addSetting("Hide Header", false);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
