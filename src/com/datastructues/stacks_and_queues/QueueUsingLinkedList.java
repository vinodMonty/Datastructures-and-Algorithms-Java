package com.datastructues.stacks_and_queues;

public class QueueUsingLinkedList<T> {
    private Node<T> head;
    private Node<T> tail;
    private int size;

    public QueueUsingLinkedList(){
        head = null;
        tail = null;
        size = 0;
    }

    public void enqueue(T element){
        Node<T> newNode = new Node<>(element);
        if(head == null){
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }

    public T dequeue(){
        if(isEmpty()){
            throw new IllegalStateException("Queue is empty");
        }
        T dequeueElement = head.getData();
        head = head.getNext();
        size--;

        if(head == null){
            tail = null;
        }
        return dequeueElement;
    }

    public T peek(){
        if(isEmpty()){
            throw new IllegalStateException("Queue is empty");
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
