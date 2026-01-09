package com.problems.list;

import java.util.LinkedList;

public class PalindromeCheckUsingLinkedList {
    public static void main(String[] args) {
        
        LinkedList<Integer> list = new LinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(2);
        list.add(1);

        boolean isPalindrome = true;

        while (list.size() > 1) {
            if (!list.getFirst().equals(list.getLast())) {
                isPalindrome = false;
                break;
            }
            list.removeFirst();
            list.removeLast();
        }

        if (isPalindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
