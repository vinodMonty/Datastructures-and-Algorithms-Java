package com.datastructues.binaryTrees;

import java.util.*;

public class Traversals {

    public List<List<Integer>> levelOrder(TreeNode root) {
        /*
            APPROACH:
                - Since we need level order traversal, we will use queues.
                - First we add the root into queue
                - At any point we will have all the elements in same level in the queue.
                - We take each node from queue, add the left and right nodes inside the queue and add the currNode
                  in the smallList.
                - Small List will have all the elements in the same level.
                - We will add the small list to traversalList.

                - TC --> O(N) --> All the elements are enqueued and dequeued once. So have to process all.
                - SC --> O(N) --> Worst case, the queue holds all the elements of the last level. ~ N/2
        */

        Queue<TreeNode> queue = new ArrayDeque<>();
        List<List<Integer>> traversalList = new ArrayList<>();
        if(root == null){
            return traversalList;
        }
        queue.add(root);
        while(!queue.isEmpty()){
            int level = queue.size();
            List<Integer> smallList = new  ArrayList<>();
            for(int i = 0; i < level; i++){
                TreeNode currNode = queue.remove();
                if(currNode.left != null){
                    queue.add(currNode.left);
                }
                if(currNode.right != null){
                    queue.add(currNode.right);
                }
                smallList.add(currNode.val);
            }
            traversalList.add(smallList);
        }

        return traversalList;
    }

    public void postorderTraversal(TreeNode root, List<Integer> traversalList){
        if(root == null){
            return;
        }

        postorderTraversal(root.left, traversalList);
        postorderTraversal(root.right, traversalList);
        traversalList.add(root.val);
    }

    public List<Integer> postorderTraversal(TreeNode root) {

        /*************** ITERATIVE METHOD - ONE STACK APPROACH ************** */

        Stack<TreeNode> stack = new Stack<>();
        List<Integer> traversalList = new ArrayList<>();
        //This is to keep track that the node is visited. Otherwise loop will be formed.
        TreeNode visitedNode = null;

        TreeNode currNode = root;

        while(currNode != null || !stack.isEmpty()){
            if(currNode != null){
                stack.push(currNode);
                currNode = currNode.left;
            } else {
                TreeNode topNode = stack.peek();
                if(topNode.right != null && visitedNode != topNode.right){
                    currNode = topNode.right;
                } else {
                    traversalList.add(topNode.val);
                    visitedNode = stack.pop();
                }
            }
        }

        return traversalList;


        /*************** ITERATIVE METHOD - TWO STACK APPROACH ************** */

        // Stack<TreeNode> stack1 = new Stack<>();
        // Stack<TreeNode> stack2 = new Stack<>();
        // List<Integer> traversalList = new ArrayList<>();

        // /*
        //     We will use the modified preorder traversal
        //     root -> right -> left
        //     We store the result from stack 1 to stack 2.
        //     Resultant will be ===> left --> right --> root
        // */

        // if(root == null){
        //     return traversalList;
        // }

        // stack1.push(root);

        // while(!stack1.isEmpty()){
        //     TreeNode currNode = stack1.pop();
        //     stack2.push(currNode);

        //     if(currNode.left != null){
        //         stack1.push(currNode.left);
        //     }

        //     if(currNode.right != null){
        //         stack1.push(currNode.right);
        //     }
        // }

        // while(!stack2.isEmpty()){
        //     traversalList.add(stack2.pop().val);
        // }



        // return traversalList;

        /*************** RECURSIVE METHOD ************** */

        // List<Integer> traversalList = new ArrayList<>();
        // postorderTraversal(root, traversalList);
        // return traversalList;
    }

    public void inorderTraversal(TreeNode root, List<Integer> traversalList){
        if(root == null){
            return;
        }

        inorderTraversal(root.left, traversalList);
        traversalList.add(root.val);
        inorderTraversal(root.right, traversalList);


    }

    public List<Integer> inorderTraversal(TreeNode root) {

        //************ ITERATIVE METHOD ******************* */

        Stack<TreeNode> stack = new Stack<>();
        List<Integer> traversalList = new ArrayList<>();
        if(root == null){
            return traversalList;
        }

        TreeNode currNode = root;

        while(currNode != null || !stack.isEmpty()){
            //Moving to the leftMost element.
            while(currNode != null){
                stack.push(currNode);
                currNode = currNode.left;
            }

            currNode = stack.pop();
            traversalList.add(currNode.val);
            currNode = currNode.right;
        }

        return traversalList;

        // *********** RECURSIVE METHOD *******************
        // List<Integer> traversalList = new ArrayList<>();
        // inorderTraversal(root, traversalList);
        // return traversalList;
    }

    public void preorderTraversalHelper(TreeNode root, List<Integer> preorderTraversalList){
        if(root == null){
            return;
        }

        preorderTraversalList.add(root.val);
        preorderTraversalHelper(root.left, preorderTraversalList);
        preorderTraversalHelper(root.right, preorderTraversalList);
    }

    public List<Integer> preorderTraversal(TreeNode root) {

        /*
            Time Complexity: O(N) --> We visit each node once.
            Space Complexity:
                --> O(log N) --> For balanced tree
                --> O(N) --> For skewed tree
         */

        //****************** ITERATIVE METHOD ****************** */

        Stack<TreeNode> stack = new Stack<>();
        List<Integer> traversalList = new ArrayList<>();
        if(root == null){
            return traversalList;
        }

        stack.push(root);

        while(!stack.isEmpty()){
            TreeNode currNode = stack.pop();
            traversalList.add(currNode.val);

            //Since Stack is LIFO, we will add the right first.

            if(currNode.right != null){
                stack.push(currNode.right);
            }

            if(currNode.left != null){
                stack.push(currNode.left);
            }
        }

        return traversalList;

        //****************** RECURSIVE METHOD ****************** */

//        List<Integer> preorderTraversalList = new ArrayList<>();
//        preorderTraversalHelper(root,preorderTraversalList);
//        return preorderTraversalList;
    }

}
