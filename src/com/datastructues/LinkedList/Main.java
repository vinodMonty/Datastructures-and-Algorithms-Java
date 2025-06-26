package com.datastructues.LinkedList;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void printLinkedList(Node head){
        while(head != null){
            System.out.print(head.data + " ");
            head = head.next;
        }
        System.out.println();
    }

    public static Node insertAtHead(Node head, int val){
        Node currNode = new Node(val);
        currNode.next = head;
        return currNode;
    }

    public static Node deleteLastNode(Node head){
        Node currentNode = head;
        if(currentNode == null || currentNode.next == null){
            return null;
        }
        while(currentNode.next.next != null){
            currentNode = currentNode.next;
        }
        currentNode.next = null;
        return head;
    }

    public static int getLengthOfLinkedList(Node head){
        if(head == null) {
            return 0;
        } else if(head.next == null){
            return 1;
        }
        int length = 0;
        while(head != null){
            length++;
            head = head.next;
        }
        return length;
    }

    public static boolean searchLinkedList(Node head, int data){
        while(head.next != null){
            if(head.data == data){
                return true;
            }
            head = head.next;
        }

        return false;
    }

//    public static DoubleNode insertInDoublyLL(DoubleNode head){
//
//    }

    public static void printDLL(DoubleNode head){
        while(head != null){
            System.out.print(head.data + " ");
            head = head.next;
        }
    }

    public static void main(String[] args) {
        List<Integer> arr = Arrays.asList(12,8,5,7);
        int val = 100;

        Node head = new Node(arr.get(0));
        head.next = new Node(arr.get(1));
        head.next.next = new Node(arr.get(2));
        head.next.next.next = new Node(arr.get(3));

        //Inserting a new Node at the head
        head = insertAtHead(head,val);
        printLinkedList(head);

        //Deleting the last node in a Linked List

        head = deleteLastNode(head);
        printLinkedList(head);

        //Finding Length of Linked List:
        int length = getLengthOfLinkedList(head);
        System.out.println(length);

        //Search Element in Linked List:
        boolean isPresent = searchLinkedList(head,2);
        System.out.println(isPresent);

        //Inserting Element in Double LinkedList
//        DoubleNode Dhead = insertInDoublyLL(head);
//        printDLL(Dhead);

    }
}
