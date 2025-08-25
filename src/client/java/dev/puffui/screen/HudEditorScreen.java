package dev.puffui.screen;

import dev.puffui.PuffUIClient;
import dev.puffui.api.element.HudElement;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import java.util.ArrayList;
import java.util.List;

public class HudEditorScreen extends Screen {

    private HudElement selectedElement = null;
    private dev.puffui.config.GroupConfig selectedGroup = null;
    private List<HudElement> groupMembers = new ArrayList<>();
    private int dragStartX, dragStartY;

    public HudEditorScreen() {
        super(Text.literal("PuffUI HUD Editor"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.renderBackground(context);
        PuffUIClient.HUD_MANAGER.renderAll(context);

        dev.puffui.theme.Theme theme = PuffUIClient.THEME_MANAGER.getCurrentTheme();
        if (theme != null) {
            // Draw group bounding boxes
            for (dev.puffui.config.GroupConfig group : theme.getConfig().groups.values()) {
                int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
                int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;
                boolean groupHasVisibleElements = false;

                for (String elementId : group.members) {
                    HudElement element = PuffUIClient.HUD_MANAGER.getElement(elementId);
                    if (element != null && element.isEnabled()) {
                        groupHasVisibleElements = true;
                        int x = element.getX(context.getScaledWindowWidth());
                        int y = element.getY(context.getScaledWindowHeight());
                        minX = Math.min(minX, x);
                        minY = Math.min(minY, y);
                        maxX = Math.max(maxX, x + element.getWidth());
                        maxY = Math.max(maxY, y + element.getHeight());
                    }
                }
                if (groupHasVisibleElements) {
                    context.drawBorder(minX - 4, minY - 4, (maxX - minX) + 8, (maxY - minY) + 8, 0xFF00FFFF);
                }
            }

            // Draw element bounding boxes
            for (HudElement element : PuffUIClient.HUD_MANAGER.getAllElements()) {
                if (element.isEnabled()) {
                    int x = element.getX(context.getScaledWindowWidth());
                    int y = element.getY(context.getScaledWindowHeight());
                    int width = element.getWidth();
                    int height = element.getHeight();
                    context.drawBorder(x - 2, y - 2, width + 4, height + 4, 0xFFFFFFFF);
                }
            }
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            dev.puffui.theme.Theme theme = PuffUIClient.THEME_MANAGER.getCurrentTheme();
            if (theme == null) return super.mouseClicked(mouseX, mouseY, button);

            for (HudElement element : PuffUIClient.HUD_MANAGER.getAllElements()) {
                int x = element.getX(this.width);
                int y = element.getY(this.height);
                int width = element.getWidth();
                int height = element.getHeight();

                if (mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height) {
                    this.selectedElement = element;
                    this.dragStartX = (int) mouseX;
                    this.dragStartY = (int) mouseY;

                    dev.puffui.config.ElementConfig elementConfig = theme.getConfig().elements.get(element.getId());
                    if (elementConfig != null && elementConfig.group != null) {
                        this.selectedGroup = theme.getConfig().groups.get(elementConfig.group);
                        this.groupMembers.clear();
                        if (this.selectedGroup != null) {
                            for (String memberId : this.selectedGroup.members) {
                                this.groupMembers.add(PuffUIClient.HUD_MANAGER.getElement(memberId));
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (this.selectedElement == null) return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);

        int dragDeltaX = (int) (mouseX - this.dragStartX);
        int dragDeltaY = (int) (mouseY - this.dragStartY);

        if (this.selectedGroup != null && !this.groupMembers.isEmpty()) {
            for (HudElement member : this.groupMembers) {
                member.setOffsetX(member.getOffsetX() + dragDeltaX);
                member.setOffsetY(member.getOffsetY() + dragDeltaY);
            }
        } else {
            selectedElement.setOffsetX(selectedElement.getOffsetX() + dragDeltaX);
            selectedElement.setOffsetY(selectedElement.getOffsetY() + dragDeltaY);
        }

        this.dragStartX = (int) mouseX;
        this.dragStartY = (int) mouseY;
        return true;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0 && this.selectedElement != null) {
            dev.puffui.theme.Theme theme = PuffUIClient.THEME_MANAGER.getCurrentTheme();
            if (theme != null) {
                if (this.selectedGroup != null) {
                    for (HudElement member : this.groupMembers) {
                        saveElementConfig(theme, member);
                    }
                } else {
                    saveElementConfig(theme, this.selectedElement);
                }
                theme.getConfig().save(theme.getPath());
            }

            this.selectedElement = null;
            this.selectedGroup = null;
            this.groupMembers.clear();
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    private void saveElementConfig(dev.puffui.theme.Theme theme, HudElement element) {
        dev.puffui.config.ElementConfig config = theme.getConfig().elements.computeIfAbsent(
            element.getId(), k -> new dev.puffui.config.ElementConfig());

        config.offsetX = element.getOffsetX();
        config.offsetY = element.getOffsetY();
    }

    @Override
    public boolean shouldPause() {
        return true;
    }
}
