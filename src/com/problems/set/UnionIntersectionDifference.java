package com.problems.set;

import java.util.*;

//Find the union, intersection, and difference of two HashSets.

public class UnionIntersectionDifference {
 
    public static void main(String[] args) {
        
        Set<Integer> set1 = new HashSet<>(Arrays.asList(1,2,3,4,5));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(3,4,5,6,7));

        //union
        Set<Integer> union = new HashSet<>(set1);
        union.addAll(set2);

        //intersection
        Set<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);

        //difference
        Set<Integer> diff = new HashSet<>(set1);
        diff.removeAll(set2);

        System.out.println(union);
        System.out.println(intersection);
        System.out.println(diff);
;    }
}
