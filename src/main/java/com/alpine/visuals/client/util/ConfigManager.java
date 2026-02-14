package com.alpine.visuals.client.util;

import com.alpine.visuals.client.AlpineVisualsClient;
import com.alpine.visuals.client.visual.VisualManager;
import com.alpine.visuals.client.visual.VisualModule;
import com.google.gson.*;
import net.fabricmc.loader.api.FabricLoader;
import java.io.*;
import java.nio.file.Path;
import java.util.Map;

public class ConfigManager {
    private static final Gson G = new GsonBuilder().setPrettyPrinting().create();
    private final Path dir;
    public ConfigManager() { dir = FabricLoader.getInstance().getConfigDir(); }

    public void save(VisualManager vm) {
        try {
            JsonObject r = new JsonObject(), ms = new JsonObject();
            for (VisualModule m : vm.getModules()) {
                JsonObject o = new JsonObject();
                o.addProperty("enabled", m.isEnabled());
                for (VisualModule.Setting s : m.getSettings()) {
                    if (s.isToggle) o.addProperty("s_"+s.name, s.boolValue);
                    else o.addProperty("s_"+s.name, s.value);
                }
                ms.add(m.getName(), o);
            }
            r.add("modules", ms);
            try (Writer w = new FileWriter(dir.resolve("alpine_v4.json").toFile())) { G.toJson(r, w); }
        } catch (Exception e) { AlpineVisualsClient.LOGGER.error("Save fail", e); }
    }

    public void loadModules(VisualManager vm) {
        File f = dir.resolve("alpine_v4.json").toFile();
        if (!f.exists()) return;
        try (Reader r = new FileReader(f)) {
            JsonObject root = G.fromJson(r, JsonObject.class);
            if (root == null || !root.has("modules")) return;
            JsonObject ms = root.getAsJsonObject("modules");
            for (VisualModule m : vm.getModules()) {
                if (!ms.has(m.getName())) continue;
                JsonObject o = ms.getAsJsonObject(m.getName());
                if (o.has("enabled")) m.setEnabled(o.get("enabled").getAsBoolean());
                for (VisualModule.Setting s : m.getSettings()) {
                    String k = "s_"+s.name;
                    if (!o.has(k)) continue;
                    if (s.isToggle) s.boolValue = o.get(k).getAsBoolean();
                    else s.value = o.get(k).getAsFloat();
                }
            }
        } catch (Exception e) { AlpineVisualsClient.LOGGER.error("Load fail", e); }
    }

    public void savePositions(DragManager dm) {
        try {
            JsonObject r = new JsonObject();
            for (Map.Entry<String, int[]> e : dm.getAll().entrySet()) {
                JsonObject p = new JsonObject(); p.addProperty("x", e.getValue()[0]); p.addProperty("y", e.getValue()[1]);
                r.add(e.getKey(), p);
            }
            try (Writer w = new FileWriter(dir.resolve("alpine_pos.json").toFile())) { G.toJson(r, w); }
        } catch (Exception e) { AlpineVisualsClient.LOGGER.error("Pos save fail", e); }
    }

    public void loadPositions(DragManager dm) {
        File f = dir.resolve("alpine_pos.json").toFile();
        if (!f.exists()) return;
        try (Reader r = new FileReader(f)) {
            JsonObject root = G.fromJson(r, JsonObject.class);
            if (root == null) return;
            for (String k : root.keySet()) {
                JsonObject p = root.getAsJsonObject(k);
                dm.setPos(k, p.get("x").getAsInt(), p.get("y").getAsInt());
            }
        } catch (Exception e) { AlpineVisualsClient.LOGGER.error("Pos load fail", e); }
    }
}
