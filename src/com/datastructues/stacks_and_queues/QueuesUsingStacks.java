package com.datastructues.stacks_and_queues;

import java.util.Stack;

public class QueuesUsingStacks {
    /*
        We use two stacks:
            - One for enqueue
            - Another for Dequeue

        When the second stack is empty, then only we move the elements from stack1 to stack2
        This maintains the queue order which is FIFO.
    */

    Stack<Integer> stack1;
    Stack<Integer> stack2;

    public QueuesUsingStacks() {
        stack1 = new Stack<>();
        stack2 = new Stack<>();
    }

    public void shiftStack(){
        if(stack2.isEmpty()){
            while(!stack1.isEmpty()){
                stack2.push(stack1.pop());
            }
        }
    }

    public void enqueue(int x) {
        stack1.push(x);
    }

    public int dequeue() {
        if(empty())
            throw new IllegalStateException("Queue is empty");
        shiftStack();
        return stack2.pop();
    }

    public int peek() {
        if(empty()){
            throw new IllegalStateException("Queue is empty");
        }
        shiftStack();
        return stack2.peek();
    }

    public boolean empty() {
        return stack1.isEmpty() && stack2.isEmpty();
    }

    public int size(){
        return stack1.size() + stack2.size();
    }
}
