package com.problems.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class ClosestSmallerOnLeft {
    
    public static void main(String[] args) {
        
        List<Integer> list = new ArrayList<>(Arrays.asList(4, 5, 2, 10, 8));

        Stack<Integer> stack = new Stack<>();
        LinkedList<Integer> result = new LinkedList<>();

        for(int i=0; i<list.size(); i++){


            while(!stack.isEmpty() && list.get(i) < stack.peek()){
                stack.pop();
            }

            if(stack.isEmpty()){
                result.add(-1);
            }else{
                result.add(stack.peek());
            }
            stack.push(list.get(i));
        }
        System.out.println(result);
    }
}
