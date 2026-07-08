package com.samelon.biometagshud;

import java.io.File;
import java.util.Locale;

import net.minecraftforge.common.config.Configuration;

public class Config {

    public static boolean enabled = true;
    public static String anchor = "TOP_RIGHT";
    public static int offsetX = 5;
    public static int offsetY = 115;
    public static int color = 0xFFFFFF;
    public static boolean textShadow = true;
    public static boolean hideWithDebugScreen = true;
    public static boolean showWhenNoTags = true;
    public static int maxLineWidth = 150;
    public static String separator = ", ";

    private static final String CAT = "hud";

    private static File configFile;

    public static void synchronizeConfiguration(File file) {
        configFile = file;
        Configuration c = new Configuration(configFile);

        enabled = c.getBoolean("enabled", CAT, true, "Master switch for the overlay.");
        anchor = c
            .getString(
                "anchor",
                CAT,
                "TOP_RIGHT",
                "Screen corner the text is anchored to.",
                new String[] { "TOP_LEFT", "TOP_RIGHT", "BOTTOM_LEFT", "BOTTOM_RIGHT" })
            .toUpperCase(Locale.ROOT);
        offsetX = c
            .getInt("offsetX", CAT, 5, 0, 10000, "Horizontal distance (scaled pixels) from the anchored screen edge.");
        offsetY = c.getInt(
            "offsetY",
            CAT,
            115,
            0,
            10000,
            "Vertical distance (scaled pixels) from the anchored screen edge. "
                + "The default sits just below a typical JourneyMap minimap.");
        String colorStr = c.getString("color", CAT, "FFFFFF", "Text color as RRGGBB hex.");
        try {
            color = (int) (Long.parseLong(colorStr.replace("#", ""), 16) & 0xFFFFFFL);
        } catch (NumberFormatException e) {
            color = 0xFFFFFF;
        }
        textShadow = c.getBoolean("textShadow", CAT, true, "Draw the text with a drop shadow.");
        hideWithDebugScreen = c
            .getBoolean("hideWithDebugScreen", CAT, true, "Hide the overlay while the F3 debug screen is open.");
        showWhenNoTags = c.getBoolean(
            "showWhenNoTags",
            CAT,
            true,
            "Show \"(no tags)\" when the current biome has no BiomeDictionary tags.");
        maxLineWidth = c.getInt(
            "maxLineWidth",
            CAT,
            150,
            0,
            10000,
            "Wrap onto a new line once a line would exceed this width in scaled pixels. 0 disables wrapping.");
        separator = c.getString("separator", CAT, ", ", "Text placed between tags on the same line.");

        if (c.hasChanged()) {
            c.save();
        }
    }

    /** Persists a new overlay position, as written by the drag-and-drop editor (PositionGui). */
    public static void setPosition(String newAnchor, int newOffsetX, int newOffsetY) {
        anchor = newAnchor;
        offsetX = Math.max(0, newOffsetX);
        offsetY = Math.max(0, newOffsetY);
        if (configFile == null) return;

        Configuration c = new Configuration(configFile);
        c.get(CAT, "anchor", "TOP_RIGHT")
            .set(anchor);
        c.get(CAT, "offsetX", 5)
            .set(offsetX);
        c.get(CAT, "offsetY", 115)
            .set(offsetY);
        c.save();
    }
}
