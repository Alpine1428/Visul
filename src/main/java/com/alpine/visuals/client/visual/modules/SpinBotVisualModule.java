package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;
import net.minecraft.client.MinecraftClient;

public class SpinBotVisualModule extends VisualModule {
    public static boolean active = false;
    public final Setting speed;
    private float angle = 0;

    public SpinBotVisualModule() {
        super("Spin", "Spin your character visually", Category.PLAYER);
        speed = addSetting("Speed", 5, 1, 20);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }

    @Override
    public void onTick(MinecraftClient c) {
        if (c.player == null) return;
        angle += speed.value;
        if (angle > 360) angle -= 360;
        c.player.setBodyYaw(angle);
        c.player.setHeadYaw(angle);
    }
}
