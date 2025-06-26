package com.datastructues.LinkedList;

public class DoubleNode {
    public int data;
    public DoubleNode prev;
    public DoubleNode next;

    public DoubleNode(int data, DoubleNode prev, DoubleNode next){
        this.data = data;
        this.prev = prev;
        this.next = next;
    }

    public DoubleNode(int data){
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}
