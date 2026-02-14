package com.alpine.visuals.client;

import com.alpine.visuals.client.visual.VisualManager;
import com.alpine.visuals.client.gui.VisualMenuScreen;
import com.alpine.visuals.client.gui.DragEditorScreen;
import com.alpine.visuals.client.render.HudRenderer;
import com.alpine.visuals.client.util.ConfigManager;
import com.alpine.visuals.client.util.DragManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AlpineVisualsClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("alpinevisuals");
    private static AlpineVisualsClient instance;
    private VisualManager vm;
    private HudRenderer hr;
    private ConfigManager cfg;
    private DragManager dm;
    private boolean wasRShift = false, wasRCtrl = false;

    @Override
    public void onInitializeClient() {
        instance = this;
        cfg = new ConfigManager();
        vm = new VisualManager();
        dm = new DragManager();
        hr = new HudRenderer(vm, dm);
        cfg.loadModules(vm);
        cfg.loadPositions(dm);
        ClientTickEvents.END_CLIENT_TICK.register(c -> {
            if (c.player == null) return;
            long h = c.getWindow().getHandle();
            boolean rs = GLFW.glfwGetKey(h, GLFW.GLFW_KEY_RIGHT_SHIFT) == 1;
            boolean rc = GLFW.glfwGetKey(h, GLFW.GLFW_KEY_RIGHT_CONTROL) == 1;
            if (rs && !wasRShift) c.setScreen(new VisualMenuScreen());
            if (rc && !wasRCtrl) c.setScreen(new DragEditorScreen());
            wasRShift = rs;
            wasRCtrl = rc;
            vm.tick(c);
        });
        HudRenderCallback.EVENT.register((ctx, td) -> hr.render(ctx, td));
        LOGGER.info("[Alpine Visuals] v4.0 Loaded! RSHIFT=menu, RCTRL=drag editor");
    }
    public static AlpineVisualsClient getInstance() { return instance; }
    public VisualManager getVisualManager() { return vm; }
    public ConfigManager getConfigManager() { return cfg; }
    public DragManager getDragManager() { return dm; }
    public HudRenderer getHudRenderer() { return hr; }
}
