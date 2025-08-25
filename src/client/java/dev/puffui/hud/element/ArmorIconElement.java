package dev.puffui.hud.element;

import dev.puffui.api.element.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;

public class ArmorIconElement extends HudElement {

    private final int armorIndex; // 0-3, for boots, leggings, chest, helmet

    public ArmorIconElement(int armorIndex) {
        super("armor_" + armorIndex);
        this.armorIndex = armorIndex;
    }

    @Override
    public void render(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        // Armor inventory slots are reversed: 3=helmet, 2=chest, 1=leggings, 0=boots
        ItemStack armorStack = client.player.getInventory().getArmorStack(3 - this.armorIndex);

        if (!armorStack.isEmpty()) {
            context.drawItem(armorStack, 0, 0);
        }
    }

    @Override
    public int getWidth() {
        return 16;
    }

    @Override
    public int getHeight() {
        return 16;
    }
}
