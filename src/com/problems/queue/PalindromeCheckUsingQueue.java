package com.problems.queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class PalindromeCheckUsingQueue {
    
    public static void main(String[] args) {
        
        Queue<Integer> queue = new LinkedList<>();
        Stack<Integer> stack = new Stack<>();

        int[] arr = {1, 2, 3, 2, 1};

        for (int x : arr) {
            queue.add(x);
            stack.push(x);
        }
        boolean isPalindrome = true;
        while(!queue.isEmpty()){
            
            if(queue.poll() != stack.pop()){
                isPalindrome = false;
                break;
            }
        }
        
        if (isPalindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
