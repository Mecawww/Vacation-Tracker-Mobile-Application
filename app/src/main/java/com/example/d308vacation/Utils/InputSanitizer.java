package com.example.d308vacation.Utils;

public class InputSanitizer {

    public static String sanitize(String input) {
        if (input == null) return "";
        return input.trim().replaceAll("\\s{2,}", " ");
    }
}
