package com.s2client;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import java.util.ArrayList;
import java.util.List;
public class S2Client implements ClientModInitializer {
    public static final List<Module> MODULES = new ArrayList<>();
    public static KeyBinding clickGuiKey;
    @Override
    public void onInitializeClient() {
        MODULES.add(new KillAura());
        MODULES.add(new Aimbot());
        MODULES.add(new ESP());
        clickGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.s2client.clickgui", InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT, "S2 Client"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (clickGuiKey.wasPressed()) client.setScreen(new ClickGuiScreen());
            for (Module m : MODULES) m.onTick();
        });
    }
}
