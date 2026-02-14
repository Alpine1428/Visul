package com.alpine.visuals.client.visual.modules;

import com.alpine.visuals.client.visual.VisualModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.particle.ParticleTypes;

public class AmbientParticlesModule extends VisualModule {
    public static boolean active = false;
    public final Setting density;
    private int tick = 0;

    public AmbientParticlesModule() {
        super("Ambient", "Floating firefly particles", Category.WORLD);
        density = addSetting("Density", 5, 1, 20);
    }

    @Override public void onEnable() { active = true; }
    @Override public void onDisable() { active = false; }

    @Override
    public void onTick(MinecraftClient c) {
        if (c.player == null || c.world == null) return;
        if (++tick % 3 != 0) return;
        double px = c.player.getX(), py = c.player.getY() + 1, pz = c.player.getZ();
        for (int i = 0; i < (int) density.value; i++) {
            c.world.addParticle(ParticleTypes.END_ROD,
                px + (Math.random() - 0.5) * 16, py + (Math.random() - 0.5) * 8,
                pz + (Math.random() - 0.5) * 16,
                (Math.random() - 0.5) * 0.01, 0.01, (Math.random() - 0.5) * 0.01);
        }
    }
}
