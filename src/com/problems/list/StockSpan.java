package com.problems.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class StockSpan {
    public static void main(String[] args) {
        
        List<Integer> list = new ArrayList<>(Arrays.asList(100, 80, 60, 70, 60, 75, 85));

        Stack<Integer> stack = new Stack<>();
        LinkedList<Integer> result = new LinkedList<>();

        for(int i=0; i<list.size(); i++){


            while(!stack.isEmpty() && list.get(i) > list.get(stack.peek())){
                stack.pop();
            }

            if(stack.isEmpty()){
                result.add(i+1);
            }else{
                result.add(i-stack.peek());
            }
            stack.push(i);
        }
        System.out.println(result);
    }
}


