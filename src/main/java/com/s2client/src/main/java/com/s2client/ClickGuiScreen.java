package com.s2client;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
public class ClickGuiScreen extends Screen {
    public ClickGuiScreen() { super(Text.literal("S2 Client")); }
    @Override
    public void render(DrawContext ctx, int mx, int my, float d) {
        this.renderBackground(ctx, mx, my, d);
        int x = 20, y = 20;
        for (Module m : S2Client.MODULES) {
            ctx.drawText(this.textRenderer,
                (m.enabled ? "[on]  " : "[off] ") + m.name,
                x, y, m.enabled ? 0xFF33FF33 : 0xFFAAAAAA, true);
            y += 12;
        }
        super.render(ctx, mx, my, d);
    }
    @Override
    public boolean mouseClicked(double mx, double my, int btn) {
        int y = 20;
        for (Module m : S2Client.MODULES) {
            if (mx >= 20 && mx <= 120 && my >= y && my < y + 12) { m.toggle(); return true; }
            y += 12;
        }
        return super.mouseClicked(mx, my, btn);
    }
    @Override public boolean shouldPause() { return false; }
}
