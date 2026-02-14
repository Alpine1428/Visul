package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;
import net.minecraft.client.MinecraftClient;

public class SpeedDisplayModule extends VisualModule {
    public static boolean active = false;
    public static double speed = 0;
    private double lx, lz;

    public SpeedDisplayModule() { super("Speed", "Movement speed display", Category.HUD); }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; speed = 0; }

    @Override
    public void onTick(MinecraftClient c) {
        if (c.player == null) return;
        double dx = c.player.getX() - lx, dz = c.player.getZ() - lz;
        speed = Math.sqrt(dx * dx + dz * dz) * 20;
        lx = c.player.getX(); lz = c.player.getZ();
    }
}
