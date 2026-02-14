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
import org.lwjgl.glfw.GLFW;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class HudRenderer {
    private final VisualManager vm;
    private final DragManager dm;
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private final Map<String, int[]> sizes = new HashMap<>();

    public HudRenderer(VisualManager vm, DragManager dm) { this.vm = vm; this.dm = dm; }
    public Map<String, int[]> getSizes() { return sizes; }

    public void render(DrawContext ctx, float td) {
        if (mc.player == null || mc.options.hudHidden) return;
        int sw = mc.getWindow().getScaledWidth(), sh = mc.getWindow().getScaledHeight();

        rWatermark(ctx, sw, sh);
        if (HudInfoModule.active) rInfo(ctx, sw, sh);
        if (CoordinatesModule.active) rCoords(ctx, sw, sh);
        if (ArmorHudModule.active) rArmor(ctx, sw, sh);
        if (CompassModule.active) rCompass(ctx, sw, sh);
        if (PotionTimerModule.active) rPotions(ctx, sw, sh);
        if (CustomCrosshairModule.active) rCross(ctx, sw, sh);
        if (KeystrokesModule.active) rKeys(ctx, sw, sh);
        if (SpeedDisplayModule.active) rSpeed(ctx, sw, sh);
        if (ClockModule.active) rClock(ctx, sw, sh);
        if (CPSModule.active) rCPS(ctx, sw, sh);
        if (TargetHudModule.active) rTarget(ctx, sw, sh);
        if (MemoryBarModule.active) rMem(ctx, sw, sh);
        if (ToggleListModule.active) rToggles(ctx, sw, sh);
        if (ScreenEffectsModule.active) rFX(ctx, sw, sh);
    }

    private void reg(String id, int dx, int dy, int w, int h) {
        dm.setDefault(id, dx, dy); sizes.put(id, new int[]{w, h});
    }

    private void rWatermark(DrawContext c, int sw, int sh) {
        String t = "Alpine Visuals v4.0";
        int tw = mc.textRenderer.getWidth(t) + 14;
        reg("watermark", 4, 4, tw, 20);
        int x = dm.getX("watermark"), y = dm.getY("watermark");
        RenderUtils.drawGlass(c, x, y, tw, 20, 220);
        for (int i = 0; i < tw - 4; i++) {
            float p = (float)i/(tw-4);
            c.fill(x+2+i, y, x+3+i, y+1, RenderUtils.rainbow((long)(p*2000), 0.7f, 0.9f));
        }
        c.drawText(mc.textRenderer, t, x+6, y+6, RenderUtils.rainbow(0, 0.5f, 1f), true);
    }

    private void rInfo(DrawContext c, int sw, int sh) {
        int w=140, h=62;
        reg("info", 4, 30, w, h);
        int x=dm.getX("info"), y=dm.getY("info");
        RenderUtils.drawGlass(c, x, y, w, h, 200);
        int fps = mc.getCurrentFps();
        int fc = fps>60?0xFF00FF88:fps>30?0xFFFFFF00:0xFFFF4444;
        iLine(c, x+6, y+5, "FPS", ""+fps, fc);
        PlayerListEntry pe = mc.player.networkHandler!=null?mc.player.networkHandler.getPlayerListEntry(mc.player.getUuid()):null;
        int ping = pe!=null?pe.getLatency():-1;
        iLine(c, x+6, y+17, "Ping", ping>=0?ping+"ms":"N/A", ping<50?0xFF00FF00:ping<100?0xFFFFFF00:0xFFFF0000);
        float yw = mc.player.getYaw()%360; if(yw<0) yw+=360;
        String dir = yw>=315||yw<45?"S":yw<135?"W":yw<225?"N":"E";
        iLine(c, x+6, y+29, "Dir", dir, 0xFFAAAAFF);
        if (mc.world!=null) {
            String biome = mc.world.getBiome(mc.player.getBlockPos()).getKey()
                .map(k->k.getValue().getPath().replace("_"," ")).orElse("?");
            if (biome.length()>15) biome=biome.substring(0,15)+"..";
            iLine(c, x+6, y+41, "Biome", biome, 0xFF88DDAA);
        }
        if (mc.getCurrentServerEntry()!=null) {
            String srv = mc.getCurrentServerEntry().address;
            if (srv.length()>16) srv=srv.substring(0,16)+"..";
            iLine(c, x+6, y+51, "Srv", srv, 0xFFCC88FF);
        }
    }
    private void iLine(DrawContext c, int x, int y, String l, String v, int vc) {
        c.drawText(mc.textRenderer, l+": ", x, y, 0xFF777777, false);
        c.drawText(mc.textRenderer, v, x+mc.textRenderer.getWidth(l+": "), y, vc, true);
    }

    private void rCoords(DrawContext c, int sw, int sh) {
        int w=180, h=48;
        reg("coords", 4, sh-60, w, h);
        int x=dm.getX("coords"), y=dm.getY("coords");
        RenderUtils.drawGlass(c, x, y, w, h, 200);
        float hue = ((System.currentTimeMillis()%5000)/5000f);
        int col = java.awt.Color.HSBtoRGB(hue, 0.4f, 1f);
        c.drawText(mc.textRenderer, String.format("X:%.1f Y:%.1f Z:%.1f", mc.player.getX(), mc.player.getY(), mc.player.getZ()), x+6, y+5, col, true);
        c.drawText(mc.textRenderer, String.format("Nether: %.0f / %.0f", mc.player.getX()/8, mc.player.getZ()/8), x+6, y+18, 0xFFFF6666, true);
        c.drawText(mc.textRenderer, String.format("Chunk: %d / %d", mc.player.getBlockPos().getX()>>4, mc.player.getBlockPos().getZ()>>4), x+6, y+31, 0xFF88AAFF, false);
    }

    private void rArmor(DrawContext c, int sw, int sh) {
        reg("armor", sw/2+95, sh-40, 80, 20);
        int bx=dm.getX("armor"), by=dm.getY("armor"), ix=bx;
        for (int i=3;i>=0;i--) {
            ItemStack s = mc.player.getInventory().getArmorStack(i);
            if (!s.isEmpty()) {
                c.drawItem(s, ix, by);
                if (s.isDamageable()) {
                    float p = 1f-(float)s.getDamage()/s.getMaxDamage();
                    c.fill(ix+1, by+14, ix+15, by+16, 0xFF000000);
                    c.fill(ix+1, by+14, ix+1+(int)(14*p), by+16, p>0.6f?0xFF00FF00:p>0.3f?0xFFFFFF00:0xFFFF0000);
                }
                ix += 18;
            }
        }
    }

    private void rCompass(DrawContext c, int sw, int sh) {
        int w=230, h=22;
        reg("compass", sw/2-w/2, 4, w, h);
        int x=dm.getX("compass"), y=dm.getY("compass");
        RenderUtils.drawGlass(c, x, y, w, h, 200);
        int cx = x+w/2;
        float yaw = mc.player.getYaw()%360; if(yaw<0) yaw+=360;
        String[] ds={"S","SW","W","NW","N","NE","E","SE"};
        float[] as={0,45,90,135,180,225,270,315};
        int[] cs={0xFFFF4444,0xFF666666,0xFFFFFFFF,0xFF666666,0xFF4444FF,0xFF666666,0xFFFFFFFF,0xFF666666};
        for(int i=0;i<ds.length;i++){
            float d=as[i]-yaw; if(d>180)d-=360; if(d<-180)d+=360;
            int dx=cx+(int)(d*(w/200f));
            if(dx>x+8&&dx<x+w-12) c.drawText(mc.textRenderer,ds[i],dx-mc.textRenderer.getWidth(ds[i])/2,y+7,cs[i],ds[i].length()==1);
        }
        c.fill(cx,y+2,cx+1,y+5,0xFFFF4444); c.fill(cx,y+h-5,cx+1,y+h-2,0xFFFF4444);
        String deg = String.format("%.0f",yaw)+"deg";
        c.drawText(mc.textRenderer, deg, cx-mc.textRenderer.getWidth(deg)/2, y+h+1, 0xFF888888, false);
    }

    private void rPotions(DrawContext c, int sw, int sh) {
        Collection<StatusEffectInstance> effs = mc.player.getStatusEffects();
        if (effs.isEmpty()) return;
        reg("potions", sw-160, sh/2, 150, effs.size()*16);
        int x=dm.getX("potions"), y=dm.getY("potions"); int i=0;
        for (StatusEffectInstance e : effs) {
            String n=e.getEffectType().getName().getString();
            int dur=e.getDuration(); boolean inf=dur>72000;
            String ts=inf?"INF":String.format("%d:%02d",(dur/20)/60,(dur/20)%60);
            String t=n+" "+roman(e.getAmplifier()+1)+" "+ts;
            int tw=mc.textRenderer.getWidth(t)+12;
            RenderUtils.drawGlass(c, x, y+i*16, tw, 14, 190);
            c.fill(x, y+i*16, x+2, y+i*16+14, e.getEffectType().getColor()|0xFF000000);
            c.drawText(mc.textRenderer, t, x+6, y+i*16+3, !inf&&dur<200?0xFFFF4444:0xFFDDDDDD, true);
            i++;
        }
    }

    private void rCross(DrawContext c, int sw, int sh) {
        int cx=sw/2, cy=sh/2; long t=System.currentTimeMillis();
        float pulse = (float)(Math.sin(t/300.0)*0.3+0.7);
        int a=(int)(pulse*255), col=RenderUtils.wa(0xFFFFFF,a), acc=RenderUtils.rainbow(0,0.5f,1f);
        int gap=3;
        if(mc.player!=null){double spd=Math.sqrt(mc.player.getVelocity().x*mc.player.getVelocity().x+mc.player.getVelocity().z*mc.player.getVelocity().z); gap=3+(int)(spd*15);}
        int sz=10;
        c.fill(cx-sz,cy,cx-gap,cy+1,col); c.fill(cx+gap+1,cy,cx+sz+1,cy+1,col);
        c.fill(cx,cy-sz,cx+1,cy-gap,col); c.fill(cx,cy+gap+1,cx+1,cy+sz+1,col);
        c.fill(cx,cy,cx+1,cy+1,acc);
        int ca=(int)(pulse*200), cc=RenderUtils.wa(acc,ca);
        c.fill(cx-gap,cy-gap,cx-gap+3,cy-gap+1,cc); c.fill(cx-gap,cy-gap,cx-gap+1,cy-gap+3,cc);
        c.fill(cx+gap-2,cy-gap,cx+gap+1,cy-gap+1,cc); c.fill(cx+gap,cy-gap,cx+gap+1,cy-gap+3,cc);
        c.fill(cx-gap,cy+gap,cx-gap+3,cy+gap+1,cc); c.fill(cx-gap,cy+gap-2,cx-gap+1,cy+gap+1,cc);
        c.fill(cx+gap-2,cy+gap,cx+gap+1,cy+gap+1,cc); c.fill(cx+gap,cy+gap-2,cx+gap+1,cy+gap+1,cc);
        if(mc.crosshairTarget!=null&&mc.crosshairTarget.getType()==HitResult.Type.ENTITY)
            for(int i=0;i<8;i++){double ang=t/500.0+i*Math.PI/4;
                int rx=cx+(int)(Math.cos(ang)*(gap+6)),ry=cy+(int)(Math.sin(ang)*(gap+6));
                c.fill(rx,ry,rx+1,ry+1,RenderUtils.wa(0xFF4444,(int)(pulse*180)));}
    }

    private void rKeys(DrawContext c, int sw, int sh) {
        int ks=22, g=2, spW=ks*3+g*2;
        reg("keys", sw-80, sh-100, spW, ks*2+g+12+14+g);
        int bx=dm.getX("keys"), by=dm.getY("keys");
        long h=mc.getWindow().getHandle();
        boolean w=mc.options.forwardKey.isPressed(),a=mc.options.leftKey.isPressed(),
            s=mc.options.backKey.isPressed(),d=mc.options.rightKey.isPressed(),
            sp=mc.options.jumpKey.isPressed(),
            lm=GLFW.glfwGetMouseButton(h,0)==1,rm=GLFW.glfwGetMouseButton(h,1)==1;
        int ac=0xBB8B5CF6, ic=0x50080810;
        dK(c,bx+ks+g,by,ks,ks,"W",w,ac,ic);
        dK(c,bx,by+ks+g,ks,ks,"A",a,ac,ic);
        dK(c,bx+ks+g,by+ks+g,ks,ks,"S",s,ac,ic);
        dK(c,bx+(ks+g)*2,by+ks+g,ks,ks,"D",d,ac,ic);
        dK(c,bx,by+(ks+g)*2,spW,12,"---",sp,ac,ic);
        int mbW=(spW-g)/2;
        dK(c,bx,by+(ks+g)*2+14,mbW,14,"LMB",lm,0xBB22C55E,ic);
        dK(c,bx+mbW+g,by+(ks+g)*2+14,mbW,14,"RMB",rm,0xBBEF4444,ic);
    }
    private void dK(DrawContext c,int x,int y,int w,int h,String l,boolean p,int ac,int ic){
        RenderUtils.drawGlass(c,x,y,w,h,p?230:150);
        if(p)c.fill(x+1,y+1,x+w-1,y+h-1,RenderUtils.wa(ac&0xFFFFFF,60));
        c.drawText(mc.textRenderer,l,x+(w-mc.textRenderer.getWidth(l))/2,y+(h-8)/2,p?0xFFFFFFFF:0xFF888888,p);
    }

    private void rSpeed(DrawContext c, int sw, int sh) {
        String t=String.format("%.1f b/s",SpeedDisplayModule.speed);
        int tw=mc.textRenderer.getWidth(t)+12;
        reg("speed", sw/2-tw/2, sh/2+20, tw, 14);
        int x=dm.getX("speed"),y=dm.getY("speed");
        RenderUtils.drawGlass(c,x,y,tw,14,180);
        int cl=SpeedDisplayModule.speed>8?0xFFFF8800:SpeedDisplayModule.speed>5?0xFF00FF88:0xFFAAAAFF;
        c.drawText(mc.textRenderer,t,x+6,y+3,cl,true);
    }

    private void rClock(DrawContext c, int sw, int sh) {
        String tm=LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        int tw=mc.textRenderer.getWidth(tm)+12;
        reg("clock", sw-tw-4, 4, tw, 14);
        int x=dm.getX("clock"),y=dm.getY("clock");
        RenderUtils.drawGlass(c,x,y,tw,14,180);
        c.drawText(mc.textRenderer,tm,x+6,y+3,0xFFCCCCCC,false);
        if(mc.world!=null){
            long wt=mc.world.getTimeOfDay()%24000;
            int hrs=(int)((wt/1000+6)%24),mins=(int)((wt%1000)*60/1000);
            String gt=String.format("MC %02d:%02d",hrs,mins);
            int gw=mc.textRenderer.getWidth(gt)+12;
            RenderUtils.drawGlass(c,x,y+16,gw,14,180);
            c.drawText(mc.textRenderer,gt,x+6,y+19,(hrs>=6&&hrs<18)?0xFFFFDD44:0xFF4466FF,false);
        }
    }

    private void rCPS(DrawContext c, int sw, int sh) {
        String t=CPSModule.leftCPS+" | "+CPSModule.rightCPS+" CPS";
        int tw=mc.textRenderer.getWidth(t)+12;
        reg("cps", sw/2-tw/2, sh/2+36, tw, 14);
        int x=dm.getX("cps"),y=dm.getY("cps");
        RenderUtils.drawGlass(c,x,y,tw,14,180);
        c.drawText(mc.textRenderer,t,x+6,y+3,0xFFDDDDDD,true);
    }

    private void rTarget(DrawContext c, int sw, int sh) {
        if(mc.crosshairTarget==null||mc.crosshairTarget.getType()!=HitResult.Type.ENTITY) return;
        Entity tgt=((EntityHitResult)mc.crosshairTarget).getEntity();
        if(!(tgt instanceof LivingEntity le)) return;
        int w=160,h=52;
        reg("target", sw/2+20, sh/2-h/2, w, h);
        int x=dm.getX("target"),y=dm.getY("target");
        RenderUtils.drawGlassPanel(c,x,y,w,h,220);
        c.drawText(mc.textRenderer,tgt.getName().getString(),x+6,y+6,0xFFFFFFFF,true);
        float hp=le.getHealth(),mhp=le.getMaxHealth();
        RenderUtils.bar(c,x+6,y+18,w-12,8,hp/mhp,0xFF222222,RenderUtils.hpColor(hp,mhp));
        String hpT=String.format("%.0f/%.0f",hp,mhp);
        c.drawText(mc.textRenderer,hpT,x+(w-mc.textRenderer.getWidth(hpT))/2,y+19,0xFFFFFFFF,true);
        c.drawText(mc.textRenderer,String.format("%.1fm away",mc.player.distanceTo(tgt)),x+6,y+30,0xFF999999,false);
        int ac=RenderUtils.rainbow(0,0.5f,0.8f);
        c.fill(x,y,x+(int)(w*hp/mhp),y+2,ac);
    }

    private void rMem(DrawContext c, int sw, int sh) {
        int w=110,h=14;
        reg("memory", 4, sh-16, w, h);
        int x=dm.getX("memory"),y=dm.getY("memory");
        Runtime rt=Runtime.getRuntime();
        long used=(rt.totalMemory()-rt.freeMemory())/1048576, max=rt.maxMemory()/1048576;
        float pct=(float)used/max;
        RenderUtils.drawGlass(c,x,y,w,h,160);
        int bc=pct>0.8f?0xAAFF4444:pct>0.5f?0xAAFFFF00:0xAA00FF88;
        RenderUtils.bar(c,x+2,y+2,w-4,h-4,pct,0x40000000,bc);
        c.drawText(mc.textRenderer,used+"/"+max+"MB",x+4,y+3,0xFFCCCCCC,false);
    }

    private void rToggles(DrawContext c, int sw, int sh) {
        List<VisualModule> en = new ArrayList<>();
        for(VisualModule m:vm.getModules()) if(m.isEnabled()) en.add(m);
        if(en.isEmpty()) return;
        int maxW=0;
        for(VisualModule m:en){int tw=mc.textRenderer.getWidth(m.getName()); if(tw>maxW)maxW=tw;}
        int pw=maxW+24, ph=en.size()*13+6;
        reg("toggles", sw-pw-4, 30, pw, ph);
        int x=dm.getX("toggles"),y=dm.getY("toggles");
        RenderUtils.drawGlass(c,x,y,pw,ph,180);
        for(int i=0;i<en.size();i++){
            int rb=RenderUtils.rainbow(i*150L,0.5f,1f);
            c.fill(x+pw-2,y+3+i*13,x+pw,y+3+i*13+11,rb);
            c.drawText(mc.textRenderer,en.get(i).getName(),x+4,y+5+i*13,rb,true);
        }
    }

    private void rFX(DrawContext c, int sw, int sh) {
        int v=50;
        for(int i=0;i<v;i++){int a=(int)((1f-(float)i/v)*50); int cl=RenderUtils.wa(0,a);
            c.fill(0,i,sw,i+1,cl); c.fill(0,sh-i-1,sw,sh-i,cl);
            c.fill(i,0,i+1,sh,cl); c.fill(sw-i-1,0,sw-i,sh,cl);}
    }

    private String roman(int n){return switch(n){case 1->"I";case 2->"II";case 3->"III";case 4->"IV";case 5->"V";default->""+n;};}
}
