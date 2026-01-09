package com.problems.list;

import java.util.*;

public class MergerTwoLinkedList {
    
   public static void main(String[] args) {

        LinkedList<Integer> l1 = new LinkedList<>(Arrays.asList(1,3,5,7));
        LinkedList<Integer> l2 = new LinkedList<>(Arrays.asList(2,4,6,8,9));

        LinkedList<Integer> result = new LinkedList<>();

        while(!l1.isEmpty() && !l2.isEmpty()){

            if(l1.peek() <= l2.peek()){
                result.addLast(l1.removeFirst());
            }else{
                result.addLast(l2.removeFirst());
            }
        }

          while (!l1.isEmpty()) {
            result.addLast(l1.removeFirst());
        }

        while (!l2.isEmpty()) {
            result.addLast(l2.removeFirst());
        }

        System.out.println(result);

   }
}
