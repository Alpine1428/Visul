package com.alpine.visuals.client.util;

import java.util.HashMap;
import java.util.Map;

public class DragManager {
    private final Map<String, int[]> pos = new HashMap<>();
    private String dragging = null;
    private int offX, offY;

    public void setDefault(String id, int x, int y) { if (!pos.containsKey(id)) pos.put(id, new int[]{x, y}); }
    public int getX(String id) { int[] p = pos.get(id); return p != null ? p[0] : 0; }
    public int getY(String id) { int[] p = pos.get(id); return p != null ? p[1] : 0; }
    public void setPos(String id, int x, int y) { pos.put(id, new int[]{x, y}); }
    public Map<String, int[]> getAll() { return pos; }

    public boolean mousePressed(int mx, int my, Map<String, int[]> sizes) {
        for (Map.Entry<String, int[]> e : sizes.entrySet()) {
            int px = getX(e.getKey()), py = getY(e.getKey());
            int[] sz = e.getValue();
            if (mx >= px && mx <= px + sz[0] && my >= py && my <= py + sz[1]) {
                dragging = e.getKey(); offX = mx - px; offY = my - py; return true;
            }
        }
        return false;
    }
    public void mouseDragged(int mx, int my) { if (dragging != null) setPos(dragging, mx - offX, my - offY); }
    public void mouseReleased() { dragging = null; }
    public boolean isDragging() { return dragging != null; }
    public String getDraggingId() { return dragging; }
}
