package com.problems.map;

import java.util.LinkedHashMap;

public class MaintainLastOccurance {
    public static void main(String[] args) {
        
        int[] arr = {1, 2, 3, 2, 4, 1};

        LinkedHashMap<Integer, Boolean> map = new LinkedHashMap<>();

        for (int num : arr) {
            map.remove(num);   // remove old occurrence
            map.put(num, true); // insert again 
        }

        System.out.println(map.keySet());
    }
}
