package com.alpine.visuals.client.render;

import com.alpine.visuals.client.visual.VisualManager;
import com.alpine.visuals.client.visual.VisualModule;
import com.alpine.visuals.client.visual.modules.*;
import com.alpine.visuals.client.util.DragManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class HudRenderer {
    private final VisualManager vm;
    private final DragManager dm;
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private final Map<String, int[]> elementSizes = new HashMap<>();

    public HudRenderer(VisualManager vm, DragManager dm) {
        this.vm = vm;
        this.dm = dm;
    }

    public Map<String, int[]> getElementSizes() { return elementSizes; }

    public void render(DrawContext ctx, float td) {
        if (mc.player == null || mc.options.hudHidden) return;
        int sw = mc.getWindow().getScaledWidth();
        int sh = mc.getWindow().getScaledHeight();

        renderWatermark(ctx, sw);
        renderModuleList(ctx, sw);

        if (HudInfoModule.active) renderInfo(ctx, sw, sh);
        if (CoordinatesModule.active) renderCoords(ctx, sw, sh);
        if (ArmorHudModule.active) renderArmor(ctx, sw, sh);
        if (CompassModule.active) renderCompass(ctx, sw);
        if (PotionTimerModule.active) renderPotions(ctx, sw, sh);
        if (CustomCrosshairModule.active) renderCrosshair(ctx, sw, sh);
        if (KeystrokesModule.active) renderKeys(ctx, sw, sh);
        if (SpeedDisplayModule.active) renderSpeed(ctx, sw, sh);
        if (ClockModule.active) renderClock(ctx, sw);
        if (CPSModule.active) renderCPS(ctx, sw, sh);
        if (TargetHudModule.active) renderTarget(ctx, sw, sh);
        if (MemoryBarModule.active) renderMemory(ctx, sw, sh);
        if (ScreenEffectsModule.active) renderScreenFX(ctx, sw, sh);
    }

    private void renderWatermark(DrawContext ctx, int sw) {
        dm.setDefault("watermark", 4, 4);
        int x = dm.getX("watermark"), y = dm.getY("watermark");
        String t = "Alpine Visuals";
        int tw = mc.textRenderer.getWidth(t) + mc.textRenderer.getWidth(" v3") + 14;
        RenderUtils.drawGlassRect(ctx, x, y, tw, 20, 220);
        for (int i = 0; i < tw - 4; i++) {
            float p = (float) i / (tw - 4);
            int c = RenderUtils.rainbowColor((long)(p * 2000), 0.7f, 0.9f);
            ctx.fill(x + 2 + i, y, x + 3 + i, y + 1, c);
        }
        int c1 = RenderUtils.rainbowColor(0, 0.5f, 1f);
        ctx.drawText(mc.textRenderer, t, x + 6, y + 6, c1, true);
        int tw2 = mc.textRenderer.getWidth(t);
        ctx.drawText(mc.textRenderer, " v3", x + 6 + tw2, y + 6, 0xFF666688, false);
        elementSizes.put("watermark", new int[]{tw, 20});
    }

    private void renderModuleList(DrawContext ctx, int sw) {
        dm.setDefault("modules", sw - 120, 4);
        int x = dm.getX("modules"), y = dm.getY("modules");
        int idx = 0;
        int maxW = 0;
        List<VisualModule> enabled = new ArrayList<>();
        for (VisualModule m : vm.getModules()) if (m.isEnabled()) enabled.add(m);
        for (VisualModule m : enabled) {
            int tw = mc.textRenderer.getWidth(m.getName());
            if (tw > maxW) maxW = tw;
        }
        int panelW = maxW + 20;
        int panelH = enabled.size() * 13 + 4;
        if (!enabled.isEmpty()) {
            RenderUtils.drawGlassRect(ctx, x, y, panelW, panelH, 180);
        }
        for (VisualModule m : enabled) {
            int rainbow = RenderUtils.rainbowColor(idx * 150L, 0.5f, 1f);
            ctx.fill(x + panelW - 2, y + 2 + idx * 13, x + panelW, y + 2 + idx * 13 + 11, rainbow);
            ctx.drawText(mc.textRenderer, m.getName(), x + 4, y + 4 + idx * 13, rainbow, true);
            idx++;
        }
        elementSizes.put("modules", new int[]{panelW, panelH});
    }

    private void renderInfo(DrawContext ctx, int sw, int sh) {
        dm.setDefault("info", 4, 30);
        int x = dm.getX("info"), y = dm.getY("info");
        int w = 130, h = 58;
        RenderUtils.drawGlassRect(ctx, x, y, w, h, 200);

        int fps = mc.getCurrentFps();
        int fpsC = fps > 60 ? 0xFF00FF88 : fps > 30 ? 0xFFFFFF00 : 0xFFFF4444;
        drawInfoLine(ctx, x + 6, y + 5, "FPS", String.valueOf(fps), fpsC);

        PlayerListEntry pe = mc.player.networkHandler != null ?
            mc.player.networkHandler.getPlayerListEntry(mc.player.getUuid()) : null;
        int ping = pe != null ? pe.getLatency() : -1;
        int pingC = ping < 50 ? 0xFF00FF00 : ping < 100 ? 0xFFFFFF00 : 0xFFFF0000;
        drawInfoLine(ctx, x + 6, y + 17, "Ping", ping >= 0 ? ping + "ms" : "N/A", pingC);

        String dir = getDir();
        drawInfoLine(ctx, x + 6, y + 29, "Dir", dir, 0xFFAAAAFF);

        if (mc.world != null) {
            String biome = mc.world.getBiome(mc.player.getBlockPos()).getKey()
                .map(k -> cap(k.getValue().getPath().replace("_", " "))).orElse("?");
            if (biome.length() > 14) biome = biome.substring(0, 14) + "..";
            drawInfoLine(ctx, x + 6, y + 41, "Biome", biome, 0xFF88DDAA);
        }
        elementSizes.put("info", new int[]{w, h});
    }

    private void drawInfoLine(DrawContext ctx, int x, int y, String l, String v, int vc) {
        ctx.drawText(mc.textRenderer, l + ": ", x, y, 0xFF888888, false);
        ctx.drawText(mc.textRenderer, v, x + mc.textRenderer.getWidth(l + ": "), y, vc, true);
    }

    private void renderCoords(DrawContext ctx, int sw, int sh) {
        dm.setDefault("coords", 4, sh - 58);
        int x = dm.getX("coords"), y = dm.getY("coords");
        int w = 170, h = 50;
        RenderUtils.drawGlassRect(ctx, x, y, w, h, 200);
        float hue = ((System.currentTimeMillis() % 5000) / 5000f);
        int c = java.awt.Color.HSBtoRGB(hue, 0.4f, 1f);
        String xyz = String.format("%.1f / %.1f / %.1f", mc.player.getX(), mc.player.getY(), mc.player.getZ());
        ctx.drawText(mc.textRenderer, "XYZ", x + 6, y + 5, 0xFF888888, false);
        ctx.drawText(mc.textRenderer, xyz, x + 6, y + 16, c, true);
        String nc = String.format("Nether: %.0f / %.0f", mc.player.getX()/8, mc.player.getZ()/8);
        ctx.drawText(mc.textRenderer, nc, x + 6, y + 28, 0xFFFF6666, true);
        String cc = String.format("Chunk: %d / %d", mc.player.getBlockPos().getX()>>4, mc.player.getBlockPos().getZ()>>4);
        ctx.drawText(mc.textRenderer, cc, x + 6, y + 39, 0xFF88AAFF, false);
        elementSizes.put("coords", new int[]{w, h});
    }

    private void renderArmor(DrawContext ctx, int sw, int sh) {
        dm.setDefault("armor", sw / 2 + 95, sh - 58);
        int bx = dm.getX("armor"), by = dm.getY("armor");
        int ix = bx, iy = by;
        for (int i = 3; i >= 0; i--) {
            ItemStack s = mc.player.getInventory().getArmorStack(i);
            if (!s.isEmpty()) {
                ctx.drawItem(s, ix, iy);
                if (s.isDamageable()) {
                    float p = 1f - (float) s.getDamage() / s.getMaxDamage();
                    int bc = p > 0.6f ? 0xFF00FF00 : p > 0.3f ? 0xFFFFFF00 : 0xFFFF0000;
                    ctx.fill(ix + 1, iy + 14, ix + 15, iy + 16, 0xFF000000);
                    ctx.fill(ix + 1, iy + 14, ix + 1 + (int)(14 * p), iy + 16, bc);
                }
                ix += 18;
            }
        }
        elementSizes.put("armor", new int[]{72, 20});
    }

    private void renderCompass(DrawContext ctx, int sw) {
        dm.setDefault("compass", sw / 2 - 110, 4);
        int x = dm.getX("compass"), y = dm.getY("compass");
        int w = 220, h = 22;
        RenderUtils.drawGlassRect(ctx, x, y, w, h, 200);
        int cx = x + w / 2;
        float yaw = mc.player.getYaw() % 360;
        if (yaw < 0) yaw += 360;
        String[] dirs = {"S","SW","W","NW","N","NE","E","SE"};
        float[] angs = {0,45,90,135,180,225,270,315};
        int[] cols = {0xFFFF4444,0xFF666666,0xFFFFFFFF,0xFF666666,0xFF4444FF,0xFF666666,0xFFFFFFFF,0xFF666666};
        for (int i = 0; i < dirs.length; i++) {
            float d = angs[i] - yaw;
            if (d > 180) d -= 360; if (d < -180) d += 360;
            int dx = cx + (int)(d * (w / 200f));
            if (dx > x + 8 && dx < x + w - 12)
                ctx.drawText(mc.textRenderer, dirs[i], dx - mc.textRenderer.getWidth(dirs[i])/2, y + 7, cols[i], dirs[i].length()==1);
        }
        ctx.fill(cx, y + 2, cx + 1, y + 5, 0xFFFF4444);
        ctx.fill(cx, y + h - 5, cx + 1, y + h - 2, 0xFFFF4444);
        elementSizes.put("compass", new int[]{w, h});
    }

    private void renderPotions(DrawContext ctx, int sw, int sh) {
        dm.setDefault("potions", sw - 160, sh - 60);
        int x = dm.getX("potions"), y = dm.getY("potions");
        Collection<StatusEffectInstance> effs = mc.player.getStatusEffects();
        if (effs.isEmpty()) return;
        int i = 0;
        for (StatusEffectInstance e : effs) {
            String n = e.getEffectType().getName().getString();
            int dur = e.getDuration();
            boolean inf = dur > 72000;
            String ts = inf ? "INF" : String.format("%d:%02d", (dur/20)/60, (dur/20)%60);
            String t = n + " " + toRoman(e.getAmplifier()+1) + " " + ts;
            int tw = mc.textRenderer.getWidth(t) + 12;
            RenderUtils.drawGlassRect(ctx, x, y - i * 16, tw, 14, 190);
            int ec = e.getEffectType().getColor();
            ctx.fill(x, y - i * 16, x + 2, y - i * 16 + 14, ec | 0xFF000000);
            int tc = !inf && dur < 200 ? 0xFFFF4444 : 0xFFDDDDDD;
            ctx.drawText(mc.textRenderer, t, x + 6, y - i * 16 + 3, tc, true);
            i++;
        }
        elementSizes.put("potions", new int[]{150, i * 16});
    }

    private void renderCrosshair(DrawContext ctx, int sw, int sh) {
        int cx = sw / 2, cy = sh / 2;
        long t = System.currentTimeMillis();
        float pulse = (float)(Math.sin(t / 300.0) * 0.3 + 0.7);
        int a = (int)(pulse * 255);
        int col = RenderUtils.withAlpha(0xFFFFFF, a);
        int acc = RenderUtils.rainbowColor(0, 0.5f, 1f);
        int gap = 3;
        if (mc.player != null) {
            double spd = Math.sqrt(mc.player.getVelocity().x*mc.player.getVelocity().x + mc.player.getVelocity().z*mc.player.getVelocity().z);
            gap = 3 + (int)(spd * 15);
        }
        int sz = 10;
        ctx.fill(cx-sz, cy, cx-gap, cy+1, col);
        ctx.fill(cx+gap+1, cy, cx+sz+1, cy+1, col);
        ctx.fill(cx, cy-sz, cx+1, cy-gap, col);
        ctx.fill(cx, cy+gap+1, cx+1, cy+sz+1, col);
        ctx.fill(cx, cy, cx+1, cy+1, acc);
        int ca = (int)(pulse * 200);
        int cc = RenderUtils.withAlpha(acc, ca);
        ctx.fill(cx-gap,cy-gap,cx-gap+3,cy-gap+1,cc);
        ctx.fill(cx-gap,cy-gap,cx-gap+1,cy-gap+3,cc);
        ctx.fill(cx+gap-2,cy-gap,cx+gap+1,cy-gap+1,cc);
        ctx.fill(cx+gap,cy-gap,cx+gap+1,cy-gap+3,cc);
        ctx.fill(cx-gap,cy+gap,cx-gap+3,cy+gap+1,cc);
        ctx.fill(cx-gap,cy+gap-2,cx-gap+1,cy+gap+1,cc);
        ctx.fill(cx+gap-2,cy+gap,cx+gap+1,cy+gap+1,cc);
        ctx.fill(cx+gap,cy+gap-2,cx+gap+1,cy+gap+1,cc);
        if (mc.crosshairTarget != null && mc.crosshairTarget.getType() == HitResult.Type.ENTITY) {
            for (int i = 0; i < 8; i++) {
                double ang = t / 500.0 + i * Math.PI / 4;
                int rx = cx + (int)(Math.cos(ang) * (gap + 6));
                int ry = cy + (int)(Math.sin(ang) * (gap + 6));
                ctx.fill(rx, ry, rx+1, ry+1, RenderUtils.withAlpha(0xFF4444, (int)(pulse * 180)));
            }
        }
    }

    private void renderKeys(DrawContext ctx, int sw, int sh) {
        dm.setDefault("keys", sw - 80, sh - 90);
        int bx = dm.getX("keys"), by = dm.getY("keys");
        int ks = 20, g = 2;
        long h = mc.getWindow().getHandle();
        boolean w = mc.options.forwardKey.isPressed(), a = mc.options.leftKey.isPressed(),
                s = mc.options.backKey.isPressed(), d = mc.options.rightKey.isPressed(),
                sp = mc.options.jumpKey.isPressed(),
                lm = GLFW.glfwGetMouseButton(h,0)==1, rm = GLFW.glfwGetMouseButton(h,1)==1;
        int ac = 0xBB6A5ACD, ic = 0x50080810;
        drawK(ctx,bx+ks+g,by,ks,ks,"W",w,ac,ic);
        drawK(ctx,bx,by+ks+g,ks,ks,"A",a,ac,ic);
        drawK(ctx,bx+ks+g,by+ks+g,ks,ks,"S",s,ac,ic);
        drawK(ctx,bx+(ks+g)*2,by+ks+g,ks,ks,"D",d,ac,ic);
        int spW = ks*3+g*2;
        drawK(ctx,bx,by+(ks+g)*2,spW,10,"---",sp,ac,ic);
        int mbW = (spW-g)/2;
        drawK(ctx,bx,by+(ks+g)*2+12,mbW,12,"LMB",lm,0xBB22C55E,ic);
        drawK(ctx,bx+mbW+g,by+(ks+g)*2+12,mbW,12,"RMB",rm,0xBBEF4444,ic);
        elementSizes.put("keys", new int[]{spW, (ks+g)*2+24});
    }

    private void drawK(DrawContext ctx, int x, int y, int w, int h, String l, boolean p, int ac, int ic) {
        RenderUtils.drawGlassRect(ctx, x, y, w, h, p ? 220 : 140);
        if (p) ctx.fill(x+1, y+1, x+w-1, y+h-1, RenderUtils.withAlpha(ac & 0xFFFFFF, 60));
        int tw = mc.textRenderer.getWidth(l);
        ctx.drawText(mc.textRenderer, l, x+(w-tw)/2, y+(h-8)/2, p?0xFFFFFFFF:0xFF888888, p);
    }

    private void renderSpeed(DrawContext ctx, int sw, int sh) {
        dm.setDefault("speed", sw/2-30, sh/2+18);
        int x = dm.getX("speed"), y = dm.getY("speed");
        String t = String.format("%.1f b/s", SpeedDisplayModule.speed);
        int tw = mc.textRenderer.getWidth(t) + 10;
        RenderUtils.drawGlassRect(ctx, x, y, tw, 14, 180);
        int c = SpeedDisplayModule.speed > 8 ? 0xFFFF8800 : SpeedDisplayModule.speed > 5 ? 0xFF00FF88 : 0xFFAAAAFF;
        ctx.drawText(mc.textRenderer, t, x + 5, y + 3, c, true);
        elementSizes.put("speed", new int[]{tw, 14});
    }

    private void renderClock(DrawContext ctx, int sw) {
        dm.setDefault("clock", sw - 70, 4);
        int x = dm.getX("clock"), y = dm.getY("clock");
        String tm = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        int tw = mc.textRenderer.getWidth(tm) + 10;
        RenderUtils.drawGlassRect(ctx, x, y, tw, 14, 180);
        ctx.drawText(mc.textRenderer, tm, x + 5, y + 3, 0xFFCCCCCC, false);
        elementSizes.put("clock", new int[]{tw, 14});
    }

    private void renderCPS(DrawContext ctx, int sw, int sh) {
        dm.setDefault("cps", sw/2-25, sh/2+34);
        int x = dm.getX("cps"), y = dm.getY("cps");
        String t = CPSModule.leftCPS + " | " + CPSModule.rightCPS + " CPS";
        int tw = mc.textRenderer.getWidth(t) + 10;
        RenderUtils.drawGlassRect(ctx, x, y, tw, 14, 180);
        ctx.drawText(mc.textRenderer, t, x + 5, y + 3, 0xFFDDDDDD, true);
        elementSizes.put("cps", new int[]{tw, 14});
    }

    private void renderTarget(DrawContext ctx, int sw, int sh) {
        if (mc.crosshairTarget == null || mc.crosshairTarget.getType() != HitResult.Type.ENTITY) return;
        Entity tgt = ((EntityHitResult) mc.crosshairTarget).getEntity();
        if (!(tgt instanceof LivingEntity le)) return;
        dm.setDefault("target", sw/2+20, sh/2-25);
        int x = dm.getX("target"), y = dm.getY("target");
        int w = 150, h = 48;
        RenderUtils.drawGlassPanel(ctx, x, y, w, h, 220);
        ctx.drawText(mc.textRenderer, tgt.getName().getString(), x+6, y+6, 0xFFFFFFFF, true);
        float hp = le.getHealth(), mhp = le.getMaxHealth();
        RenderUtils.drawProgressBar(ctx, x+6, y+18, w-12, 8, hp/mhp, 0xFF222222, RenderUtils.healthColor(hp, mhp));
        String hpT = String.format("%.0f/%.0f", hp, mhp);
        int htw = mc.textRenderer.getWidth(hpT);
        ctx.drawText(mc.textRenderer, hpT, x+(w-htw)/2, y+19, 0xFFFFFFFF, true);
        String dist = String.format("%.1fm", mc.player.distanceTo(tgt));
        ctx.drawText(mc.textRenderer, dist, x+6, y+32, 0xFF999999, false);
        elementSizes.put("target", new int[]{w, h});
    }

    private void renderMemory(DrawContext ctx, int sw, int sh) {
        dm.setDefault("memory", 4, sh - 14);
        int x = dm.getX("memory"), y = dm.getY("memory");
        Runtime rt = Runtime.getRuntime();
        long used = (rt.totalMemory() - rt.freeMemory()) / 1024 / 1024;
        long max = rt.maxMemory() / 1024 / 1024;
        float pct = (float) used / max;
        int w = 100, h = 12;
        RenderUtils.drawGlassRect(ctx, x, y, w, h, 160);
        int barC = pct > 0.8f ? 0xAAFF4444 : pct > 0.5f ? 0xAAFFFF00 : 0xAA00FF88;
        RenderUtils.drawProgressBar(ctx, x+2, y+2, w-4, h-4, pct, 0x40000000, barC);
        String t = used + "/" + max + "MB";
        ctx.drawText(mc.textRenderer, t, x + 4, y + 2, 0xFFCCCCCC, false);
        elementSizes.put("memory", new int[]{w, h});
    }

    private void renderScreenFX(DrawContext ctx, int sw, int sh) {
        int v = 50;
        for (int i = 0; i < v; i++) {
            int a = (int)((1f - (float)i / v) * 60);
            int c = RenderUtils.withAlpha(0, a);
            ctx.fill(0,i,sw,i+1,c);
            ctx.fill(0,sh-i-1,sw,sh-i,c);
            ctx.fill(i,0,i+1,sh,c);
            ctx.fill(sw-i-1,0,sw-i,sh,c);
        }
    }

    private String getDir() {
        float y = mc.player.getYaw() % 360; if (y < 0) y += 360;
        if (y >= 315 || y < 45) return "S"; if (y < 135) return "W";
        if (y < 225) return "N"; return "E";
    }
    private String cap(String s) {
        if (s == null) return ""; StringBuilder sb = new StringBuilder();
        for (String w : s.split(" ")) { if (!w.isEmpty()) sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" "); }
        return sb.toString().trim();
    }
    private String toRoman(int n) { return switch(n){case 1->"I";case 2->"II";case 3->"III";case 4->"IV";case 5->"V";default->String.valueOf(n);}; }
}
