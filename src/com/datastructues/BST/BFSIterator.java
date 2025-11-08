package com.datastructues.BST;

import com.datastructues.binaryTrees.TreeNode;

import java.util.Stack;

class BFSIterator{
    public Stack<TreeNode> stack = new Stack<>();
    boolean forward = true;

    public BFSIterator(TreeNode root, boolean isForward){
        forward = isForward;
        pushAll(root);
    }

    public void pushAll(TreeNode root){
        while(root != null){
            stack.push(root);
            if(forward){
                root = root.left;
            } else {
                root = root.right;
            }
        }
    }

    public boolean hasNext(){
        return !stack.isEmpty();
    }

    public int next(){
        TreeNode ansNode = stack.pop();
        if(forward){
            pushAll(ansNode.right);
        } else {
            pushAll(ansNode.left);
        }
        return ansNode.val;
    }

}
