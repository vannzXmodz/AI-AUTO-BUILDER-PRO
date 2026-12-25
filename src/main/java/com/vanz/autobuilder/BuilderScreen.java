package com.vanz.autobuilder;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class BuilderScreen extends Screen {

public BuilderScreen() {
    super(Component.literal("AI AUTO BUILDER PRO"));
}
@Override
protected void init() {
    int cx = this.width / 2;
    int cy = this.height / 2;
    addRenderableWidget(Button.builder(
        Component.literal("SCAN SCHEMATICS"),
        button -> SchematicManager.scan()
    ).bounds(cx - 100, cy + 25, 200, 22).build());
    addRenderableWidget(Button.builder(
        Component.literal("CLOSE"),
        button -> onClose()
    ).bounds(cx - 100, cy + 55, 200, 22).build());
}
@Override
public void render(
    GuiGraphics graphics,
    int mouseX,
    int mouseY,
    float delta
) {
    renderBackground(graphics, mouseX, mouseY, delta);
    int cx = this.width / 2;
    int cy = this.height / 2;
    graphics.fill(
        cx - 125, cy - 75,
        cx + 125, cy + 85,
        0xEE101722
    );
    graphics.drawCenteredString(
        font,
        "AI AUTO BUILDER PRO",
        cx, cy - 55,
        0x55DDEE
    );
    graphics.drawCenteredString(
        font,
        "SCHEMATICS: " + SchematicManager.getFiles().size(),
        cx, cy - 20,
        0xFFFFFF
    );
    graphics.drawCenteredString(
        font,
        "RIGHT SHIFT - OPEN MENU",
        cx, cy - 5,
        0xAAAAAA
    );
    super.render(graphics, mouseX, mouseY, delta);
}
@Override
public boolean isPauseScreen() {
    return false;
}

}
