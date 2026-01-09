package com.problems.set;

import java.util.LinkedHashSet;
import java.util.Set;

public class VowelsAndConsonants {
    
    public static void main(String[] args) {
        
        String s = "programming";

        Set<Character> vowels = new LinkedHashSet<>();
        Set<Character> consonants = new LinkedHashSet<>();

        for (char c : s.toCharArray()) {
            if ("aeiou".indexOf(c) >= 0) {
                vowels.add(c);
            } else {
                consonants.add(c);
            }
        }

        StringBuilder result = new StringBuilder();
        for (char c : vowels) result.append(c);
        for (char c : consonants) result.append(c);

        System.out.println(result);
    }
}
