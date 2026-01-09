package com.problems.set;

import java.util.TreeSet;

public class CeilandFLoor {
    
    //finding ceil and floor of a certain Number
    public static void main(String[] args) {
        
        int arr[] = {1, 3, 5, 7, 9};
        int num = 6;

        TreeSet<Integer> set = new TreeSet<>();

        for(int n : arr)  {
            set.add(n);
        }

        System.out.println(set.ceiling(num));
        System.out.println(set.floor(num));
    }
}
