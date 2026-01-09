package com.problems.map;

import java.util.HashMap;
import java.util.Map;

public class AnagramCheck {
    
    public static void main(String[] args) {
        String a = "listen", b = "silent";

        if (a.length() != b.length()) {
            System.out.println(false);
            return;
        }

        Map<Character, Integer> map = new HashMap<>();
        for (char c : a.toCharArray())
            map.put(c, map.getOrDefault(c, 0) + 1);

        for (char c : b.toCharArray()){
            map.put(c, map.get(c) - 1);
            if(map.get(c)==0){
                map.remove(c);
            }
        }

        System.out.println(map.isEmpty());
    }
}
