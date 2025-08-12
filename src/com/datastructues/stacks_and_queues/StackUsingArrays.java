package com.datastructues.stacks_and_queues;

public class StackUsingArrays<T> {

    private static final int DEFAULT_CAPACITY = 10;
    private Object[] stackArray;
    private int index;

    public StackUsingArrays(){
        this.stackArray = new Object[DEFAULT_CAPACITY];
        this.index = -1;
    }


    private void resizeArray(){
        int newCapacity = stackArray.length * 2;
        Object[] newStackArray = new Object[newCapacity];
        for(int i = 0; i < stackArray.length; i++){
            newStackArray[i] = stackArray[i];
        }
        stackArray = newStackArray;
    }

    public void push(T element){
        if(size() == stackArray.length)
            resizeArray();
        index++;
        stackArray[index] = element;
    }

    @SuppressWarnings("unchecked")
    public T pop(){
        if(isEmpty()){
            throw new IllegalStateException("Cannot pop element as Stack is empty!!!");
        }
        T returnElement = (T) stackArray[index];
        stackArray[index] = null;
        index--;
        return returnElement;
    }

    @SuppressWarnings("unchecked")
    public T top(){
        if(isEmpty()){
            throw new IllegalStateException("Cannot get top(). Stack is empty!!!");
        }
        return (T) stackArray[index];
    }

    public boolean isEmpty(){
        return index == -1;
    }

    public int size(){
        return index + 1;
    }
}
