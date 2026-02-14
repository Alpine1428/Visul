package com.alpine.visuals.client.render;

import net.minecraft.client.gui.DrawContext;

public class RenderUtils {
    public static void drawGlassRect(DrawContext ctx, int x, int y, int w, int h, int alpha) {
        int bg = withAlpha(0x0C0C18, alpha);
        drawRoundedRect(ctx, x, y, w, h, 6, bg);
        int border = withAlpha(0x444466, (int)(alpha * 0.4f));
        drawOutline(ctx, x, y, w, h, border);
        int shine = withAlpha(0xFFFFFF, (int)(alpha * 0.06f));
        ctx.fill(x + 2, y + 1, x + w - 2, y + 2, shine);
        int innerGlow = withAlpha(0x6A5ACD, (int)(alpha * 0.05f));
        ctx.fillGradient(x + 1, y + 1, x + w - 1, y + h / 3, innerGlow, withAlpha(0x000000, 0));
    }

    public static void drawGlassPanel(DrawContext ctx, int x, int y, int w, int h, int alpha) {
        drawGlassRect(ctx, x, y, w, h, alpha);
        int accent = rainbowColor(0, 0.5f, 0.7f);
        ctx.fillGradient(x + 1, y + 1, x + w - 1, y + 3,
            withAlpha(accent, (int)(alpha * 0.6f)), withAlpha(accent, 0));
        drawGlowOutline(ctx, x, y, w, h, withAlpha(accent, (int)(alpha * 0.15f)), 4);
    }

    public static void drawRoundedRect(DrawContext ctx, int x, int y, int w, int h, int r, int c) {
        ctx.fill(x + r, y, x + w - r, y + h, c);
        ctx.fill(x, y + r, x + w, y + h - r, c);
        ctx.fill(x, y, x + r, y + r, c);
        ctx.fill(x + w - r, y, x + w, y + r, c);
        ctx.fill(x, y + h - r, x + r, y + h, c);
        ctx.fill(x + w - r, y + h - r, x + w, y + h, c);
    }

    public static void drawOutline(DrawContext ctx, int x, int y, int w, int h, int c) {
        ctx.fill(x, y, x + w, y + 1, c);
        ctx.fill(x, y + h - 1, x + w, y + h, c);
        ctx.fill(x, y, x + 1, y + h, c);
        ctx.fill(x + w - 1, y, x + w, y + h, c);
    }

    public static void drawGlowOutline(DrawContext ctx, int x, int y, int w, int h, int c, int s) {
        for (int i = s; i >= 0; i--) {
            int a = (int)(((float)(s - i) / s) * ((c >> 24) & 0xFF));
            drawOutline(ctx, x - i, y - i, w + i * 2, h + i * 2, (a << 24) | (c & 0xFFFFFF));
        }
    }

    public static void drawProgressBar(DrawContext ctx, int x, int y, int w, int h, float p, int bg, int fg) {
        drawRoundedRect(ctx, x, y, w, h, 2, bg);
        int bw = (int)(w * Math.max(0, Math.min(1, p)));
        if (bw > 0) drawRoundedRect(ctx, x, y, bw, h, 2, fg);
    }

    public static int interpolateColor(int c1, int c2, float f) {
        f = Math.max(0, Math.min(1, f));
        int a = (int)(((c1>>24)&0xFF) + (((c2>>24)&0xFF) - ((c1>>24)&0xFF)) * f);
        int r = (int)(((c1>>16)&0xFF) + (((c2>>16)&0xFF) - ((c1>>16)&0xFF)) * f);
        int g = (int)(((c1>>8)&0xFF) + (((c2>>8)&0xFF) - ((c1>>8)&0xFF)) * f);
        int b = (int)((c1&0xFF) + ((c2&0xFF) - (c1&0xFF)) * f);
        return (a<<24)|(r<<16)|(g<<8)|b;
    }

    public static int rainbowColor(long off, float s, float b) {
        float h = ((System.currentTimeMillis() + off) % 3000) / 3000f;
        return java.awt.Color.HSBtoRGB(h, s, b);
    }

    public static int pulseAlpha(float speed, int min, int max) {
        float p = (float)(Math.sin(System.currentTimeMillis() / (double)speed) * 0.5 + 0.5);
        return (int)(min + p * (max - min));
    }

    public static int withAlpha(int c, int a) {
        return (Math.max(0, Math.min(255, a)) << 24) | (c & 0xFFFFFF);
    }

    public static int healthColor(float hp, float max) {
        float p = hp / max;
        return p > 0.6f ? 0xFF00FF00 : p > 0.3f ? 0xFFFFFF00 : 0xFFFF0000;
    }
}
