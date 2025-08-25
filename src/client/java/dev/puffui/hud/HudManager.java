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

        for (HudElement element : elements.values()) {
            if (element.isEnabled()) {
                context.getMatrices().push();

                // Calculate position based on anchor and offset
                int x = element.getX(screenWidth);
                int y = element.getY(screenHeight);

                // Apply transformations
                float animX = 0, animY = 0;
                if (element.getAnimation() instanceof dev.puffui.animation.SlideInAnimation slide) {
                    animX = slide.getXOffset();
                    animY = slide.getYOffset();
                }

                context.getMatrices().translate(x + animX, y + animY, 0);
                context.getMatrices().scale(element.getScale(), element.getScale(), 1.0f);

                if (element.getAnimation() != null) {
                    element.getAnimation().apply(context);
                }

                element.render(context);

                context.getMatrices().pop();
            }
        }
    }
}
