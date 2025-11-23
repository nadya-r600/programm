package model;

import java.awt.Color;

/**
 * @author Wera
 */
public enum ColorScheme {
    MONEY_GREEN(new Color(20, 168, 41)),  // #98FB98
    NO_MONEY_RED(new Color(0xCD, 0x5C, 0x5C)), // #CD5C5C
    BACKGROUND(new Color(58, 119, 111)),
    PANEL_BACKGROUND(new Color(42, 94, 90)),
    TEXT_COLOR(new Color(0, 0, 0));

    private final Color color;

    ColorScheme(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }
}