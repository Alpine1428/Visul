package com.alpine.visuals.client;

import com.alpine.visuals.client.visual.VisualManager;
import com.alpine.visuals.client.gui.VisualMenuScreen;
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
    private HudRenderer hudRenderer;
    private ConfigManager config;
    private DragManager dragManager;
    private boolean wasKey = false;

    @Override
    public void onInitializeClient() {
        instance = this;
        config = new ConfigManager();
        vm = new VisualManager();
        dragManager = new DragManager();
        hudRenderer = new HudRenderer(vm, dragManager);
        config.loadModules(vm);
        config.loadPositions(dragManager);

        ClientTickEvents.END_CLIENT_TICK.register(c -> {
            if (c.player == null) return;
            boolean k = GLFW.glfwGetKey(c.getWindow().getHandle(), GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
            if (k && !wasKey) c.setScreen(new VisualMenuScreen());
            wasKey = k;
            vm.tick(c);
        });
        HudRenderCallback.EVENT.register((ctx, td) -> hudRenderer.render(ctx, td));
        LOGGER.info("[Alpine Visuals] v3.0 Loaded!");
    }

    public static AlpineVisualsClient getInstance() { return instance; }
    public VisualManager getVisualManager() { return vm; }
    public ConfigManager getConfigManager() { return config; }
    public DragManager getDragManager() { return dragManager; }
}
