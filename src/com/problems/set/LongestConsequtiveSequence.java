package com.problems.set;

import java.util.HashSet;
import java.util.Set;

public class LongestConsequtiveSequence {
 
    public static void main(String[] args) {
        
        int[] arr = {100, 4, 200, 1, 3, 2};
        Set<Integer> set = new HashSet<>();
        for (int n : arr) set.add(n);

        int longest = 0;
        for (int n : arr) {
            if (!set.contains(n - 1)) { 
                int current = n;
                int length = 1;
                while (set.contains(current + 1)) {
                    current++;
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }

        System.out.println(longest);
    }
}
