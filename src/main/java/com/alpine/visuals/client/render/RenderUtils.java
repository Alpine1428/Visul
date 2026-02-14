package com.alpine.visuals.client.render;

import net.minecraft.client.gui.DrawContext;

public class RenderUtils {
    public static void drawGlass(DrawContext c, int x, int y, int w, int h, int a) {
        fillR(c, x, y, w, h, 6, wa(0x0C0C18, a));
        outline(c, x, y, w, h, wa(0x444466, (int)(a*0.4f)));
        c.fill(x+2, y+1, x+w-2, y+2, wa(0xFFFFFF, (int)(a*0.07f)));
        c.fillGradient(x+1, y+1, x+w-1, y+h/3, wa(0x8B5CF6, (int)(a*0.06f)), wa(0, 0));
    }
    public static void drawGlassPanel(DrawContext c, int x, int y, int w, int h, int a) {
        drawGlass(c, x, y, w, h, a);
        int ac = rainbow(0, 0.5f, 0.7f);
        c.fillGradient(x+1, y+1, x+w-1, y+3, wa(ac, (int)(a*0.6f)), wa(ac, 0));
        glowOutline(c, x, y, w, h, wa(ac, (int)(a*0.15f)), 4);
    }
    public static void drawGlassDrag(DrawContext c, int x, int y, int w, int h, int a, boolean hov) {
        drawGlass(c, x, y, w, h, a);
        if (hov) {
            outline(c, x-1, y-1, w+2, h+2, wa(0x06B6D4, (int)(a*0.5f)));
            c.fill(x, y, x+w, y+1, wa(0x06B6D4, (int)(a*0.3f)));
        }
    }
    public static void fillR(DrawContext c, int x, int y, int w, int h, int r, int cl) {
        c.fill(x+r,y,x+w-r,y+h,cl); c.fill(x,y+r,x+w,y+h-r,cl);
        c.fill(x,y,x+r,y+r,cl); c.fill(x+w-r,y,x+w,y+r,cl);
        c.fill(x,y+h-r,x+r,y+h,cl); c.fill(x+w-r,y+h-r,x+w,y+h,cl);
    }
    public static void outline(DrawContext c, int x, int y, int w, int h, int cl) {
        c.fill(x,y,x+w,y+1,cl); c.fill(x,y+h-1,x+w,y+h,cl);
        c.fill(x,y,x+1,y+h,cl); c.fill(x+w-1,y,x+w,y+h,cl);
    }
    public static void glowOutline(DrawContext c, int x, int y, int w, int h, int cl, int s) {
        for (int i=s;i>=0;i--) {
            int a2=(int)(((float)(s-i)/s)*((cl>>24)&0xFF));
            outline(c,x-i,y-i,w+i*2,h+i*2,(a2<<24)|(cl&0xFFFFFF));
        }
    }
    public static void bar(DrawContext c, int x, int y, int w, int h, float p, int bg, int fg) {
        fillR(c,x,y,w,h,2,bg);
        int bw=(int)(w*Math.max(0,Math.min(1,p)));
        if(bw>0)fillR(c,x,y,bw,h,2,fg);
    }
    public static int lerp(int c1, int c2, float f) {
        f=Math.max(0,Math.min(1,f));
        int a=(int)(((c1>>24)&0xFF)+(((c2>>24)&0xFF)-((c1>>24)&0xFF))*f);
        int r=(int)(((c1>>16)&0xFF)+(((c2>>16)&0xFF)-((c1>>16)&0xFF))*f);
        int g=(int)(((c1>>8)&0xFF)+(((c2>>8)&0xFF)-((c1>>8)&0xFF))*f);
        int b=(int)((c1&0xFF)+((c2&0xFF)-(c1&0xFF))*f);
        return(a<<24)|(r<<16)|(g<<8)|b;
    }
    public static int rainbow(long o, float s, float b) { return java.awt.Color.HSBtoRGB(((System.currentTimeMillis()+o)%3000)/3000f,s,b); }
    public static int wa(int c, int a) { return(Math.max(0,Math.min(255,a))<<24)|(c&0xFFFFFF); }
    public static int hpColor(float hp, float mx) { float p=hp/mx; return p>0.6f?0xFF00FF00:p>0.3f?0xFFFFFF00:0xFFFF0000; }
}
