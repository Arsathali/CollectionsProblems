package com.problems.map;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement {
    
    public static void main(String[] args) {
        
        int[] arr = {2,2,1,2,3,2,2};
        Map<Integer, Integer> map = new HashMap<>();

        for (int n : arr) {
            map.put(n, map.getOrDefault(n, 0) + 1);
            if (map.get(n) > arr.length / 2) {
                System.out.println(n);
                break;
            }
        }
    }
}
