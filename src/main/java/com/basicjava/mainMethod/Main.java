package com.basicjava.mainMethod;

import com.basicjava.arrays.ArraysPractice;
import com.basicjava.basicPractice.BasicPractice;
import com.basicjava.dataStructure.DataStructurePractice;
import com.basicjava.oOPs.OOPsPractice;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello from the mainMethod package!");

        System.out.println("\n--- Running Arrays Practice ---");
        ArraysPractice.practiceArraySorting();
        
        System.out.println("\n--- Running Basic Practice ---");
        BasicPractice.stringManipulationPractice();
        
        System.out.println("\n--- Running OOPs Practice ---");
        OOPsPractice.runAllPractices();
        
        System.out.println("\n--- Running Data Structure Practice ---");
        DataStructurePractice.practiceDataStructures();
    }
}
