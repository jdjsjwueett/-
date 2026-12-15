package com.s2client;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
public class Aimbot extends Module {
    public float fov = 90f;
    public float smooth = 4f;
    public Aimbot() { super("Aimbot"); }
    @Override
    public void onTick() {
        if (!enabled) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;
        LivingEntity best = null;
        double bestAngle = fov;
        for (Entity e : mc.world.getEntities()) {
            if (!(e instanceof LivingEntity le) || le == mc.player) continue;
            if (le.isDead() || le.getHealth() <= 0) continue;
            Vec3d d = le.getPos().add(0, le.getHeight()/2.0, 0).subtract(mc.player.getEyePos());
            if (d.length() > 6.0) continue;
            float yaw = (float)(Math.toDegrees(Math.atan2(d.z, d.x)) - 90.0);
            float pitch = (float)(-Math.toDegrees(Math.atan2(d.y, Math.sqrt(d.x*d.x + d.z*d.z))));
            float dY = MathHelper.wrapDegrees(yaw - mc.player.getYaw());
            float dP = pitch - mc.player.getPitch();
            double ang = Math.sqrt(dY*dY + dP*dP);
            if (ang < bestAngle) { bestAngle = ang; best = le; }
        }
        if (best != null) {
            Vec3d d = best.getPos().add(0, best.getHeight()/2.0, 0).subtract(mc.player.getEyePos());
            float yaw = (float)(Math.toDegrees(Math.atan2(d.z, d.x)) - 90.0);
            float pitch = (float)(-Math.toDegrees(Math.atan2(d.y, Math.sqrt(d.x*d.x + d.z*d.z))));
            mc.player.setYaw(mc.player.getYaw() + MathHelper.wrapDegrees(yaw - mc.player.getYaw()) / smooth);
            mc.player.setPitch(mc.player.getPitch() + (pitch - mc.player.getPitch()) / smooth);
        }
    }
    }
