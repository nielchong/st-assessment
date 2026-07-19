// service/ValidationService.java
package com.example.ste.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ValidationService {

    private static final String FORMAT_A = "^\\d{8}[A-Za-z]$";
    private static final String FORMAT_B = "^\\d{4}\\d{5}[A-Za-z]$";
    private static final String FORMAT_C = "^[TSR]\\d{2}[A-Za-z][A-Za-z0-9]\\d{4}[A-Za-z]$";

    public String validateUEN(String value) {
        if (value == null || value.isBlank()) {
            return "Input cannot be empty.";
        }

        if (value.matches(FORMAT_A) || value.matches(FORMAT_B) || value.matches(FORMAT_C)) {
            return "Valid UEN.";
        }
        return buildErrorMessage(value);
    }

    private String buildErrorMessage(String value) {
        StringBuilder sb = new StringBuilder("Invalid UEN.\n");

        int format = closestFormat(value);

        switch (format) {
            case 1 -> sb.append("- Format A (nnnnnnnnX):\n").append(validateFormatA(value));
            case 2 -> sb.append("- Format B (yyyynnnnnX):\n").append(validateFormatB(value));
            case 3 -> sb.append("- Format C (TyyPQnnnnX):\n").append(validateFormatC(value));
        }

        return sb.toString().trim();
    }

    private int closestFormat(String value) {
        int len = value.length();

        if (len == 9) {
            return 1;
        }
        if (len == 10) {
            return isLikelyFormatCStart(value) ? 3 : 2;
        }

        int diffTo9 = Math.abs(len - 9);
        int diffTo10 = Math.abs(len - 10);

        return diffTo9 <= diffTo10
            ? 1
            : (isLikelyFormatCStart(value) ? 3 : 2);
    }

    private boolean isLikelyFormatCStart(String value) {
        return !value.isEmpty() && value.substring(0, 1).matches("[TSR]");
    }

    private String validateFormatA(String value) {
        List<String> issues = new ArrayList<>();

        if (value.length() != 9) {
            issues.add("- Expected 9 characters, got " + value.length() + ".");
        }
        if (value.length() >= 8 && !value.substring(0, 8).matches("\\d{8}")) {
            issues.add("- The first 8 characters must all be digits.");
        }
        if (value.length() >= 9 && !value.substring(8, 9).matches("[A-Za-z]")) {
            issues.add("- The last character must be a letter.");
        }

        return issues.isEmpty() ? "OK" : String.join("\n", issues);
    }

    private String validateFormatB(String value) {
        List<String> issues = new ArrayList<>();

        if (value.length() != 10) {
            issues.add("- Expected 10 characters, got " + value.length() + ".");
        }
        if (value.length() >= 9 && !value.substring(0, 9).matches("\\d{9}")) {
            issues.add("- The first 9 characters must all be digits (4-digit year + 5 digits).");
        }
        if (value.length() >= 10 && !value.substring(9, 10).matches("[A-Za-z]")) {
            issues.add("- The last character must be a letter.");
        }

        return issues.isEmpty() ? "OK" : String.join("\n", issues);
    }

    private String validateFormatC(String value) {
        List<String> issues = new ArrayList<>();

        if (value.length() != 10) {
            issues.add("- Expected 10 characters, got " + value.length() + ".");
        }
        if (value.length() >= 1 && !value.substring(0, 1).matches("[TSR]")) {
            issues.add("- The first character must be T, S, or R.");
        }
        if (value.length() >= 3 && !value.substring(1, 3).matches("\\d{2}")) {
            issues.add("- Characters 2 and 3 must be digits (year).");
        }
        if (value.length() >= 4 && !value.substring(3, 4).matches("[A-Za-z]")) {
            issues.add("- Character 4 must be a letter.");
        }
        if (value.length() >= 5 && !value.substring(4, 5).matches("[A-Za-z0-9]")) {
            issues.add("- Character 5 must be a letter or digit.");
        }
        if (value.length() >= 9 && !value.substring(5, 9).matches("\\d{4}")) {
            issues.add("- Characters 6 to 9 must be digits.");
        }
        if (value.length() >= 10 && !value.substring(9, 10).matches("[A-Za-z]")) {
            issues.add("- The last character must be a letter.");
        }

        return issues.isEmpty() ? "OK" : String.join("\n", issues);
    }
}