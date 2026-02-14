package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class ScreenEffectsModule extends VisualModule {
    public static boolean active = false;
    public final Setting vignette;
    public final Setting scanlines;

    public ScreenEffectsModule() {
        super("Screen FX", "Vignette and film effects", Category.MISC);
        vignette = addSetting("Vignette", true);
        scanlines = addSetting("Scanlines", false);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
