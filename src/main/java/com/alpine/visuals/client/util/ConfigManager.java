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
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final Path path;

    public ConfigManager() {
        path = FabricLoader.getInstance().getConfigDir().resolve("alpine_visuals_v3.json");
    }

    public void save(VisualManager vm) {
        try {
            JsonObject root = new JsonObject();
            JsonObject mods = new JsonObject();
            for (VisualModule m : vm.getModules()) {
                JsonObject mo = new JsonObject();
                mo.addProperty("enabled", m.isEnabled());
                for (VisualModule.Setting s : m.getSettings()) {
                    if (s.isToggle) mo.addProperty("s_" + s.name, s.boolValue);
                    else mo.addProperty("s_" + s.name, s.value);
                }
                mods.add(m.getName(), mo);
            }
            root.add("modules", mods);
            try (Writer w = new FileWriter(path.toFile())) { GSON.toJson(root, w); }
        } catch (Exception e) { AlpineVisualsClient.LOGGER.error("Save fail", e); }
    }

    public void loadModules(VisualManager vm) {
        File f = path.toFile();
        if (!f.exists()) return;
        try (Reader r = new FileReader(f)) {
            JsonObject root = GSON.fromJson(r, JsonObject.class);
            if (root == null || !root.has("modules")) return;
            JsonObject mods = root.getAsJsonObject("modules");
            for (VisualModule m : vm.getModules()) {
                if (!mods.has(m.getName())) continue;
                JsonObject mo = mods.getAsJsonObject(m.getName());
                if (mo.has("enabled")) m.setEnabled(mo.get("enabled").getAsBoolean());
                for (VisualModule.Setting s : m.getSettings()) {
                    String k = "s_" + s.name;
                    if (!mo.has(k)) continue;
                    if (s.isToggle) s.boolValue = mo.get(k).getAsBoolean();
                    else s.value = mo.get(k).getAsFloat();
                }
            }
        } catch (Exception e) { AlpineVisualsClient.LOGGER.error("Load fail", e); }
    }

    public void savePositions(DragManager dm) {
        try {
            Path posPath = path.getParent().resolve("alpine_positions.json");
            JsonObject root = new JsonObject();
            for (Map.Entry<String, int[]> e : dm.getAllPositions().entrySet()) {
                JsonObject p = new JsonObject();
                p.addProperty("x", e.getValue()[0]);
                p.addProperty("y", e.getValue()[1]);
                root.add(e.getKey(), p);
            }
            try (Writer w = new FileWriter(posPath.toFile())) { GSON.toJson(root, w); }
        } catch (Exception e) { AlpineVisualsClient.LOGGER.error("Pos save fail", e); }
    }

    public void loadPositions(DragManager dm) {
        try {
            Path posPath = path.getParent().resolve("alpine_positions.json");
            File f = posPath.toFile();
            if (!f.exists()) return;
            try (Reader r = new FileReader(f)) {
                JsonObject root = GSON.fromJson(r, JsonObject.class);
                if (root == null) return;
                for (String key : root.keySet()) {
                    JsonObject p = root.getAsJsonObject(key);
                    dm.setPos(key, p.get("x").getAsInt(), p.get("y").getAsInt());
                }
            }
        } catch (Exception e) { AlpineVisualsClient.LOGGER.error("Pos load fail", e); }
    }
}
