package com.problems.set;

import java.util.Set;
import java.util.TreeSet;

public class LexicographicSort {
    public static void main(String[] args) {
        
        String s = "hello world";

         Set<Character> set = new TreeSet<>();
        for (char c : s.toCharArray()) {
            if (c != ' ') { 
                set.add(c);
            }
        }

        for (char c : set) {
            System.out.print(c + " ");
        }
    }
}
