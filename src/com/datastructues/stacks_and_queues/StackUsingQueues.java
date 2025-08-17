package com.datastructues.stacks_and_queues;

import java.util.LinkedList;
import java.util.Queue;

public class StackUsingQueues<T> {
    private Queue<T> queue = new LinkedList<>();

    public void push(T element){
        queue.offer(element);
        for(int i = 0; i < queue.size() - 1; i++){
            queue.offer(queue.poll());
        }
    }

    public int size(){
        return queue.size();
    }

    public boolean isEmpty(){
        return queue.isEmpty();
    }

    public T pop(){
        if(isEmpty()){
            throw new IllegalStateException("Stack is empty!!!");
        }
        return queue.poll();
    }

    public T top(){
        if(isEmpty())
            throw new IllegalStateException("Stack is empty!!!");
        return queue.peek();
    }


}
