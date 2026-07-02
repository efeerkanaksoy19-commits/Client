package com.example.fpsmenumod.client;

import com.example.fpsmenumod.FpsConfig;
import com.example.fpsmenumod.gui.FpsConfigScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class FpsMenuModClient implements ClientModInitializer {

    private static KeyBinding toggleNameTagKey;

    @Override
    public void onInitializeClient() {
        // Ayarlari baslangicta yukle ve uygula
        applySettings(FpsConfig.get());

        // "5" tusu: HUD uzerinde isim + ejderha ikonu gosterip gizler (sadece bize gorunur)
        toggleNameTagKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.fpsmenumod.toggle_nametag",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_5,
                "category.fpsmenumod"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleNameTagKey.wasPressed()) {
                HudOverlay.visible = !HudOverlay.visible;
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickDelta) -> HudOverlay.render(drawContext));

        // Ana menuye (TitleScreen) ozel bir buton ekle
        ScreenEvents.AFTER_INIT.register((screen, access, scaledWidth, scaledHeight) -> {
            if (screen instanceof TitleScreen) {
                int buttonWidth = 100;
                int buttonHeight = 20;
                int x = scaledWidth - buttonWidth - 5;
                int y = 5;

                ButtonWidget fpsButton = ButtonWidget.builder(
                        Text.literal("FPS Ayarlari"),
                        button -> {
                            var client = net.minecraft.client.MinecraftClient.getInstance();
                            client.setScreen(new FpsConfigScreen(screen));
                        }
                ).dimensions(x, y, buttonWidth, buttonHeight).build();

                access.addDrawable(fpsButton);
            }
        });
    }

    /**
     * Kaydedilmis config'e gore vanilla GameOptions degerlerini uygular.
     * Not: Bazi getter isimleri Minecraft/Yarn surumune gore degisebilir.
     * Derleme sirasinda hata alirsan IDE'de "client.options." yazip
     * otomatik tamamlamadan doğru metod adini kontrol et.
     */
    public static void applySettings(FpsConfig cfg) {
        var client = net.minecraft.client.MinecraftClient.getInstance();
        if (client == null || client.options == null) return;

        var options = client.options;
        try {
            options.getViewDistance().setValue(cfg.renderDistance);
            options.getMaxFps().setValue(cfg.maxFps);
            options.getEnableVsync().setValue(cfg.vsync);
            options.getEntityShadows().setValue(!cfg.disableEntityShadows);

            if (cfg.minimalParticles) {
                options.getParticles().setValue(net.minecraft.client.option.ParticlesMode.MINIMAL);
            }
            if (cfg.disableClouds) {
                options.getCloudRenderMode().setValue(net.minecraft.client.option.CloudRenderMode.OFF);
            }
            if (cfg.disableAmbientOcclusion) {
                options.getAo().setValue(net.minecraft.client.option.AoMode.OFF);
            }
            options.write();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
