package com.alpine.visuals.client.visual;

import net.minecraft.client.MinecraftClient;
import java.util.ArrayList;
import java.util.List;

public abstract class VisualModule {
    private final String name, description;
    private final Category category;
    private boolean enabled = false;
    private final List<Setting> settings = new ArrayList<>();

    public enum Category {
        RENDER("Render", 0xFF8B5CF6),
        HUD("HUD", 0xFF06B6D4),
        WORLD("World", 0xFFEF4444),
        PLAYER("Player", 0xFF22C55E),
        MISC("Misc", 0xFFF59E0B);
        public final String displayName;
        public final int color;
        Category(String d, int c) { displayName = d; color = c; }
    }

    public static class Setting {
        public final String name;
        public float value, min, max;
        public boolean boolValue;
        public final boolean isToggle;
        public Setting(String n, float v, float mn, float mx) { name=n; value=v; min=mn; max=mx; isToggle=false; }
        public Setting(String n, boolean v) { name=n; boolValue=v; isToggle=true; value=0; min=0; max=1; }
    }

    public VisualModule(String n, String d, Category c) { name=n; description=d; category=c; }

    protected Setting addSetting(String n, float v, float mn, float mx) {
        Setting s = new Setting(n, v, mn, mx); settings.add(s); return s;
    }
    protected Setting addSetting(String n, boolean v) {
        Setting s = new Setting(n, v); settings.add(s); return s;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public Category getCategory() { return category; }
    public boolean isEnabled() { return enabled; }
    public List<Setting> getSettings() { return settings; }

    public void toggle() { enabled = !enabled; if (enabled) onEnable(); else onDisable(); }
    public void setEnabled(boolean e) { if (this.enabled != e) { this.enabled = e; if (e) onEnable(); else onDisable(); } }
    public void onEnable() {}
    public void onDisable() {}
    public void onTick(MinecraftClient c) {}
}
