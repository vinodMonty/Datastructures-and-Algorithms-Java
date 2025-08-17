package com.datastructues.stacks_and_queues;

import java.util.LinkedList;

public class StackUsingLinkedList<T> {

    private LinkedList<T> linkedList;
    private int size;

    public StackUsingLinkedList(){
        linkedList = new LinkedList<>();
        size = 0;
    }

    //TC: O(1)
    //SC: O(1)
    public void push(T element){
        linkedList.addFirst(element);
        size++;
    }

    //TC: O(1)
    //SC: O(1)
    public T pop(){
        if(isEmpty()){
            throw new IllegalStateException("Stack is empty");
        }
        size--;
        return linkedList.removeFirst();
    }

    //TC: O(1)
    //SC: O(1)
    public T peek(){
        if(isEmpty())
            throw new IllegalStateException("Stack is empty");

        T element = linkedList.getFirst();
        return element;
    }

    //TC: O(1)
    //SC: O(1)
    public int size(){
        return size;
    }

    //TC: O(1)
    //SC: O(1)
    public boolean isEmpty(){
        return size == 0;
    }

}
