package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class ScreenEffectsModule extends VisualModule {
    public static boolean active = false;
    public final Setting vignettestr;
    public final Setting scanlines;

    public ScreenEffectsModule() {
        super("Screen FX", "Vignette + film effects", Category.MISC);
        vignettestr = addSetting("Vignette Str", 0.8f, 0.0f, 2.0f);
        scanlines = addSetting("Scanlines", false);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
