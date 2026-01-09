package com.problems.list;

import java.util.*;

public class NextGreaterElementUsingStack {
    
    public static void main(String[] args) {
        
        List<Integer> list = new ArrayList<>(Arrays.asList(4,5,2,25));

        Stack<Integer> stack = new Stack<>();
        LinkedList<Integer> result = new LinkedList<>();

        for(int i=list.size()-1; i>=0; i--){


            while(!stack.isEmpty() &&list.get(i) > stack.peek()){
                stack.pop();
            }

            if(stack.isEmpty()){
                result.addFirst(-1);
                stack.push(list.get(i));
                continue;
            }else{
                result.addFirst(stack.peek());
                stack.push(list.get(i));
            }
        }

        System.out.println(result);


    }
}
