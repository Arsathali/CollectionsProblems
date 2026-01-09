package com.problems.list;

import java.util.Stack;

public class BalancedParanthesis {
    
    public static void main(String[] args) {

        String expr = "{[()()]}";
        

        Stack<Character> stack = new Stack<>();
        boolean isBalanced = true;

        for (char ch : expr.toCharArray()) {

            
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            
            else if (ch == ')' || ch == '}' || ch == ']') {

                if (stack.isEmpty()) {
                    isBalanced = false;
                    break;
                }

                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    isBalanced = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            isBalanced = false;
        }

        if (isBalanced) {
            System.out.println("Balanced");
        } else {
            System.out.println("Not Balanced");
        }
    }
}
