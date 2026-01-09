package com.problems.set;

import java.util.HashSet;
import java.util.Set;

public class DisJoint {
    
    public static void main(String[] args) {
        
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {4, 5, 6};

        Set<Integer> set = new HashSet<>();
        for (int n : arr1) {
            set.add(n);
        }

        boolean disjoint = true;
        for (int n : arr2) {
            if (set.contains(n)) {
                disjoint = false;
                break;
            }
        }

        System.out.println(disjoint);
    }
}
