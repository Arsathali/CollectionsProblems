package com.problems.list;

import java.util.LinkedList;

public class RotateByKElements {
    
    public static void main(String[] args) {
        
        LinkedList<Integer> list = new LinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);

        int k = 3;
        LinkedList<Integer> result = new LinkedList<>();


        while(list.size() >= k){

            LinkedList<Integer> temp = new LinkedList<>();

            for (int i = 0; i < k; i++) {
                temp.addFirst(list.removeFirst());
            }

            result.addAll(temp);
        }

        while (!list.isEmpty()) {
            result.addLast(list.removeFirst());
        }

        System.out.println(result);
    }
}
