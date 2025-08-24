package dev.puffui.hud.element;

import dev.puffui.api.element.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;

import dev.puffui.api.element.Anchor;

public class HotbarSlotElement extends HudElement {

    private final int slotIndex;

    public HotbarSlotElement(int slotIndex) {
        super("hotbar_slot_" + slotIndex);
        this.slotIndex = slotIndex;
        this.anchor = Anchor.BOTTOM_CENTER;
        this.offsetX = -90 + (slotIndex * 20); // Centered hotbar default
        this.offsetY = -22;
    }

    @Override
    public void render(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return;
        }

        ItemStack itemStack = client.player.getInventory().getStack(this.slotIndex);

        // We need to re-implement the logic to draw the slot texture,
        // the item stack, and the durability bar.
        // For now, let's just draw the item itself.
        if (!itemStack.isEmpty()) {
            context.drawItem(itemStack, 3, 3); // Draw item with a small offset
        }
    }

    @Override
    public int getWidth() {
        return 22; // Slot width
    }

    @Override
    public int getHeight() {
        return 22; // Slot height
    }
}
