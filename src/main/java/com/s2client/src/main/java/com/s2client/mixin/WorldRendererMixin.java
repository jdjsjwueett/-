package com.s2client.mixin;
import com.s2client.ESP;
import com.s2client.S2Client;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(WorldRenderer.class)
public class WorldRendererMixin {
    @Inject(method = "render", at = @At("RETURN"))
    private void onRender(MatrixStack m, float td, long lt, boolean rbo,
                          Camera cam, GameRenderer gr, LightmapTextureManager lm,
                          Matrix4f pm, CallbackInfo ci) {
        for (var mod : S2Client.MODULES)
            if (mod instanceof ESP esp) esp.render(m, cam, td);
    }
}
