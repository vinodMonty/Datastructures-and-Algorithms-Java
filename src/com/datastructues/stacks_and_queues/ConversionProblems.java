package com.datastructues.stacks_and_queues;

import java.util.Stack;

public class ConversionProblems {
    public static int precedence (char c){
        switch (c){
            case '+':
                return 1;
            case '-':
                return 1;
            case '*':
                return 2;
            case '/':
                return 2;
            case '^':
                return 3;
            default:
                return -1;
        }
    }
    public String infixToPostFix(String s){

        /*
            Infix to Postfix:
               - Whenever operand is seen, add it to ans string
               - Whenever we see operators, add it to the stack
               - Whenever we see ( , push it to stack.
               - Whenever we see ), pop until (.
               - If the precedence in top of stack is greater add it to string.
         */

         StringBuilder str = new StringBuilder("");
         Stack<Character> stack = new Stack<>();

         for(int i = 0; i < s.length(); i++){
             char c = s.charAt(i);

             if(Character.isLetterOrDigit(c)){
                 str.append(c);
             }else if(c == '('){
                 stack.push(c);
             } else if(c == ')'){
                 while(!stack.isEmpty() && stack.peek() != '('){
                     str.append(stack.pop());
                 }
                 if(!stack.isEmpty() && stack.peek() == '('){
                     stack.pop();
                 }
             } else {
                 while(!stack.isEmpty() && precedence(stack.peek()) >= precedence(c)){
                     str.append(stack.pop());
                 }
                 stack.push(c);
             }
         }

         while(!stack.isEmpty()){
             str.append(stack.pop());
         }
         return str.toString();
    }
}
