package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class BlockHighlightModule extends VisualModule {
    public static boolean active = false;
    public final Setting glow;
    public final Setting rainbow;

    public BlockHighlightModule() {
        super("Block Glow", "Beautiful glowing block selection", Category.RENDER);
        glow = addSetting("Intensity", 5, 1, 10);
        rainbow = addSetting("Rainbow", true);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
