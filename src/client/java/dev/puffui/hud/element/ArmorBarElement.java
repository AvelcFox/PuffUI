package dev.puffui.hud.element;

import dev.puffui.api.element.HudElement;
import net.minecraft.client.gui.DrawContext;
import java.util.ArrayList;
import java.util.List;

public class ArmorBarElement extends HudElement {

    private final List<ArmorIconElement> armorIcons = new ArrayList<>();

    public ArmorBarElement() {
        super("armor_bar");
        for (int i = 0; i < 4; i++) {
            armorIcons.add(new ArmorIconElement(i));
        }
    }

    @Override
    public void render(DrawContext context) {
        // This element itself doesn't render. It only manages its children.
    }

    @Override
    public void update() {
        // No per-frame state update needed for armor icons, as the
        // ArmorIconElement itself checks the player's inventory during render.
    }

    public List<ArmorIconElement> getArmorIconElements() {
        return armorIcons;
    }

    @Override
    public int getWidth() {
        return 16 * 4;
    }

    @Override
    public int getHeight() {
        return 16;
    }
}
