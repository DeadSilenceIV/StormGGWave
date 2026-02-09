package me.frost.ggwave.utils;

import me.frost.ggwave.utils.iridiumcolorapi.IridiumColorAPI;

public class ColorUtil {
    public static String colorString(final String string) {
        return IridiumColorAPI.process(string);
    }

    private ColorUtil() {
        throw new RuntimeException("Utility class cannot be instantiated!");
    }

}
