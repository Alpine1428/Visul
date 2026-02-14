package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class ChatImprovModule extends VisualModule {
    public static boolean active = false;
    public final Setting timestamps;
    public final Setting infinite;

    public ChatImprovModule() {
        super("Chat+", "Better chat", Category.MISC);
        timestamps = addSetting("Timestamps", true);
        infinite = addSetting("Infinite", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
