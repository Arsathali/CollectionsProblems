package com.problems.map;

import java.util.Map;
import java.util.TreeMap;

public class RangeOfKeys {
    
    public static void main(String[] args) {
        
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");
        map.put(40, "D");

        int start = 15;
        int end = 35;

        Map<Integer, String> result = map.subMap(start, end);

        System.out.println(result);
    }
}
