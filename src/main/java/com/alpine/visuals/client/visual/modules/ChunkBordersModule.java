package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class ChunkBordersModule extends VisualModule {
    public static boolean active = false;
    public final Setting rainbow;

    public ChunkBordersModule() {
        super("Chunks", "Chunk boundary lines", Category.WORLD);
        rainbow = addSetting("Rainbow", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
