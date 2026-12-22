package com.bottmc.itemsize;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.Locale;
import java.util.function.Consumer;

public class SizeScreen extends Screen {
    public SizeScreen() {
        super(Component.literal("Item Size"));
    }

    @Override
    protected void init() {
        int x = width / 2 - 100, y = height / 2;
        slider(x, y - 44, "Golden Apple", ItemSize.apple, 1, v -> ItemSize.apple = v);
        slider(x, y - 20, "Totem in Hand", ItemSize.totem, 1, v -> ItemSize.totem = v);
        slider(x, y + 4, "Totem Pop", ItemSize.pop, 2, v -> ItemSize.pop = v);

        addRenderableWidget(Button.builder(Component.literal("Reset"), b -> {
            ItemSize.apple = ItemSize.totem = ItemSize.pop = 1.0f;
            rebuildWidgets();
        }).bounds(x, y + 34, 98, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Done"), b -> onClose())
                .bounds(x + 102, y + 34, 98, 20).build());
    }

    private void slider(int x, int y, String name, float start, int max, Consumer<Float> set) {
        addRenderableWidget(new AbstractSliderButton(x, y, 200, 20, Component.empty(), start / (double) max) {
            { updateMessage(); }

            @Override
            protected void updateMessage() {
                setMessage(Component.literal(String.format(Locale.ROOT, "%s: %.2fx", name,
                        Math.round(value * max * 100) / 100f)));
            }

            @Override
            protected void applyValue() {
                set.accept(Math.round(value * max * 100) / 100f);
            }
        });
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
        g.fill(width / 2 - 112, height / 2 - 74, width / 2 + 112, height / 2 + 66, 0xB0101014);
        g.fill(width / 2 - 112, height / 2 - 74, width / 2 + 112, height / 2 - 72, 0xFFFFC83D);
        super.extractRenderState(g, mouseX, mouseY, delta);
        g.centeredText(font, title, width / 2, height / 2 - 63, 0xFFFFFFFF);
    }

    @Override
    public void removed() {
        ItemSize.save();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
