package com.samelon.biometagshud.client;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.MathHelper;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.BiomeDictionary;

import com.samelon.biometagshud.Config;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;

/**
 * Renders the BiomeDictionary tags of the biome the player is standing in as a small HUD overlay,
 * anchored to a configurable screen corner (default: top-right, below a typical minimap).
 */
public class BiomeTagsOverlay {

    /** Runtime visibility toggle, flipped by the (optional) keybinding. Not persisted. */
    public static boolean hudVisible = true;

    private int lastBiomeId = Integer.MIN_VALUE;
    private int lastDimensionId = Integer.MIN_VALUE;
    private List<String> lines = new ArrayList<>();

    @SubscribeEvent
    public void onRenderText(RenderGameOverlayEvent.Text event) {
        if (!Config.enabled || !hudVisible) return;

        final Minecraft mc = Minecraft.getMinecraft();
        if (mc.theWorld == null || mc.thePlayer == null) return;
        if (mc.currentScreen instanceof PositionGui) return;
        if (Config.hideWithDebugScreen && mc.gameSettings.showDebugInfo) return;

        final int bx = MathHelper.floor_double(mc.thePlayer.posX);
        final int bz = MathHelper.floor_double(mc.thePlayer.posZ);
        final BiomeGenBase biome = mc.theWorld.getBiomeGenForCoords(bx, bz);
        if (biome == null) return;

        final FontRenderer fr = mc.fontRenderer;
        final int dim = mc.thePlayer.dimension;
        if (biome.biomeID != lastBiomeId || dim != lastDimensionId) {
            lastBiomeId = biome.biomeID;
            lastDimensionId = dim;
            lines = buildLines(fr, biome);
        }
        if (lines.isEmpty()) return;

        final ScaledResolution res = event.resolution;
        final int screenW = res.getScaledWidth();
        final int screenH = res.getScaledHeight();
        final int lineHeight = fr.FONT_HEIGHT + 1;
        final boolean right = Config.anchor.endsWith("RIGHT");
        final boolean bottom = Config.anchor.startsWith("BOTTOM");

        int y = bottom ? screenH - Config.offsetY - lines.size() * lineHeight : Config.offsetY;
        for (String line : lines) {
            final int x = right ? screenW - Config.offsetX - fr.getStringWidth(line) : Config.offsetX;
            if (Config.textShadow) {
                fr.drawStringWithShadow(line, x, y, Config.color);
            } else {
                fr.drawString(line, x, y, Config.color);
            }
            y += lineHeight;
        }
    }

    /** Builds the display lines (sorted tag names, wrapped to Config.maxLineWidth) for the given biome. */
    public static List<String> buildLines(FontRenderer fr, BiomeGenBase biome) {
        final List<String> result = new ArrayList<>();

        final BiomeDictionary.Type[] types = BiomeDictionary.getTypesForBiome(biome);
        if (types.length == 0) {
            if (Config.showWhenNoTags) {
                result.add("(no tags)");
            }
            return result;
        }

        final String[] names = new String[types.length];
        for (int i = 0; i < types.length; i++) {
            names[i] = types[i].name();
        }
        Arrays.sort(names);

        StringBuilder current = new StringBuilder();
        for (String name : names) {
            if (current.length() == 0) {
                current.append(name);
                continue;
            }
            final String candidate = current + Config.separator + name;
            if (Config.maxLineWidth > 0 && fr.getStringWidth(candidate) > Config.maxLineWidth) {
                result.add(current.toString());
                current = new StringBuilder(name);
            } else {
                current = new StringBuilder(candidate);
            }
        }
        if (current.length() > 0) {
            result.add(current.toString());
        }
        return result;
    }
}
