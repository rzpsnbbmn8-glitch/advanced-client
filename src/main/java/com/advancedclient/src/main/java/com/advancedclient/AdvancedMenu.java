package com.advancedclient;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import java.util.HashMap;
import java.util.Map;

public class AdvancedMenu extends Screen {

    private int page = 0;
    private static final String[][] FEATURES = {
        {"Auto Totem", "Chest ESP", "Ender Chest ESP", "Player ESP"},
        {"Shulker ESP", "Freecam", "Fullbright", "Zoom"},
        {"Toggle Sprint", "Coordinates", "FPS Counter", "Armor HUD"},
        {"Keystrokes", "Totem Counter", "Settings", "About"}
    };

    private static final Map<String, Boolean> toggles = new HashMap<>();

    public AdvancedMenu() {
        super(Text.literal("ADVANCED CLIENT"));
    }

    private void changePage(int newPage) {
        if (newPage >= 0 && newPage < FEATURES.length) {
            client.setScreen(new AdvancedMenu(newPage));
        }
    }

    public AdvancedMenu(int page) {
        this();
        this.page = page;
    }

    @Override
    protected void init() {
        int center = width / 2;

        for (int i = 0; i < FEATURES[page].length; i++) {
            String feature = FEATURES[page][i];
            boolean enabled = toggles.getOrDefault(feature, false);

            addDrawableChild(ButtonWidget.builder(
                Text.literal(feature + ": " + (enabled ? "ON" : "OFF")),
                button -> {
                    boolean next = !toggles.getOrDefault(feature, false);
                    toggles.put(feature, next);
                    button.setMessage(Text.literal(
                        feature + ": " + (next ? "ON" : "OFF")
                    ));
                }
            ).dimensions(center - 100, 65 + i * 35, 200, 28).build());
        }

        addDrawableChild(ButtonWidget.builder(
            Text.literal("<"),
            button -> changePage(page - 1)
        ).dimensions(center - 100, 220, 40, 25).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal(">"),
            button -> changePage(page + 1)
        ).dimensions(center + 60, 220, 40, 25).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("CLOSE"),
            button -> close()
        ).dimensions(center - 50, 255, 100, 25).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);

        context.drawCenteredTextWithShadow(
            textRenderer,
            "ADVANCED CLIENT",
            width / 2,
            25,
            0x55DDFF
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            "PAGE " + (page + 1) + " / " + FEATURES.length,
            width / 2,
            45,
            0xFFFFFF
        );

        super.render(context, mouseX, mouseY, delta);
    }
}
