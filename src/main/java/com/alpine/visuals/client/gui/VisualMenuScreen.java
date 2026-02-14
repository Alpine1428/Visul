package com.alpine.visuals.client.gui;

import com.alpine.visuals.client.AlpineVisualsClient;
import com.alpine.visuals.client.render.RenderUtils;
import com.alpine.visuals.client.visual.VisualManager;
import com.alpine.visuals.client.visual.VisualModule;
import com.alpine.visuals.client.visual.VisualModule.Category;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import java.util.List;

public class VisualMenuScreen extends Screen {
    private VisualManager vm;
    private Category cat = Category.RENDER;
    private float openAnim = 0, scroll = 0, tScroll = 0;
    private static final int PW = 400, PH = 340, TH = 30, MH = 48, PAD = 10;

    public VisualMenuScreen() { super(Text.literal("Alpine Visuals")); }

    @Override
    protected void init() {
        vm = AlpineVisualsClient.getInstance().getVisualManager();
        openAnim = 0;
    }

    @Override
    public void render(DrawContext ctx, int mx, int my, float delta) {
        openAnim += (1f - openAnim) * 0.1f;
        scroll += (tScroll - scroll) * 0.2f;
        int a = (int)(Math.min(openAnim, 1f) * 255);
        ctx.fill(0, 0, width, height, RenderUtils.withAlpha(0, (int)(a * 0.6f)));
        int px = (width - PW) / 2, py = (height - PH) / 2;
        RenderUtils.drawGlassPanel(ctx, px, py, PW, PH, a);
        drawTitle(ctx, px, py, PW, a);
        drawTabs(ctx, px, py + 32, PW, mx, my, a);
        int cy = py + TH + 42, ch = PH - TH - 56;
        ctx.enableScissor(px, cy, px + PW, cy + ch);
        List<VisualModule> mods = vm.getModulesByCategory(cat);
        for (int i = 0; i < mods.size(); i++) {
            int iy = cy + i * (MH + 3) + (int) scroll;
            if (iy + MH > cy - 5 && iy < cy + ch + 5)
                drawModule(ctx, px + PAD, iy, PW - PAD * 2, MH, mods.get(i), mx, my, a, i);
        }
        ctx.disableScissor();
        String h = "RIGHT SHIFT: Close | Click: Toggle | Scroll: Navigate";
        ctx.drawText(textRenderer, h, px + (PW - textRenderer.getWidth(h)) / 2, py + PH - 13,
            RenderUtils.withAlpha(0x555555, a), false);
        super.render(ctx, mx, my, delta);
    }

    private void drawTitle(DrawContext ctx, int x, int y, int w, int a) {
        String t = "ALPINE VISUALS";
        int tw = textRenderer.getWidth(t);
        int tc = RenderUtils.rainbowColor(0, 0.4f, 1f);
        ctx.drawText(textRenderer, t, x + (w - tw) / 2, y + 6, RenderUtils.withAlpha(tc & 0xFFFFFF, a), true);
        String sub = "v3.0 - Glass Edition";
        int sw = textRenderer.getWidth(sub);
        ctx.drawText(textRenderer, sub, x + (w - sw) / 2, y + 18, RenderUtils.withAlpha(0x555577, a), false);
        int ly = y + 30;
        for (int i = 0; i < w - 20; i++) {
            float p = (float) i / (w - 20);
            int lc = RenderUtils.rainbowColor((long)(p * 2000), 0.5f, 0.6f);
            float e = Math.min(p * 12, (1 - p) * 12);
            ctx.fill(x + 10 + i, ly, x + 11 + i, ly + 1, RenderUtils.withAlpha(lc, (int)(a * Math.min(e, 1f) * 0.6f)));
        }
    }

    private void drawTabs(DrawContext ctx, int px, int ty, int pw, int mx, int my, int a) {
        Category[] cs = Category.values();
        int tw = (pw - PAD * 2) / cs.length;
        for (int i = 0; i < cs.length; i++) {
            Category c = cs[i];
            int tx = px + PAD + i * tw, w = tw - 3;
            boolean hov = mx >= tx && mx < tx + w && my >= ty && my < ty + TH;
            boolean sel = c == cat;
            int bg;
            if (sel) bg = RenderUtils.withAlpha(c.color & 0xFFFFFF, (int)(a * 0.2f));
            else if (hov) bg = RenderUtils.withAlpha(0xFFFFFF, (int)(a * 0.06f));
            else bg = RenderUtils.withAlpha(0xFFFFFF, (int)(a * 0.02f));
            RenderUtils.drawRoundedRect(ctx, tx, ty + 2, w, TH - 4, 5, bg);
            if (sel) {
                float pls = (float)(Math.sin(System.currentTimeMillis() / 400.0) * 0.3 + 0.7);
                ctx.fill(tx + 6, ty + TH - 4, tx + w - 6, ty + TH - 2, RenderUtils.withAlpha(c.color, (int)(a * pls)));
                RenderUtils.drawGlowOutline(ctx, tx, ty + 2, w, TH - 4, RenderUtils.withAlpha(c.color, (int)(a * 0.1f)), 2);
            }
            String n = c.displayName;
            ctx.drawText(textRenderer, n, tx + (w - textRenderer.getWidth(n)) / 2, ty + 8,
                RenderUtils.withAlpha((sel ? c.color : hov ? 0xBBBBBB : 0x777777) & 0xFFFFFF, a), sel);
        }
    }

    private void drawModule(DrawContext ctx, int x, int y, int w, int h, VisualModule m, int mx, int my, int a, int idx) {
        boolean hov = mx >= x && mx < x + w && my >= y && my < y + h;
        boolean en = m.isEnabled();
        int cc = m.getCategory().color;
        int bg;
        if (en) bg = RenderUtils.withAlpha(cc & 0xFFFFFF, (int)(a * 0.1f));
        else if (hov) bg = RenderUtils.withAlpha(0xFFFFFF, (int)(a * 0.05f));
        else bg = RenderUtils.withAlpha(0xFFFFFF, (int)(a * 0.02f));
        RenderUtils.drawRoundedRect(ctx, x, y, w, h, 5, bg);
        if (en) {
            float p = (float)(Math.sin(System.currentTimeMillis()/500.0+idx*0.5)*0.3+0.7);
            int bh = (int)(h * 0.6f);
            ctx.fill(x + 2, y + (h - bh) / 2, x + 5, y + (h + bh) / 2,
                RenderUtils.withAlpha(cc & 0xFFFFFF, (int)(a * p)));
        }
        if (hov) {
            int lw = (int)(w * 0.5f);
            ctx.fill(x + (w - lw) / 2, y + h - 1, x + (w + lw) / 2, y + h,
                RenderUtils.withAlpha(cc & 0xFFFFFF, (int)(a * 0.3f)));
        }
        ctx.fill(x + 7, y + 7, x + 10, y + 10, RenderUtils.withAlpha(cc & 0xFFFFFF, (int)(a * 0.5f)));
        ctx.drawText(textRenderer, m.getName(), x + 14, y + 6,
            RenderUtils.withAlpha(en ? 0xFFFFFF : 0xBBBBBB, a), en);
        String desc = m.getDescription();
        if (textRenderer.getWidth(desc) > w - 60) desc = desc.substring(0, Math.min(desc.length(), 30)) + "..";
        ctx.drawText(textRenderer, desc, x + 14, y + 18, RenderUtils.withAlpha(0x666666, (int)(a * 0.7f)), false);
        int sc = m.getSettings().size();
        if (sc > 0) ctx.drawText(textRenderer, sc + " settings", x + 14, y + 30,
            RenderUtils.withAlpha(0x444444, (int)(a * 0.5f)), false);
        int tw2 = 32, th2 = 16, tx = x + w - 44, ty = y + (h - th2) / 2;
        float ea = en ? 1f : 0f;
        int trackC = RenderUtils.interpolateColor(RenderUtils.withAlpha(0x1A1A2E, a), RenderUtils.withAlpha(cc & 0xFFFFFF, (int)(a*0.35f)), ea);
        RenderUtils.drawRoundedRect(ctx, tx, ty, tw2, th2, 8, trackC);
        int ks = 12, kx = tx + 2 + (int)((tw2 - ks - 4) * ea);
        int kc = RenderUtils.interpolateColor(RenderUtils.withAlpha(0x666666, a), RenderUtils.withAlpha(0xFFFFFF, a), ea);
        RenderUtils.drawRoundedRect(ctx, kx, ty + 2, ks, ks, 6, kc);
        if (ea > 0.5f) {
            RenderUtils.drawRoundedRect(ctx, kx - 1, ty + 1, ks + 2, ks + 2, 7,
                RenderUtils.withAlpha(cc & 0xFFFFFF, (int)((ea - 0.5f) * 2 * 40)));
        }
    }

    @Override
    public boolean mouseClicked(double mx, double my, int btn) {
        if (btn != 0) return super.mouseClicked(mx, my, btn);
        int px = (width - PW) / 2, py = (height - PH) / 2;
        int ty = py + 32;
        Category[] cs = Category.values();
        int tw = (PW - PAD * 2) / cs.length;
        for (int i = 0; i < cs.length; i++) {
            int tx = px + PAD + i * tw;
            if (mx >= tx && mx < tx + tw - 3 && my >= ty && my < ty + TH) {
                cat = cs[i]; scroll = 0; tScroll = 0; return true;
            }
        }
        int cy = py + TH + 42;
        List<VisualModule> mods = vm.getModulesByCategory(cat);
        for (int i = 0; i < mods.size(); i++) {
            int iy = cy + i * (MH + 3) + (int) scroll;
            if (mx >= px + PAD && mx < px + PW - PAD && my >= iy && my < iy + MH) {
                mods.get(i).toggle();
                AlpineVisualsClient.getInstance().getConfigManager().save(vm);
                return true;
            }
        }
        return super.mouseClicked(mx, my, btn);
    }

    @Override
    public boolean mouseScrolled(double mx, double my, double amt) {
        tScroll += (float)(amt * 35);
        int ch = PH - TH - 56;
        int total = vm.getModulesByCategory(cat).size() * (MH + 3);
        if (tScroll > 0) tScroll = 0;
        if (total > ch && tScroll < -(total - ch)) tScroll = -(total - ch);
        if (total <= ch) tScroll = 0;
        return true;
    }

    @Override public boolean shouldPause() { return false; }

    @Override
    public void close() {
        AlpineVisualsClient.getInstance().getConfigManager().save(vm);
        AlpineVisualsClient.getInstance().getConfigManager().savePositions(
            AlpineVisualsClient.getInstance().getDragManager());
        super.close();
    }
}
