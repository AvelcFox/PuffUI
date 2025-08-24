package dev.puffui.screen;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class PuffUIConfigScreen extends Screen {
    private final Screen parent;

    public PuffUIConfigScreen(Screen parent) {
        super(Text.literal("PuffUI Config"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Open HUD Editor"), button -> {
            this.client.setScreen(new HudEditorScreen());
        }).dimensions(this.width / 2 - 100, this.height / 2 - 10, 200, 20).build());
    }

    @Override
    public void close() {
        this.client.setScreen(parent);
    }
}
