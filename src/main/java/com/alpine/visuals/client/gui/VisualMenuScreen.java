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
    private float oa=0, sc=0, ts=0;
    private static final int PW=420,PH=360,TH=30,MH=48,P=10;

    public VisualMenuScreen(){super(Text.literal("Alpine Visuals"));}

    @Override protected void init(){ vm=AlpineVisualsClient.getInstance().getVisualManager(); oa=0; }

    @Override public void render(DrawContext c, int mx, int my, float d){
        oa+=(1f-oa)*0.1f; sc+=(ts-sc)*0.2f;
        int a=(int)(Math.min(oa,1f)*255);
        c.fill(0,0,width,height,RenderUtils.wa(0,(int)(a*0.65f)));
        int px=(width-PW)/2, py=(height-PH)/2;
        RenderUtils.drawGlassPanel(c,px,py,PW,PH,a);
        dTitle(c,px,py,PW,a);
        dTabs(c,px,py+34,PW,mx,my,a);
        int cy=py+TH+46, ch=PH-TH-60;
        c.enableScissor(px,cy,px+PW,cy+ch);
        List<VisualModule> ms=vm.getModulesByCategory(cat);
        for(int i=0;i<ms.size();i++){
            int iy=cy+i*(MH+3)+(int)sc;
            if(iy+MH>cy-5&&iy<cy+ch+5) dMod(c,px+P,iy,PW-P*2,MH,ms.get(i),mx,my,a,i);
        }
        c.disableScissor();
        // Scrollbar
        int total=ms.size()*(MH+3);
        if(total>ch){float r=(float)ch/total;int bh=Math.max((int)(ch*r),15);
            float sr=total>ch?-sc/(total-ch):0;int by2=cy+(int)(sr*(ch-bh));
            RenderUtils.fillR(c,px+PW-4,by2,3,bh,1,RenderUtils.wa(RenderUtils.rainbow(0,0.3f,0.6f),(int)(a*0.5f)));}
        String h="RSHIFT: Close | RCTRL: Drag Editor | Click: Toggle";
        c.drawText(textRenderer,h,px+(PW-textRenderer.getWidth(h))/2,py+PH-13,RenderUtils.wa(0x555555,a),false);
        super.render(c,mx,my,d);
    }

    private void dTitle(DrawContext c,int x,int y,int w,int a){
        String t="ALPINE VISUALS";
        int tc=RenderUtils.rainbow(0,0.4f,1f);
        c.drawText(textRenderer,t,x+(w-textRenderer.getWidth(t))/2,y+6,RenderUtils.wa(tc&0xFFFFFF,a),true);
        String s="v4.0 - 57 modules | Glass Edition";
        c.drawText(textRenderer,s,x+(w-textRenderer.getWidth(s))/2,y+18,RenderUtils.wa(0x555577,a),false);
        int ly=y+32;
        for(int i=0;i<w-20;i++){float p=(float)i/(w-20);int lc=RenderUtils.rainbow((long)(p*2000),0.5f,0.6f);
            float e=Math.min(p*12,(1-p)*12);
            c.fill(x+10+i,ly,x+11+i,ly+1,RenderUtils.wa(lc,(int)(a*Math.min(e,1f)*0.6f)));}
    }

    private void dTabs(DrawContext c,int px,int ty,int pw,int mx,int my,int a){
        Category[] cs=Category.values(); int tw=(pw-P*2)/cs.length;
        for(int i=0;i<cs.length;i++){Category ct=cs[i];int tx=px+P+i*tw,w=tw-3;
            boolean hov=mx>=tx&&mx<tx+w&&my>=ty&&my<ty+TH, sel=ct==cat;
            int bg; if(sel)bg=RenderUtils.wa(ct.color&0xFFFFFF,(int)(a*0.2f));
            else if(hov)bg=RenderUtils.wa(0xFFFFFF,(int)(a*0.06f));
            else bg=RenderUtils.wa(0xFFFFFF,(int)(a*0.02f));
            RenderUtils.fillR(c,tx,ty+2,w,TH-4,5,bg);
            if(sel){float pl=(float)(Math.sin(System.currentTimeMillis()/400.0)*0.3+0.7);
                c.fill(tx+6,ty+TH-4,tx+w-6,ty+TH-2,RenderUtils.wa(ct.color,(int)(a*pl)));
                RenderUtils.glowOutline(c,tx,ty+2,w,TH-4,RenderUtils.wa(ct.color,(int)(a*0.1f)),2);}
            String n=ct.displayName+" ("+vm.getModulesByCategory(ct).size()+")";
            c.drawText(textRenderer,n,tx+(w-textRenderer.getWidth(n))/2,ty+8,
                RenderUtils.wa((sel?ct.color:hov?0xBBBBBB:0x777777)&0xFFFFFF,a),sel);
        }
    }

    private void dMod(DrawContext c,int x,int y,int w,int h,VisualModule m,int mx,int my,int a,int idx){
        boolean hov=mx>=x&&mx<x+w&&my>=y&&my<y+h, en=m.isEnabled();
        int cc=m.getCategory().color;
        int bg; if(en)bg=RenderUtils.wa(cc&0xFFFFFF,(int)(a*0.1f));
        else if(hov)bg=RenderUtils.wa(0xFFFFFF,(int)(a*0.05f));
        else bg=RenderUtils.wa(0xFFFFFF,(int)(a*0.02f));
        RenderUtils.fillR(c,x,y,w,h,5,bg);
        if(en){float p=(float)(Math.sin(System.currentTimeMillis()/500.0+idx*0.5)*0.3+0.7);
            int bh2=(int)(h*0.6f); c.fill(x+2,y+(h-bh2)/2,x+5,y+(h+bh2)/2,RenderUtils.wa(cc&0xFFFFFF,(int)(a*p)));}
        if(hov){int lw2=(int)(w*0.5f); c.fill(x+(w-lw2)/2,y+h-1,x+(w+lw2)/2,y+h,RenderUtils.wa(cc&0xFFFFFF,(int)(a*0.3f)));}
        c.fill(x+8,y+7,x+11,y+10,RenderUtils.wa(cc&0xFFFFFF,(int)(a*0.5f)));
        c.drawText(textRenderer,m.getName(),x+15,y+6,RenderUtils.wa(en?0xFFFFFF:0xBBBBBB,a),en);
        String desc=m.getDescription(); if(textRenderer.getWidth(desc)>w-60) desc=desc.substring(0,Math.min(desc.length(),32))+"..";
        c.drawText(textRenderer,desc,x+15,y+18,RenderUtils.wa(0x666666,(int)(a*0.7f)),false);
        int sc2=m.getSettings().size();
        if(sc2>0)c.drawText(textRenderer,sc2+" settings",x+15,y+30,RenderUtils.wa(0x444444,(int)(a*0.5f)),false);
        // Toggle
        int tw2=34,th2=16,tx2=x+w-46,ty2=y+(h-th2)/2;
        float ea=en?1f:0f;
        RenderUtils.fillR(c,tx2,ty2,tw2,th2,8,RenderUtils.lerp(RenderUtils.wa(0x1A1A2E,a),RenderUtils.wa(cc&0xFFFFFF,(int)(a*0.35f)),ea));
        int ks2=12,kx2=tx2+2+(int)((tw2-ks2-4)*ea);
        RenderUtils.fillR(c,kx2,ty2+2,ks2,ks2,6,RenderUtils.lerp(RenderUtils.wa(0x666666,a),RenderUtils.wa(0xFFFFFF,a),ea));
        if(ea>0.5f)RenderUtils.fillR(c,kx2-1,ty2+1,ks2+2,ks2+2,7,RenderUtils.wa(cc&0xFFFFFF,(int)((ea-0.5f)*2*40)));
    }

    @Override public boolean mouseClicked(double mx,double my,int b){
        if(b!=0)return super.mouseClicked(mx,my,b);
        int px=(width-PW)/2,py=(height-PH)/2,ty=py+34;
        Category[] cs=Category.values();int tw=(PW-P*2)/cs.length;
        for(int i=0;i<cs.length;i++){int tx=px+P+i*tw;
            if(mx>=tx&&mx<tx+tw-3&&my>=ty&&my<ty+TH){cat=cs[i];sc=0;ts=0;return true;}}
        int cy=py+TH+46;
        List<VisualModule> ms=vm.getModulesByCategory(cat);
        for(int i=0;i<ms.size();i++){int iy=cy+i*(MH+3)+(int)sc;
            if(mx>=px+P&&mx<px+PW-P&&my>=iy&&my<iy+MH){ms.get(i).toggle();
                AlpineVisualsClient.getInstance().getConfigManager().save(vm);return true;}}
        return super.mouseClicked(mx,my,b);
    }

    @Override public boolean mouseScrolled(double mx,double my,double a){
        ts+=(float)(a*35);int ch=PH-TH-60;int t=vm.getModulesByCategory(cat).size()*(MH+3);
        if(ts>0)ts=0; if(t>ch&&ts<-(t-ch))ts=-(t-ch); if(t<=ch)ts=0; return true;
    }
    @Override public boolean shouldPause(){return false;}
    @Override public void close(){
        AlpineVisualsClient.getInstance().getConfigManager().save(vm);
        AlpineVisualsClient.getInstance().getConfigManager().savePositions(AlpineVisualsClient.getInstance().getDragManager());
        super.close();
    }
}
