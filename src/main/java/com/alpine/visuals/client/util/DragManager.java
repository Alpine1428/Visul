package com.alpine.visuals.client.util;

import java.util.HashMap;
import java.util.Map;

public class DragManager {
    private final Map<String, int[]> positions = new HashMap<>();
    private String dragging = null;
    private int dragOffsetX, dragOffsetY;

    public void setDefault(String id, int x, int y) {
        if (!positions.containsKey(id)) positions.put(id, new int[]{x, y});
    }

    public int getX(String id) {
        int[] p = positions.get(id);
        return p != null ? p[0] : 0;
    }

    public int getY(String id) {
        int[] p = positions.get(id);
        return p != null ? p[1] : 0;
    }

    public void setPos(String id, int x, int y) {
        positions.put(id, new int[]{x, y});
    }

    public Map<String, int[]> getAllPositions() { return positions; }

    public boolean mousePressed(int mx, int my, Map<String, int[]> sizes) {
        for (Map.Entry<String, int[]> e : sizes.entrySet()) {
            String id = e.getKey();
            int[] sz = e.getValue();
            int px = getX(id), py = getY(id);
            if (mx >= px && mx <= px + sz[0] && my >= py && my <= py + sz[1]) {
                dragging = id;
                dragOffsetX = mx - px;
                dragOffsetY = my - py;
                return true;
            }
        }
        return false;
    }

    public void mouseDragged(int mx, int my) {
        if (dragging != null) {
            setPos(dragging, mx - dragOffsetX, my - dragOffsetY);
        }
    }

    public void mouseReleased() {
        dragging = null;
    }

    public boolean isDragging() { return dragging != null; }
}
