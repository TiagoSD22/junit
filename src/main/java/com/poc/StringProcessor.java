package com.poc;

public class StringProcessor {

    public String reverse(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }
        return new StringBuilder(input).reverse().toString();
    }

    public boolean isPalindrome(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }
        String normalized = input.toLowerCase().replaceAll("[^a-z0-9]", "");
        return normalized.equals(new StringBuilder(normalized).reverse().toString());
    }

    public int countWords(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }
        return input.trim().split("\\s+").length;
    }
}
