package dev.puffui.animation;

public abstract class Animation {
    protected final int duration; // in milliseconds
    protected long startTime;
    protected boolean running = false;

    public Animation(int duration) {
        this.duration = duration;
    }

    public void start() {
        this.startTime = System.currentTimeMillis();
        this.running = true;
    }

    public void stop() {
        this.running = false;
    }

    public boolean isRunning() {
        return running;
    }

    protected float getProgress() {
        if (!running) {
            return 0;
        }
        long now = System.currentTimeMillis();
        float progress = (float) (now - startTime) / duration;
        if (progress >= 1.0f) {
            progress = 1.0f;
            stop();
        }
        return progress;
    }

    public abstract void apply(net.minecraft.client.gui.DrawContext context);
}
