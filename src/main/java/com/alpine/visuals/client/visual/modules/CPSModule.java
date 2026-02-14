package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import java.util.ArrayList;
import java.util.List;

public class CPSModule extends VisualModule {
    public static boolean active = false;
    public static int leftCPS = 0, rightCPS = 0;
    private final List<Long> lc = new ArrayList<>(), rc = new ArrayList<>();
    private boolean wl = false, wr = false;

    public CPSModule() { super("CPS", "Clicks per second", Category.HUD); }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; leftCPS = 0; rightCPS = 0; }

    @Override
    public void onTick(MinecraftClient c) {
        if (c.getWindow() == null) return;
        long now = System.currentTimeMillis();
        long h = c.getWindow().getHandle();
        boolean l = GLFW.glfwGetMouseButton(h, 0) == 1;
        boolean r = GLFW.glfwGetMouseButton(h, 1) == 1;
        if (l && !wl) lc.add(now);
        if (r && !wr) rc.add(now);
        wl = l; wr = r;
        lc.removeIf(t -> now - t > 1000);
        rc.removeIf(t -> now - t > 1000);
        leftCPS = lc.size(); rightCPS = rc.size();
    }
}
