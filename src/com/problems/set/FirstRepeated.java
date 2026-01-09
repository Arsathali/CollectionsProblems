package com.problems.set;

import java.util.*;

public class FirstRepeated {
    
    //first repeated element
    public static void main(String[] args) {
        
        int arr[] = {1,2,3,4,3,4};

        Set<Integer> set = new HashSet<>();

        int firstRepeated = -1;
        
        for(int n : arr){

            if(!set.add(n)){
                firstRepeated = n;
                break;
            }
        }
        System.out.println(firstRepeated);
    }
}
