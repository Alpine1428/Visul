package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class KeystrokesModule extends VisualModule {
    public static boolean active = false;
    public final Setting mouse;
    public final Setting space;
    public final Setting rainbow;

    public KeystrokesModule() {
        super("Keystrokes", "WASD + mouse buttons display", Category.HUD);
        mouse = addSetting("Mouse", true);
        space = addSetting("Space", true);
        rainbow = addSetting("Rainbow", false);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
