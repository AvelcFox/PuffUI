package dev.puffui.config;

import dev.puffui.api.element.Anchor;
import java.util.ArrayList;
import java.util.List;

public class GroupConfig {
    public Anchor anchor = Anchor.TOP_LEFT;
    public int offsetX = 0;
    public int offsetY = 0;
    public float scale = 1.0f;
    public List<String> members = new ArrayList<>();
}
