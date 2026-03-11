package org.example.module81;

public class StringManipulator {
    public String concat(String str1, String str2) {
        return str1 + str2;
    }
    public int findLength(String str) {
        if (str == null) return 0;
        return str.length();
    }
    public String convertToUpperCase(String str) {
        if (str == null) return null;
        return str.toUpperCase();
    }
    public String convertToLowerCase(String str) {
        if (str == null) return null;
        return str.toLowerCase();
    }
    public boolean containsSubstring(String str, String substring) {
        if (str == null || substring == null) return false;
        return str.contains(substring);
    }
}
