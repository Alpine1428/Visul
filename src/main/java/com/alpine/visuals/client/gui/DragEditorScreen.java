package com.alpine.visuals.client.gui;

import com.alpine.visuals.client.AlpineVisualsClient;
import com.alpine.visuals.client.render.HudRenderer;
import com.alpine.visuals.client.render.RenderUtils;
import com.alpine.visuals.client.util.DragManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import java.util.Map;

public class DragEditorScreen extends Screen {
    private final DragManager dm;
    private final HudRenderer hr;

    public DragEditorScreen() {
        super(Text.literal("Drag Editor"));
        dm = AlpineVisualsClient.getInstance().getDragManager();
        hr = new HudRenderer(AlpineVisualsClient.getInstance().getVisualManager(), dm);
    }

    @Override
    public void render(DrawContext ctx, int mx, int my, float delta) {
        ctx.fill(0, 0, width, height, 0x88000000);
        hr.render(ctx, delta);
        Map<String, int[]> sizes = hr.getElementSizes();
        for (Map.Entry<String, int[]> e : sizes.entrySet()) {
            int x = dm.getX(e.getKey()), y = dm.getY(e.getKey());
            int w = e.getValue()[0], h = e.getValue()[1];
            boolean hov = mx >= x && mx < x + w && my >= y && my < y + h;
            int bc = hov ? 0x6600FFFF : 0x33FFFFFF;
            RenderUtils.drawOutline(ctx, x - 1, y - 1, w + 2, h + 2, bc);
        }
        String hint = "Drag HUD elements to reposition | ESC to save & exit";
        int hw = textRenderer.getWidth(hint);
        RenderUtils.drawGlassRect(ctx, width / 2 - hw / 2 - 8, 6, hw + 16, 16, 200);
        ctx.drawText(textRenderer, hint, width / 2 - hw / 2, 10, 0xFFCCCCCC, true);
        super.render(ctx, mx, my, delta);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int btn) {
        if (btn == 0) {
            return dm.mousePressed((int) mx, (int) my, hr.getElementSizes());
        }
        return super.mouseClicked(mx, my, btn);
    }

    @Override
    public boolean mouseDragged(double mx, double my, int btn, double dx, double dy) {
        if (btn == 0 && dm.isDragging()) {
            dm.mouseDragged((int) mx, (int) my);
            return true;
        }
        return super.mouseDragged(mx, my, btn, dx, dy);
    }

    @Override
    public boolean mouseReleased(double mx, double my, int btn) {
        dm.mouseReleased();
        return super.mouseReleased(mx, my, btn);
    }

    @Override public boolean shouldPause() { return false; }

    @Override
    public void close() {
        AlpineVisualsClient.getInstance().getConfigManager().savePositions(dm);
        super.close();
    }
}
