package com.colegio.gestionescolar.shared.utils;

public final class StringUtils {

    private StringUtils() {
    }

    public static String joinNames(String first, String second) {
        if (isBlank(first)) return second;
        if (isBlank(second)) return first;
        return first + " " + second;
    }

    public static String safe(String value, String fallback) {
        return isBlank(value) ? fallback : value;
    }

    public static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}