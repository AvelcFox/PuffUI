package dev.puffui.api.element;

import net.minecraft.client.gui.DrawContext;

public abstract class HudElement {
    protected final String id;
    protected Anchor anchor;
    protected int offsetX;
    protected int offsetY;
    protected float scale;
    protected boolean enabled;
    protected dev.puffui.animation.Animation animation;

    public HudElement(String id) {
        this.id = id;
        this.anchor = Anchor.TOP_LEFT;
        this.offsetX = 0;
        this.offsetY = 0;
        this.scale = 1.0f;
        this.enabled = true;
    }

    public void update() {
        // Can be overridden by subclasses
    }

    public abstract void render(DrawContext context);

    public abstract int getWidth();
    public abstract int getHeight();

    public int getX(int screenWidth) {
        return switch (anchor) {
            case TOP_LEFT, CENTER_LEFT, BOTTOM_LEFT -> offsetX;
            case TOP_CENTER, CENTER, BOTTOM_CENTER -> screenWidth / 2 + offsetX;
            case TOP_RIGHT, CENTER_RIGHT, BOTTOM_RIGHT -> screenWidth + offsetX;
        };
    }

    public int getY(int screenHeight) {
        return switch (anchor) {
            case TOP_LEFT, TOP_CENTER, TOP_RIGHT -> offsetY;
            case CENTER_LEFT, CENTER, CENTER_RIGHT -> screenHeight / 2 + offsetY;
            case BOTTOM_LEFT, BOTTOM_CENTER, BOTTOM_RIGHT -> screenHeight + offsetY;
        };
    }

    public String getId() {
        return id;
    }

    public int getOffsetX() {
        return offsetX;
    }

    public void setOffsetX(int offsetX) {
        this.offsetX = offsetX;
    }

    public int getOffsetY() {
        return offsetY;
    }

    public void setOffsetY(int offsetY) {
        this.offsetY = offsetY;
    }

    public void setAnchor(Anchor anchor) {
        this.anchor = anchor;
    }

    public float getScale() {
        return scale;
    }

    public void setScale(float scale) {
        this.scale = scale;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setAnimation(dev.puffui.animation.Animation animation) {
        this.animation = animation;
        if (this.animation != null) {
            this.animation.start();
        }
    }

    public dev.puffui.animation.Animation getAnimation() {
        return animation;
    }
}
