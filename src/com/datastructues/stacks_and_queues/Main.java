package com.datastructues.stacks_and_queues;

public class Main {
    public static void main(String[] args) {
        int[] arr = new int[] {1,4,5,8,9,2,4,6, 17, 18, 19, 24, 140};
        StackUsingArrays<Integer> stack = new StackUsingArrays<>();
        for(int i : arr){
            stack.push(i);
        }

        System.out.println(stack.size());
        System.out.println(stack.pop());
        System.out.println(stack.isEmpty());
        System.out.println(stack.top());
        System.out.println(stack.pop());
        System.out.println(stack.size());
    }
}
