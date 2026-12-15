package com.s2client;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.opengl.GL11;
public class ESP extends Module {
    public ESP() { super("ESP"); }
    public void render(MatrixStack matrices, Camera camera, float tickDelta) {
        if (!enabled) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;
        RenderSystem.enableBlend();
        RenderSystem.disableDepthTest();
        GL11.glLineWidth(1.5f);
        Vec3d cp = camera.getPos();
        for (Entity e : mc.world.getEntities()) {
            if (!(e instanceof LivingEntity le) || le == mc.player) continue;
            if (le.isDead() || le.getHealth() <= 0) continue;
            Box b = le.getBoundingBox().expand(0.1);
            VertexConsumer lines = mc.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayer.getLines());
            WorldRenderer.drawBox(matrices, lines,
                b.minX - cp.x, b.minY - cp.y, b.minZ - cp.z,
                b.maxX - cp.x, b.maxY - cp.y, b.maxZ - cp.z,
                1f, 0.15f, 0.15f, 1f);
        }
        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
    }
}
