package com.example.fpsmenumod.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

/**
 * "5" tusuna basildiginda ekranin sol ust kosesinde oyuncunun ismini
 * ve yaninda bir ejderha kafasi ikonunu gosterip gizleyen basit HUD.
 * Bu SADECE bu mod'u kullanan kisiye gorunur (baskalarina, dunyaya
 * yansitilmiyor) - tamamen client-side, ekran ustu bir gosterge.
 */
public class HudOverlay {
    public static boolean visible = false;

    private static final Identifier DRAGON_ICON =
            Identifier.of("fpsmenumod", "textures/gui/dragon_head.png");

    private static final int ICON_SIZE = 20;
    private static final int MARGIN_X = 8;
    private static final int MARGIN_Y = 8;

    public static void render(DrawContext context) {
        if (!visible) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        String name = "Kasumi";

        int iconX = MARGIN_X;
        int iconY = MARGIN_Y;

        // Ejderha kafasi ikonu (32x32 kaynak, ekrana ICON_SIZE boyutunda ciziliyor)
        // NOT: drawTexture metod imzasi Minecraft/Yarn surumune gore degisebilir.
        // Derleme hatasi alirsan IDE'de DrawContext.drawTexture(...) asiri
        // yuklerini (overload) kontrol edip parametre sirasini duzelt.
        context.drawTexture(
                DRAGON_ICON,
                iconX, iconY,
                0, 0,
                ICON_SIZE, ICON_SIZE,
                32, 32
        );

        // Isim yazisi ikonun saginda, dikeyde ortalanmis
        int textX = iconX + ICON_SIZE + 6;
        int textY = iconY + (ICON_SIZE - client.textRenderer.fontHeight) / 2;
        context.drawTextWithShadow(client.textRenderer, name, textX, textY, 0xFFD9A0);
    }
}
