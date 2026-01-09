package com.problems.map;

import java.util.LinkedHashMap;
import java.util.Map;

public class MergeMapAndPreserveOrder {
 
    public static void main(String[] args) {
        
        Map<String, Integer> map1 = new LinkedHashMap<>();
        map1.put("A", 1);
        map1.put("B", 2);

        Map<String, Integer> map2 = new LinkedHashMap<>();
        map2.put("C", 3);
        map2.put("D", 4);

        Map<String, Integer> result = new LinkedHashMap<>();

        result.putAll(map1);
        result.putAll(map2);

        System.out.println(result);
    }
}
