package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class ChatImprovModule extends VisualModule {
    public static boolean active = false;
    public final Setting timestamps;
    public final Setting infinitescroll;

    public ChatImprovModule() {
        super("Chat+", "Better chat with timestamps", Category.MISC);
        timestamps = addSetting("Timestamps", true);
        infinitescroll = addSetting("Infinite Scroll", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
