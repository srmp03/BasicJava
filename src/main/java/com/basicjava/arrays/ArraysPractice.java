package com.basicjava.arrays;

import java.util.Arrays;

public class ArraysPractice {

    public static void practiceArraySorting() {
        // Example 1: Creating, initializing, and sorting an array
        int[] numbers = { 45, 12, 85, 32, 89, 39, 69, 44, 42, 1, 6, 8 };

        System.out.println("Original Array:");
        System.out.println(Arrays.toString(numbers));

        // Sorting the array in ascending order using Arrays.sort()
        Arrays.sort(numbers);

        System.out.println("\nSorted Array (Ascending):");
        System.out.println(Arrays.toString(numbers));

        // Finding the maximum and minimum values (since it's sorted)
        int min = numbers[0];
        int max = numbers[numbers.length - 1];

        System.out.println("\nMinimum Value: " + min);
        System.out.println("Maximum Value: " + max);
    }
}
