package com.basicjava.basicPractice;

public class BasicPractice {

    public static void stringManipulationPractice() {
        // Example 1: Basic String Operations
        String greeting = "  Hello, Java World!  ";
        
        System.out.println("Original String: '" + greeting + "'");
        
        // Trimming whitespace
        String trimmed = greeting.trim();
        System.out.println("Trimmed String: '" + trimmed + "'");
        
        // String length and uppercase
        System.out.println("Length: " + trimmed.length());
        System.out.println("Uppercase: " + trimmed.toUpperCase());
        
        // Extracting a substring
        String substring = trimmed.substring(7, 11); // Extracts "Java"
        System.out.println("Extracted Substring: " + substring);
    }
}
