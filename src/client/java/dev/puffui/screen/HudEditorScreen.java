package dev.puffui.screen;

import dev.puffui.PuffUIClient;
import dev.puffui.api.element.HudElement;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class HudEditorScreen extends Screen {

    private HudElement selectedElement = null;
    private int dragStartX, dragStartY;

    public HudEditorScreen() {
        super(Text.literal("PuffUI HUD Editor"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Render a semi-transparent background
        super.renderBackground(context);

        // Render all the HUD elements
        PuffUIClient.HUD_MANAGER.renderAll(context);

        // Draw a bounding box around each element
        for (HudElement element : PuffUIClient.HUD_MANAGER.getAllElements()) {
            if (element.isEnabled()) {
                int x = element.getX(context.getScaledWindowWidth());
                int y = element.getY(context.getScaledWindowHeight());
                int width = element.getWidth();
                int height = element.getHeight();
                // Draw a simple white border around the element
                context.drawBorder(x - 2, y - 2, width + 4, height + 4, 0xFFFFFFFF);
            }
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) { // Left mouse button
            for (HudElement element : PuffUIClient.HUD_MANAGER.getAllElements()) {
                int x = element.getX(this.width);
                int y = element.getY(this.height);
                int width = element.getWidth();
                int height = element.getHeight();

                if (mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height) {
                    this.selectedElement = element;
                    this.selectedElement = element;
                    this.dragStartX = (int) mouseX - element.getOffsetX();
                    this.dragStartY = (int) mouseY - element.getOffsetY();
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (this.selectedElement != null) {
            // This is a simple implementation. A better one would account for anchors.
            // For now, we assume all offsets are relative to the top-left.
            // This will be improved when we add config saving/loading.
            selectedElement.setOffsetX((int) mouseX - this.dragStartX);
            selectedElement.setOffsetY((int) mouseY - this.dragStartY);
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0 && this.selectedElement != null) {
            this.selectedElement = null;
            // Here we would later add logic to save the new coordinates to the config file.
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return true;
    }
}
