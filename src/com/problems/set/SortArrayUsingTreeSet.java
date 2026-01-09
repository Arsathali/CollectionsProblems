package com.problems.set;

import java.util.Set;
import java.util.TreeSet;

public class SortArrayUsingTreeSet {
    
    public static void main(String[] args) {
        
        int[] arr = {5, 3, 1, 2, 2, 4, 5};

        Set<Integer> sortedSet = new TreeSet<>();
        
        for (int n : arr){ 
            sortedSet.add(n);
        }
        System.out.println(sortedSet);
    }
}
