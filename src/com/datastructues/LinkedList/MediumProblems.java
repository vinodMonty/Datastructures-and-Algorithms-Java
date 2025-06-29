package com.datastructues.LinkedList;

import java.util.*;

public class MediumProblems {

    public Node addTwoNumbers(Node head1, Node head2){
        /*
            BRUTE FORCE SOLUTION:
                - Traverse both the list
                - Keep a variable for carry
                - Add the numbers and move forward.
                - Time Complexity: O(max(M,N)) --> We are traversing both list once and remaining list once. So max(M,N)
                - Space Complexity: O(max(M,N)) --> Since we are creating a new list
        */

        int carry = 0;
        Node temp1 = head1;
        Node temp2 = head2;
        Node finalHead = new Node(-1);
        Node tempFinal = finalHead;

        while(temp1 != null && temp2 != null){
            int sum = temp1.data + temp2.data + carry;
            Node currentNode = new Node(-1);
            currentNode.data = sum % 10;
            carry = sum / 10;
            tempFinal.next = currentNode;
            tempFinal = tempFinal.next;
            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        while(temp1 != null){
            int sum = temp1.data + carry;
            Node currentNode = new Node(-1);
            currentNode.data = sum % 10;
            carry = sum / 10;
            tempFinal.next = currentNode;
            tempFinal = tempFinal.next;
            temp1 = temp1.next;
        }

        while(temp2 != null){
            int sum = temp2.data + carry;
            Node currentNode = new Node(-1);
            currentNode.data = sum % 10;
            carry = sum / 10;
            tempFinal.next = currentNode;
            tempFinal = tempFinal.next;
            temp2 = temp2.next;
        }

        if(carry != 0){
            Node currentNode = new Node(carry);
            tempFinal.next = currentNode;
        }

        return finalHead.next;
    }

    public Node getIntersectionNode(Node headA, Node headB){
        /*
            BRUTE FORCE SOLUTION:
               - Store one linked list in Array
               - Use that to compare the other linked list
               - Return the node that is equal.
               - Time Complexity: O(N) + O(N * M) --> O(NM)
               - Space Complexity: O(N)
            BETTER SOLUTION 1:
                - We can reduce the space here.
                - We will not use ArrayList like the previous code
                - Time Complexity: O(N * M)
                - Time Complexity: O(1)

            BETTER SOLUTION 2:
                - We will try to reduce the time complexity here
                - We can use hashing (it takes O(1))
                - Time Complexity: O(M + N)
                - Space Complexity: O(M)

            OPTIMAL SOLUTION:
                - Traverse both the list using temp pointers
                - If either reaches end, redirect it to other list
                - Do this till both temp nodes are not equal
                - If no intersection, then both temp nodes will be null at one point.
                - Return one temp pointer.
                - Time Complexity: O(M + N)
                - Space Complexity: O(1)
        */

        //******************** OPTIMAL SOLUTION *******************************

        if (headA == null || headB == null) {
            return null;
        }

        Node tempA = headA;
        Node tempB = headB;

        while(tempA != tempB){
            tempA = (tempA == null) ? headB : tempA.next;
            tempB = (tempB == null) ? headA : tempB.next;
        }

        return tempA;


        //******************** BETTER SOLUTION 2 *******************************

//        Node tempA = headA;
//        HashSet<Node> nodeSet = new HashSet<>();
//        while(tempA != null){
//            nodeSet.add(tempA);
//            tempA = tempA.next;
//        }
//
//        Node tempB = headB;
//        while (tempB != null) {
//            if(nodeSet.contains(tempB)){
//                return tempB;
//            }
//            tempB = tempB.next;
//        }
//
//        return null;

        //******************** BETTER SOLUTION 1 *******************************

//        while(headB != null){
//            Node temp = headA;
//            while(temp != null){
//                if(headB == temp){
//                    return headB;
//                }
//                temp = temp.next;
//            }
//            headB = headB.next;
//        }
//
//        return null;

        //********************* BRUTE FORCE SOLUTION ***************************

//        ArrayList<Node> nodeList = new ArrayList<>();
//        Node tempA = headA;
//        while (tempA != null) {
//            nodeList.add(tempA);
//            tempA = tempA.next;
//        }
//
//        for(int i = 0; i < nodeList.size(); i++){
//            Node tempB = headB;
//            while(tempB != null){
//                if(nodeList.get(i) == tempB){
//                    return nodeList.get(i);
//                }
//                tempB = tempB.next;
//            }
//        }
//
//        return null;
    }

    public Node mergeLL(Node head1, Node head2){
        Node dummyNode = new Node(-1);
        Node temp = dummyNode;

        while(head1 != null && head2 != null){
            if(head1.data < head2.data){
                temp.next = head1;
                temp = temp.next;
                head1 = head1.next;
            } else {
                temp.next = head2;
                temp = temp.next;
                head2 = head2.next;
            }
        }
        if(head1 != null){
            temp.next = head1;
        } else {
            temp.next = head2;
        }

        return dummyNode.next;
    }

    public Node sortList(Node head){

        /*
            BRUTE FORCE SOLUTION:
                - Store the elements in ArrayList
                - Sort the ArrayList
                - Put the elements back in the Linked List
                - Time Complexity: O(N) + O(N log N) + O(N)
                - Space Complexity: O(N)

            OPTIMAL SOLUTION:
                - We can use Merge Sort Algorithm
                - We can divide the List, then compare and merge the nodes.
                - Return the new head;
                - Time Complexity: O(N LogN)
                - Space Complexity: O(logN)
        */

        //******************** OPTIMAL SOLUTION ************************************

        if (head == null || head.next == null) {
            return head;
        }

        Node fast = head;
        Node slow = head;

        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }

        Node firstHead = head;
        Node secondHead = slow.next;
        slow.next = null;

        Node head1 = sortList(firstHead);
        Node head2 = sortList(secondHead);

        Node finalHead = mergeLL(head1, head2);

        return finalHead;

        //******************** BRUTE FORCE SOLUTION ********************************

//        if(head == null || head.next == null){
//            return head;
//        }
//
//        ArrayList<Integer> list = new ArrayList<>();
//        Node temp = head;
//        while (temp != null) {
//            list.add(temp.data);
//            temp = temp.next;
//        }
//
//        Collections.sort(list);
//
//        temp = head;
//
//        for(int i = 0; i < list.size(); i++){
//            temp.data = list.get(i);
//            temp = temp.next;
//        }
//
//        return head;
    }

    public Node deleteMiddle(Node head){
        /*
            BRUTE FORCE METHOD:
                - Find the length of the linked list
                - Find the middle node
                - remove that middle node
                - Time Complexity: O(N) + O(N/2) --> O(N)
                - Space Complexity: O(1)

            OPTIMAL SOLUTION:
                - We can optimize the brute force solution using fast and slow pointers.
                - We can keep track of prev node while moving slow pointer
                - We can then point the prev to slow.next;
                - Time Complexity: O(N)
                - Space Complexity: O(1)
        */

        //****************************** OPTIMAL SOLUTION **********************************

        if (head == null || head.next == null) {
            return null;
        }

        Node fast = head;
        Node slow = head;
        Node prev = null;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            prev = slow;
            slow = slow.next;
        }

        prev.next = slow.next;

        return head;

        //****************************** BRUTE FORCE SOLUTION ******************************

//        if(head == null || head.next == null){
//            return null;
//        }
//
//        int length = 0;
//        Node temp = head;
//
//        while(temp != null){
//            temp = temp.next;
//            length++;
//        }
//
//        temp = head;
//        for(int i = 0; i < length/2 - 1; i++){
//            temp = temp.next;
//        }
//
//        temp.next = temp.next.next;
//
//        return head;
    }


    public Node removeNthFromEnd(Node head, int n){
        /*
            BRUTE FORCE SOLUTION:
                - Find the length of the list.
                - Find the node which is to be removed.
                - Use two pointers to track prev and curr node.
                - map prev.next to curr.next;
                - Time Complexity: O(N)
                - Space Complexity: O(1)
            OPTIMAL SOLUTION:
                - We are traversing the linked list twice, once for finding length, second for finding the node to remove
                - We can use two pointers in this case and proceed.
                - We will move slow pointer only when the fast pointer moves n nodes.
                - When the fast pointer enters the last node, the slow will be at the previous node of the node to be removed.
         */

        //************************* OPTIMAL SOLUTION ***********************************

        if(head == null)
            return head;

        Node fast = head;
        Node slow = head;

        for(int i = 0; i < n; i++){
            fast = fast.next;
        }

        if(fast == null){
            return head.next;
        }

        while(fast.next != null){
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;

        return head;

        //************************* BRUTE FORCE SOLUTION *******************************

//        if(head == null){
//            return head;
//        }
//
//        Node curr = head;
//        Node prev = null;
//        int length = 0;
//
//        while(curr != null){
//            length++;
//            curr = curr.next;
//        }
//
//        if(n == length){
//            return head.next;
//        }
//
//        int nodeIndex = length - n;
//        int i = 1;
//        curr = head;
//        while(i <= nodeIndex){
//            prev = curr;
//            curr = curr.next;
//            i++;
//        }
//        prev.next = curr.next;
//
//        return head;
    }


    public Node oddEvenList(Node head){
        /*
            BRUTE FORCE:
                - We can create an arrayList of odd and even integers
                - Post that we can add the value of nodes based on indexes.
                - Then we can update the same linked list with updated nodes values.
                - Time Complexity: O(N)
                - Space Complexity: O(N)

            OPTIMAL SOLUTION:
                - Instead of using extra space, we can use inplace shift of nodes
                - Point odd pointer to head and even pointer to head.next
                - Move the pointer twice.
                - Point the tail odd with head of even
                - Return the odd head
                - Time Complexity: O(N)
                - Space Complexity: O(1)
        */
        //************************* OPTIMAL SOLUTION ***********************************

        Node oddHead = head;
        Node evenHead = head.next;
        Node oddTail = head;
        Node evenTail = head.next;

        while(oddTail.next != null && evenTail.next != null){
            oddTail.next = oddTail.next.next;
            evenTail.next = evenTail.next.next;
            oddTail = oddTail.next;
            evenTail = evenTail.next;
        }

        oddTail.next = evenHead;

        return oddHead;

        //************************* BRUTE FORCE SOLUTION *******************************

//        ArrayList<Integer> oddIndicesElements = new ArrayList<>();
//        ArrayList<Integer> evenIndicesElements = new ArrayList<>();
//
//        Node temp = head;
//        int flag = 1;
//        while(temp != null){
//            if(flag == 1){
//                oddIndicesElements.add(temp.data);
//                flag = 0;
//            } else {
//                evenIndicesElements.add(temp.data);
//                flag = 1;
//            }
//            temp = temp.next;
//        }
//        temp = head;
//        for(int i = 0; i < oddIndicesElements.size(); i++){
//            temp.data = oddIndicesElements.get(i);
//            temp = temp.next;
//        }
//        for(int i = 0; i < evenIndicesElements.size(); i++){
//            temp.data = evenIndicesElements.get(i);
//            temp = temp.next;
//        }
//
//        return head;
    }

    public boolean isPalindrome(Node head){
        /*
            BRUTE FORCE SOLUTION:
                - We can use stack to store the nodes.
                - We can pop it out one by one and check if the value of the nodes are equal
                - If we reach the end of the list, it means that its palindrome.
                - Time Complexity: O(N)
                - Space Complexity: O(N)

            OPTIMAL SOLUTION:
                - We can find the mid of the linked list
                - Then we can reverse the second half
                - Traverse both the new list
                - If elements are not same, they are not palindrome
                - Time Complexity: O(N)
                - Space Complexity: O(1)
        */

        Node fast = head;
        Node slow = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        Node newHead = reverseList(slow);

        Node first = head;
        Node second = newHead;

        while(second != null){
            if(first.data != second.data){
                return false;
            }
            first = first.next;
            second = second.next;
        }

        return true;



        //**************************** BRUTE FORCE SOLUTION ************************

//        Stack<Node> bucket = new Stack<>();
//        Node temp = head;
//        while(temp != null){
//            bucket.push(temp);
//            temp = temp.next;
//        }
//        temp = head;
//        while(temp != null){
//            if(temp.data != bucket.pop().data){
//                return false;
//            }
//            temp = temp.next;
//        }
//        return true;
    }

    public int lengthOfLoop(Node head){
        /*
            BRUTE FORCE SOLUTION:
                - Add the nodes with length in the hashmap
                - If encountered, currentLength - prevLength will be the length of the loop
                - Time Complexity: O(N)
                - Space Complexity: O(N)
         */

        HashMap<Node,Integer> mapp = new HashMap<>();
        Node temp = head;
        int loopLength = 0;

        while(temp != null){
            if(mapp.containsKey(temp)){
                return loopLength - mapp.get(temp);
            }
            mapp.put(temp,loopLength++);
            temp = temp.next;
        }

        return 0;
    }

    public Node detectCycle(Node head){
        /*
            BRUTE FORCE SOLUTION:
                - We can add all the visited node in the Hashmap
                - If we again add them that means that it is the starting point of the loop.
                - We return that node.
                - If loop is not there, we return null
                - Time Complexity: O(N) --> Visiting each node once
                - Space Complexity: O(N) --> At worst case no loop, we store all the nodes
            OPTIMAL SOLUTION:
                - We can reduce the space complexity by using Tortoise and Hare Technique;
                - We first detect the first loop
                - Then we reset the slow to head
                - Move the fast and slow pointer one step.
                - The next time they meet, it will be at the starting point of the loop.
                - Time Complexity: O(N)
                - Space Compleity: O(1)
        */

        //************************ OPTIMAL SOLUTION *************************************

        Node fast = head;
        Node slow = head;

        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            if(slow == fast){
                slow = head;
                while(slow != fast){
                    fast = fast.next;
                    slow = slow.next;
                }
                return slow;
            }
        }

        return null;

        //************************ BRUTE FORCE SOLUTION *********************************
//        HashMap<Node,Integer> bucket = new HashMap<>();
//        Node temp = head;
//        while(temp != null){
//            if(bucket.containsKey(temp)){
//                return temp;
//            }
//            bucket.put(temp, 1);
//            temp = temp.next;
//        }
//        return null;
    }

    public boolean hasCycle(Node head){
        /*
            BRUTE FORCE SOLUTION:
                - We will store all the visited node in the hashmap.
                - If we encounter them again, it indicates that there is a loop.
                - Time Complexity: O(N) * O(1) (ContainsKey, Put Operations)--> Traversing the whole list
                - Space Complexity: O(N) --> Storing the Nodes. (worst case no cycles...stores all the nodes)

            OPTIMAL SOLUTION:
                - We can optimize the solution using tortoise and hare algorithm
                - Initialize Fast and Slow pointers
                - If fast and slow meet, then it indicates that loop is formed.
                - If fast reaches end of list, then loop is not formed.
        */

//        ******************* OPTIMIZED SOLUTION *******************************

        Node fast = head;
        Node slow = head;

        while(fast != null || fast.next != null){
            fast = fast.next.next;
            slow = slow.next;

            if(slow == fast){
                return true;
            }
        }

        return false;

//        ******************** BRUTE FORCE SOLUTION ****************************

//        Node temp = head;
//        HashMap<Node, Integer> mapp = new HashMap<>();
//
//        while(temp != null){
//            if(mapp.containsKey(temp)){
//                return true;
//            } else {
//                mapp.put(temp,1);
//            }
//            temp = temp.next;
//        }
//
//        return false;
    }

    public Node reverseListRecursive(Node head){
        /*
            OPTIMAL SOLUTION:
                - Set the base case
                - Get the new head from recursion.
                - Make the new last node point to head.
                - Return new head.
                - Time Complexity: O(N) --> Visiting all nodes once
                - Space Complexity: O(N) --> Since we are using recursive stack space.
         */

        if(head == null || head.next == null){
            return head;
        }
        Node temp = head;
        Node newHead = reverseListRecursive(temp.next);
        head.next.next = head;
        head.next = null;

        return newHead;
    }

    public Node reverseList(Node head) {
        /*
            BRUTE FORCE SOLUTION:
                - Using Extra space like stacks
                - Time Complexity: O(2N)
                - Space Complexity: O(N)

            OPTIMAL SOLUTION:
                - We will reverse the nodes as we iterate
                - We will use 3 ListNodes for tracking the elements
                - Time Complexity: O(N)
                - Space Complexity: O(1)

        */

        //************** ITERATIVE OPTIMAL SOLUTION ******************* */

        Node prev = null;
        Node currentNode = head;
        Node front = head;

        while(currentNode != null){
            front = front.next;
            currentNode.next = prev;
            prev = currentNode;
            currentNode = front;
        }

        head = prev;

        return head;

        //*************** BRUTE FORCE SOLUTION ************** */

        // Stack<Integer> bucket = new Stack<>();
        // ListNode currentNode = head;
        // ListNode secondNode = head;
        // while(currentNode != null){
        //     bucket.push(currentNode.val);
        //     currentNode = currentNode.next;
        // }

        // while(secondNode != null){
        //     secondNode.val = bucket.pop();
        //     secondNode = secondNode.next;
        // }

        // return head;
    }


    public Node middleNode(Node head){
        /*
            BRUTE FORCE METHOD:
                - Traverse and find the length of LinkedList
                - Then traverse till the mid of the list and return the node.
                - Time Complexity:
                    - O(N)
                - Space Complexity: O(1)
        */

        int length = 0;
        Node currentNode = head;
        while(currentNode != null){
            length++;
            currentNode = currentNode.next;
        }
        int mid = length / 2;
        Node tempNode = head;
        while(mid != 0){
            mid--;
            tempNode = tempNode.next;
        }
        return tempNode;
    }
}
