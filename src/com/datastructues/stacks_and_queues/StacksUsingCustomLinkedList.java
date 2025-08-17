package com.datastructues.stacks_and_queues;

public class StacksUsingCustomLinkedList<T> {
    private Node<T> head;
    private int size;

    public StacksUsingCustomLinkedList(){
        head = null;
        size = 0;
    }


    public void push(T element){
        Node<T> newNode = new Node<>(element);
        newNode.setNext(head);
        head = newNode;
        size++;
    }

    public T pop(){
        if(isEmpty())
            throw new IllegalStateException("Stack is empty");
        T popElement = head.getData();
        head = head.getNext();
        size--;
        return popElement;
    }

    public T peek(){
        if(isEmpty()){
            throw new IllegalStateException("Stack is empty");
        }
        return head.getData();
    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }
}
