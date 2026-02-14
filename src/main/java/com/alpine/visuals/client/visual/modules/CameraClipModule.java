package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;

public class CameraClipModule extends VisualModule {
    public static boolean active = false;

    public CameraClipModule() {
        super("No Clip Cam", "Camera goes through walls", Category.PLAYER);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }
}
