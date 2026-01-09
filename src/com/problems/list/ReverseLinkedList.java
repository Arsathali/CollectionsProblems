package com.problems.list;

import java.util.LinkedList;

public class ReverseLinkedList {
    
    public static void main(String[] args) {
        
        LinkedList<Integer> list1 = new LinkedList<>();
        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(4);

        LinkedList<Integer> reversed = new LinkedList<>();

        for(int n : list1){
            reversed.addFirst(n);
        }

        System.out.println(reversed);

    }
}
