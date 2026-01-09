package com.problems.list;

import java.util.ArrayList;
/* insert the element after the occurance of y */

public class InsertElementInArrayList {
    
    public static void main(String[] args) {
        
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(2);
        list.add(5);
        
        int x = 99;
        int y = 2;

        for(int i=0; i<list.size(); i++){
            if(list.get(i)==y){
                list.add(i+1, x);
                i++;
            }
        }

        System.out.println(list);
    }
}
