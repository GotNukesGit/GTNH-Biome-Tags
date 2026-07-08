package com.samelon.biometagshud.client;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.MathHelper;
import net.minecraft.world.biome.BiomeGenBase;

import com.samelon.biometagshud.Config;

/**
 * Drag-and-drop position editor for the overlay. Opened from the Mods list Config button or via keybinding. Drag the
 * tag box anywhere; on close, the position is saved as the nearest screen corner plus offsets, so it stays put across
 * resolution changes.
 */
public class PositionGui extends GuiScreen {

    private final GuiScreen parent;
    private List<String> lines = new ArrayList<>();
    private int boxX, boxY, boxW, boxH;
    private boolean dragging;
    private int grabDX, grabDY;

    public PositionGui() {
        this(null);
    }

    public PositionGui(GuiScreen parent) {
        this.parent = parent;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        buttonList.add(new GuiButton(0, width / 2 - 40, height - 28, 80, 20, "Done"));

        lines = new ArrayList<>();
        if (mc.theWorld != null && mc.thePlayer != null) {
            BiomeGenBase biome = mc.theWorld.getBiomeGenForCoords(
                MathHelper.floor_double(mc.thePlayer.posX),
                MathHelper.floor_double(mc.thePlayer.posZ));
            if (biome != null) {
                lines = BiomeTagsOverlay.buildLines(fontRendererObj, biome);
            }
        }
        if (lines.isEmpty()) {
            lines.add("HOT, SANDY, DRY");
        }

        boxW = 0;
        for (String line : lines) {
            boxW = Math.max(boxW, fontRendererObj.getStringWidth(line));
        }
        boxH = lines.size() * (fontRendererObj.FONT_HEIGHT + 1);

        final boolean right = Config.anchor.endsWith("RIGHT");
        final boolean bottom = Config.anchor.startsWith("BOTTOM");
        boxX = right ? width - Config.offsetX - boxW : Config.offsetX;
        boxY = bottom ? height - Config.offsetY - boxH : Config.offsetY;
        clampBox();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawRect(0, 0, width, height, 0x30000000);
        drawCenteredString(fontRendererObj, "Drag the tag box where you want it", width / 2, 8, 0xFFFFFF);
        drawCenteredString(fontRendererObj, "Position is saved when you close this screen", width / 2, 20, 0xAAAAAA);

        drawRect(boxX - 2, boxY - 2, boxX + boxW + 2, boxY + boxH + 2, dragging ? 0x8800AA00 : 0x66000000);

        final boolean right = boxX + boxW / 2 > width / 2;
        int y = boxY;
        for (String line : lines) {
            final int x = right ? boxX + boxW - fontRendererObj.getStringWidth(line) : boxX;
            fontRendererObj.drawStringWithShadow(line, x, y, Config.color);
            y += fontRendererObj.FONT_HEIGHT + 1;
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int button) {
        super.mouseClicked(mouseX, mouseY, button);
        if (button == 0 && mouseX >= boxX - 2
            && mouseX <= boxX + boxW + 2
            && mouseY >= boxY - 2
            && mouseY <= boxY + boxH + 2) {
            dragging = true;
            grabDX = mouseX - boxX;
            grabDY = mouseY - boxY;
        }
    }

    @Override
    protected void mouseClickMove(int mouseX, int mouseY, int lastButtonClicked, long timeSinceMouseClick) {
        super.mouseClickMove(mouseX, mouseY, lastButtonClicked, timeSinceMouseClick);
        if (dragging) {
            boxX = mouseX - grabDX;
            boxY = mouseY - grabDY;
            clampBox();
        }
    }

    @Override
    protected void mouseMovedOrUp(int mouseX, int mouseY, int state) {
        super.mouseMovedOrUp(mouseX, mouseY, state);
        if (state != -1) {
            dragging = false;
        }
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        if (button.id == 0) {
            mc.displayGuiScreen(parent);
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) {
        if (keyCode == 1) { // ESC
            mc.displayGuiScreen(parent);
            return;
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    public void onGuiClosed() {
        final boolean right = boxX + boxW / 2 > width / 2;
        final boolean bottom = boxY + boxH / 2 > height / 2;
        final int offX = right ? width - boxX - boxW : boxX;
        final int offY = bottom ? height - boxY - boxH : boxY;
        Config.setPosition((bottom ? "BOTTOM_" : "TOP_") + (right ? "RIGHT" : "LEFT"), offX, offY);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    private void clampBox() {
        boxX = Math.max(0, Math.min(boxX, width - boxW));
        boxY = Math.max(0, Math.min(boxY, height - boxH));
    }
}
