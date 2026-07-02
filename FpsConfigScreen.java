package com.example.fpsmenumod.gui;

import com.example.fpsmenumod.FpsConfig;
import com.example.fpsmenumod.client.FpsMenuModClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class FpsConfigScreen extends Screen {
    private final Screen parent;
    private final FpsConfig cfg = FpsConfig.get();

    public FpsConfigScreen(Screen parent) {
        super(Text.literal("FPS Ayarlari"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int y = this.height / 2 - 80;
        int spacing = 24;
        int w = 220;

        addToggle(centerX, y, w, "Bulutlari kapat", () -> cfg.disableClouds, v -> cfg.disableClouds = v);
        y += spacing;
        addToggle(centerX, y, w, "Sisi kapat", () -> cfg.disableFog, v -> cfg.disableFog = v);
        y += spacing;
        addToggle(centerX, y, w, "Minimal parcaciklar", () -> cfg.minimalParticles, v -> cfg.minimalParticles = v);
        y += spacing;
        addToggle(centerX, y, w, "Varlik golgelerini kapat", () -> cfg.disableEntityShadows, v -> cfg.disableEntityShadows = v);
        y += spacing;
        addToggle(centerX, y, w, "Vsync", () -> cfg.vsync, v -> cfg.vsync = v);
        y += spacing;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Uygula ve Kaydet"),
                b -> {
                    cfg.save();
                    FpsMenuModClient.applySettings(cfg);
                }
        ).dimensions(centerX - w / 2, y, w, 20).build());
        y += spacing;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Geri"),
                b -> this.client.setScreen(parent)
        ).dimensions(centerX - w / 2, y, w, 20).build());
    }

    private void addToggle(int centerX, int y, int w, String label,
                            java.util.function.Supplier<Boolean> getter,
                            java.util.function.Consumer<Boolean> setter) {
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal(label + ": " + (getter.get() ? "Acik" : "Kapali")),
                b -> {
                    setter.accept(!getter.get());
                    b.setMessage(Text.literal(label + ": " + (getter.get() ? "Acik" : "Kapali")));
                }
        ).dimensions(centerX - w / 2, y, w, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 40, 0xFFFFFF);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
