package com.basicjava.dataStructure;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class DataStructurePractice {

    public static void practiceDataStructures() {
        // 1. List Example (ArrayList) - Ordered collection that allows duplicates
        System.out.println("--- 1. List (ArrayList) ---");
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Apple"); // Duplicates are allowed
        
        System.out.println("Fruits List: " + fruits);
        System.out.println("First fruit: " + fruits.get(0));

        // 2. Set Example (HashSet) - Unordered collection that does NOT allow duplicates
        System.out.println("\n--- 2. Set (HashSet) ---");
        Set<Integer> numbers = new HashSet<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(10); // This duplicate will be ignored
        
        System.out.println("Numbers Set: " + numbers);
        System.out.println("Contains 20? " + numbers.contains(20));

        // 3. Map Example (HashMap) - Collection of Key-Value pairs
        System.out.println("\n--- 3. Map (HashMap) ---");
        Map<String, Integer> ages = new HashMap<>();
        ages.put("Alice", 25);
        ages.put("Bob", 30);
        ages.put("Charlie", 35);
        
        System.out.println("Ages Map: " + ages);
        System.out.println("Bob's age: " + ages.get("Bob"));
    }
}
