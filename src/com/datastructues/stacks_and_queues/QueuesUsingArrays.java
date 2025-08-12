package com.datastructues.stacks_and_queues;

public class QueuesUsingArrays<T> {

    private static final int CAPACITY = 10;
    private Object[] queueArray;
    private int rear;
    private int front;
    private int size;
    public QueuesUsingArrays(){
        this.queueArray = new Object[CAPACITY];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public boolean isFull(){
        return size == queueArray.length;
    }

//    private void rearrangeArray(){
//        for(int i = 1; i <= index; i++){
//            queueArray[i - 1] = queueArray[i];
//        }
//        queueArray[index] = null;
//        index--;
//    }
//    private void resizeArray(){
//        int newCapacity = queueArray.length * 2;
//        Object[] newQueueArray = new Object[newCapacity];
//        for(int i = 0; i < queueArray.length; i++){
//            newQueueArray[i] = queueArray[i];
//        }
//        queueArray = newQueueArray;
//    }

//    public void enqueue(T element){
//        if(size() == queueArray.length){
//            resizeArray();
//        }
//        index++;
//        queueArray[index] = element;
//    }

//    public T dequeue(){
//
//        if(isEmpty())
//            throw new IllegalStateException("Queue is Empty!!!");
//        T dequeueElement = (T) queueArray[0];
//        if(size() > 1){
//            rearrangeArray();
//        } else if(size() == 1) {
//            queueArray[0] = null;
//        }
//        return dequeueElement;
//    }


    public void resizeArray(){
        int newCapacity = queueArray.length * 2 ;
        Object[] newQueueArray = new Object[newCapacity];

//        int j = 0;
//        for(int i = front; i < queueArray.length; i++){
//            newQueueArray[j] = queueArray[i];
//            j++;
//        }
//        for(int i = 0; i < front; i++){
//            newQueueArray[j] = queueArray[i];
//            j++;
//        }

        //******** ENHANCED CODE***************

        for(int i = 0; i < size; i++){
            newQueueArray[i] = queueArray[(front + i) % queueArray.length];
        }
        front = 0;
        rear = size - 1;
        queueArray = newQueueArray;
    }
    public void enqueue(T element){
        if(isFull())
            resizeArray();
        rear = (rear + 1) % queueArray.length;
        queueArray[rear] = element;
        size++;
    }

    public T dequeue(){
        if(isEmpty()){
            throw new IllegalStateException("Queue is empty");
        }
        T dequeueElement = (T) queueArray[front];
        queueArray[front] = null;
        front = (front + 1) % queueArray.length;
        size--;
        return dequeueElement;
    }

    public T peek(){
        if(isEmpty()){
            throw new IllegalStateException("Queue is Empty!!!");
        }
        return (T) queueArray[front];
    }
    public boolean isEmpty(){
        return size == 0;
    }

    public int size(){
        return size;
    }
}
