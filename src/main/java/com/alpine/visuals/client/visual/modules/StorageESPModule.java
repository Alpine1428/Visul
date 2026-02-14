package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class StorageESPModule extends VisualModule {
    public static boolean active = false;
    public final Setting chests;
    public final Setting enderchests;
    public final Setting shulkers;

    public StorageESPModule() {
        super("Storage ESP", "Highlight chests and containers", Category.RENDER);
        chests = addSetting("Chests", true);
        enderchests = addSetting("Ender Chests", true);
        shulkers = addSetting("Shulkers", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
