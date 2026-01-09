package com.problems.queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ReverseQueueUsingStack {
    
    public static void main(String[] args) {
        
        Queue<Integer> queue = new LinkedList<>();
        Stack<Integer> stack = new Stack<>();

        queue.add(1);
        queue.add(2);
        queue.add(3);
        queue.add(4);

        //Move all elements from Queue to Stack
        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }

        //Move all elements back from Stack to Queue
        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }

        System.out.println(queue);
    }
}
