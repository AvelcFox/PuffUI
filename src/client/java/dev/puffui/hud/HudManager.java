package dev.puffui.hud;

import net.minecraft.client.gui.DrawContext;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

import dev.puffui.api.HudRegistry;
import dev.puffui.api.element.HudElement;

public class HudManager implements HudRegistry {
    private final Map<String, HudElement> elements = new LinkedHashMap<>();

    @Override
    public void register(HudElement element) {
        dev.puffui.theme.Theme currentTheme = dev.puffui.PuffUIClient.THEME_MANAGER.getCurrentTheme();
        if (currentTheme != null) {
            dev.puffui.config.ElementConfig config = currentTheme.getConfig().elements.get(element.getId());
            if (config != null) {
                element.setAnchor(config.anchor);
                element.setOffsetX(config.offsetX);
                element.setOffsetY(config.offsetY);
                element.setScale(config.scale);
                element.setEnabled(config.enabled);
            }
        }
        elements.put(element.getId(), element);
    }

    public HudElement getElement(String id) {
        return elements.get(id);
    }

    public Collection<HudElement> getAllElements() {
        return Collections.unmodifiableCollection(elements.values());
    }

    public void updateAll() {
        for (HudElement element : elements.values()) {
            element.update();
        }
    }

    public void renderAll(DrawContext context) {
        int screenWidth = context.getScaledWindowWidth();
        int screenHeight = context.getScaledWindowHeight();
        dev.puffui.theme.Theme theme = dev.puffui.PuffUIClient.THEME_MANAGER.getCurrentTheme();
        if (theme == null) return;

        dev.puffui.config.ThemeConfig themeConfig = theme.getConfig();

        for (HudElement element : elements.values()) {
            if (!element.isEnabled()) continue;

            dev.puffui.config.ElementConfig elementConfig = themeConfig.elements.get(element.getId());
            if (elementConfig == null) continue; // Should not happen if config is synced

            context.getMatrices().push();

            int x, y;
            float groupScale = 1.0f;

            if (elementConfig.group != null && themeConfig.groups.containsKey(elementConfig.group)) {
                dev.puffui.config.GroupConfig groupConfig = themeConfig.groups.get(elementConfig.group);

                // TODO: A proper implementation would use getX/getY on the group config
                int groupX = groupConfig.offsetX;
                int groupY = groupConfig.offsetY;
                groupScale = groupConfig.scale;

                x = groupX + element.getOffsetX();
                y = groupY + element.getOffsetY();
            } else {
                x = element.getX(screenWidth);
                y = element.getY(screenHeight);
            }

            // Apply transformations
            float animX = 0, animY = 0;
            if (element.getAnimation() instanceof dev.puffui.animation.SlideInAnimation slide) {
                animX = slide.getXOffset();
                animY = slide.getYOffset();
            }

            context.getMatrices().translate(x + animX, y + animY, 0);
            context.getMatrices().scale(element.getScale() * groupScale, element.getScale() * groupScale, 1.0f);

            if (element.getAnimation() != null) {
                element.getAnimation().apply(context);
            }

            element.render(context);

            context.getMatrices().pop();
        }
    }
}
