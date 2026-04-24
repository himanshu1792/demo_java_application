package com.example.demo.util;

public final class StringUtils {

    private StringUtils() {}

    public static String reverse(String input) {
        if (input == null) return null;
        return new StringBuilder(input).reverse().toString();
    }

    public static String shout(String input) {
        if (input == null) return null;
        return input.toUpperCase() + "!";
    }
}
