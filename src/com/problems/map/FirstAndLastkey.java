package com.problems.map;

import java.util.TreeMap;

public class FirstAndLastkey {
 
    public static void main(String[] args) {
        
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(5, "A");
        map.put(1, "B");
        map.put(9, "C");
        map.put(3, "D");

        int minKey = map.firstKey();
        int maxKey = map.lastKey();

        System.out.println("min=" + minKey + ", max=" + maxKey);
    }
}
