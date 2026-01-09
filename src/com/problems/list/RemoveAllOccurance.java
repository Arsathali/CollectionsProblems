package com.problems.list;

import java.util.ArrayList;

public class RemoveAllOccurance {
    
    public static void main(String[] args) {
        
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
         list.add(30);
        list.add(30);
        list.add(40);
        list.add(30);
        list.add(50);

        int ele = 30;

        while(list.contains(ele)){
            list.remove(Integer.valueOf(ele));
        }

        System.out.println(list);

        
    }
}
