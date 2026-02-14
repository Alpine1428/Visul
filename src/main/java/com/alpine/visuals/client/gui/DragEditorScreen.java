package com.alpine.visuals.client.gui;

import com.alpine.visuals.client.AlpineVisualsClient;
import com.alpine.visuals.client.render.RenderUtils;
import com.alpine.visuals.client.util.DragManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import java.util.Map;

public class DragEditorScreen extends Screen {
    private final DragManager dm = AlpineVisualsClient.getInstance().getDragManager();

    public DragEditorScreen(){super(Text.literal("Drag Editor"));}

    @Override public void render(DrawContext c, int mx, int my, float d){
        c.fill(0,0,width,height,0x88000000);
        AlpineVisualsClient.getInstance().getHudRenderer().render(c,d);
        Map<String,int[]> sz = AlpineVisualsClient.getInstance().getHudRenderer().getSizes();
        for(Map.Entry<String,int[]> e:sz.entrySet()){
            int x=dm.getX(e.getKey()),y=dm.getY(e.getKey());
            int w=e.getValue()[0],h=e.getValue()[1];
            boolean hov=mx>=x&&mx<=x+w&&my>=y&&my<=y+h;
            boolean drag=e.getKey().equals(dm.getDraggingId());
            int bc=drag?0xAA00FFFF:hov?0x6600FFFF:0x33FFFFFF;
            RenderUtils.outline(c,x-1,y-1,w+2,h+2,bc);
            if(hov||drag){
                RenderUtils.drawGlass(c,x,y-12,mc.textRenderer.getWidth(e.getKey())+8,11,200);
                c.drawText(textRenderer,e.getKey(),x+4,y-10,0xFF00FFFF,false);
            }
        }
        String h2="Drag elements | RCTRL or ESC to save & exit";
        int hw=textRenderer.getWidth(h2);
        RenderUtils.drawGlass(c,width/2-hw/2-8,6,hw+16,18,220);
        c.drawText(textRenderer,h2,width/2-hw/2,10,0xFFCCCCCC,true);
        super.render(c,mx,my,d);
    }

    @Override public boolean mouseClicked(double mx,double my,int b){
        if(b==0)return dm.mousePressed((int)mx,(int)my,AlpineVisualsClient.getInstance().getHudRenderer().getSizes());
        return super.mouseClicked(mx,my,b);
    }
    @Override public boolean mouseDragged(double mx,double my,int b,double dx,double dy){
        if(b==0&&dm.isDragging()){dm.mouseDragged((int)mx,(int)my);return true;}
        return super.mouseDragged(mx,my,b,dx,dy);
    }
    @Override public boolean mouseReleased(double mx,double my,int b){dm.mouseReleased();return super.mouseReleased(mx,my,b);}
    @Override public boolean shouldPause(){return false;}
    @Override public void close(){
        AlpineVisualsClient.getInstance().getConfigManager().savePositions(dm);
        super.close();
    }
}
