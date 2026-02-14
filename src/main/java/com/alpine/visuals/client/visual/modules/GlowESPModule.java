package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.passive.AnimalEntity;

public class GlowESPModule extends VisualModule {
    public static boolean active = false;
    public final Setting players;
    public final Setting hostiles;
    public final Setting animals;

    public GlowESPModule() {
        super("Glow ESP", "Glowing entity outlines", Category.RENDER);
        players = addSetting("Players", true);
        hostiles = addSetting("Hostiles", true);
        animals = addSetting("Animals", false);
    }

    @Override
    public void onEnable() { active = true; }

    @Override
    public void onDisable() {
        active = false;
        MinecraftClient c = MinecraftClient.getInstance();
        if (c.world != null) {
            for (Entity e : c.world.getEntities()) {
                if (e != c.player) e.setGlowing(false);
            }
        }
    }

    @Override
    public void onTick(MinecraftClient c) {
        if (c.world == null) return;
        for (Entity e : c.world.getEntities()) {
            if (e == c.player) continue;
            boolean g = false;
            if (e instanceof PlayerEntity && players.boolValue) g = true;
            if (e instanceof HostileEntity && hostiles.boolValue) g = true;
            if (e instanceof AnimalEntity && animals.boolValue) g = true;
            e.setGlowing(g);
        }
    }
}
