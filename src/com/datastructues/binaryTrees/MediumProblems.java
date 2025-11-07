package com.datastructues.binaryTrees;

import java.util.*;

public class MediumProblems {

    public boolean dfs(TreeNode left, TreeNode right){
        if(left == null && right == null)
            return true;
        if(left == null || right == null)
            return false;
        if(left.val != right.val)
            return false;

        return dfs(left.left, right.right) && dfs(left.right, right.left);
    }

    public boolean isSymmetric(TreeNode root) {

        /*
            SOLUTION (USING QUEUES):
                - We can use queues. First we will get two elements and validate them.
                - Then we push right nodes left and left node's right to queue.

            SOLUTION (USING RECURSION):
                -
        */
        /************************* USING RECURSION ********************** */

        if(root == null)
            return true;

        return dfs(root.left, root.right);

        /************************* USING QUEUES ************************* */
        // if(root == null)
        //     return true;

         //Queue<TreeNode> queue = new LinkedList<>();

        // queue.add(root.left);
        // queue.add(root.right);
        // while(!queue.isEmpty()){
        //     TreeNode node1 = queue.remove();
        //     TreeNode node2 = queue.remove();

        //     if(node1 == null && node2 == null){
        //         continue;
        //     }
        //     if(node1 == null || node2 == null){
        //         return false;
        //     }

        //     if(node1.val != node2.val){
        //         return false;
        //     }


        //     queue.add(node1.left);
        //     queue.add(node2.right);
        //     queue.add(node1.right);
        //     queue.add(node2.left);
        // }

        // return true;
    }

    public void dfs(TreeNode root, int level, List<Integer> rightSideViewList){
        if(root == null)
            return;

        if(level == rightSideViewList.size())
            rightSideViewList.add(root.val);

        dfs(root.right, level + 1, rightSideViewList);
        dfs(root.left, level + 1, rightSideViewList);
    }

    public List<Integer> rightSideView(TreeNode root) {
        /*
            BFS SOLUTION:
                - We will do the level order traversal and get all the last nodes.
                - Time Complexity: O(N) --> Every Node is visited once.
                - space Complexity: O(N) --> The last level may have atmost N/2 nodes.

            DFS SOLUTION:
                - We can go in this traversal order; root --> right --> left
                - Whenever we encounter the rightmost element of the level, we add it.
                - Consider the size of the list as the level.

        */

        /***************************** DFS SOLUTION ************************** */

        List<Integer> rightSideViewList = new ArrayList<>();

        if(root == null)
            return rightSideViewList;

        dfs(root, 0, rightSideViewList);

        return rightSideViewList;

        /***************************** BFS SOLUTION ************************** */

        // List<Integer> rightSideViewList = new ArrayList<>();
         //Queue<TreeNode> queue = new ArrayDeque<>();
//         if(root == null)
        //     return rightSideViewList;

         //queue.add(root);


        // while(!queue.isEmpty()){
        //     int levelSize = queue.size();
        //     for(int i = 0; i < levelSize; i++){
        //         TreeNode currNode = queue.remove();
        //         if(i == levelSize - 1)
        //             rightSideViewList.add(currNode.val);
        //         if(currNode.left != null)
        //             queue.add(currNode.left);
        //         if(currNode.right != null)
        //             queue.add(currNode.right);
        //     }
        // }

        // return rightSideViewList;
    }

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        /*
            SOLUTION:
                - Basically we do levelorder traversal. We just keep track of the levels
                - For odd levels we reverse the list before adding it to the zigzagList.
                - Time Complexity: O(N) + O(K) ==> O(N)
                - Space Complexity: O(N) --> At max the last level will have N/2 nodes.
        */

        boolean leftToRight = true;
        List<List<Integer>> zigzagList = new ArrayList<>();
        Queue<TreeNode> queue = new ArrayDeque<>();
        if(root == null)
            return zigzagList;

        queue.add(root);

        while(!queue.isEmpty()){
            int levelSize = queue.size();
            LinkedList<Integer> smallList = new LinkedList<>();
            for(int i = 0; i < levelSize; i++){
                TreeNode currNode = queue.remove();
                if(!leftToRight)
                    smallList.addFirst(currNode.val);
                else
                    smallList.addLast(currNode.val);
                if(currNode.left != null)
                    queue.add(currNode.left);
                if(currNode.right != null)
                    queue.add(currNode.right);
            }
            zigzagList.add(smallList);
            leftToRight = !leftToRight;
        }

        return zigzagList;
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p == null && q == null)
            return true;

        if(p != null && q != null){
            boolean currNodeSame = (p.val == q.val);
            boolean isLeftSubTreeSame = isSameTree(p.left,q.left);
            boolean isRightSubTreeSame = isSameTree(p.right, q.right);

            return currNodeSame && isLeftSubTreeSame && isRightSubTreeSame;
        }

        // Case when one node is null;
        return false;

    }

    private int maxPathSum = Integer.MIN_VALUE;

    public int postOrderTraversal(TreeNode root){
        if(root == null)
            return 0;

        int leftMaxPathSum = Math.max(0, postOrderTraversal(root.left));
        int rightMaxPathSum = Math.max(0,postOrderTraversal(root.right));

        //Changing the global variable that stores the max value;
        maxPathSum = Math.max(maxPathSum, leftMaxPathSum + rightMaxPathSum + root.val);

        //Returning best branch to the root;
        return root.val + Math.max(leftMaxPathSum, rightMaxPathSum);
    }

    public int maxPathSum(TreeNode root) {

        /*
            SOLUTION:
                - We will start from the bottom.
                - We will get the maxsum from left and right node.
                - Compute the maxSum --> currNode.val + left + right and store it in global variable.
                - Then we return the best path sum to the parent node.
        */

        int maxSum = postOrderTraversal(root);
        return maxPathSum;
    }

    private int diameter = 0;

    public int height(TreeNode root){
        if(root == null)
            return 0;

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        diameter = Math.max(diameter, leftHeight + rightHeight);

        return 1 + Math.max(leftHeight, rightHeight);
    }

    public int diameterOfBinaryTree(TreeNode root) {

        /*
            BRUTE FORCE SOLUTION:
                - We will find the height of left subtree and right subtree.
                - Add it. The max will be stored as diameter.
        */


        int height = height(root);
        return diameter;
    }

    public int checkHeight(TreeNode root){
        if(root == null)
            return 0;

        int leftHeight = checkHeight(root.left);
        if(leftHeight == -1)
            return -1;
        int rightHeight = checkHeight(root.right);
        if(rightHeight == -1)
            return -1;

        if(Math.abs(leftHeight - rightHeight) > 1)
            return -1;

        return 1 + Math.max(leftHeight, rightHeight);
    }

    // public int height(TreeNode root){
    //     if(root == null)
    //         return 0;
    //     return Math.max(height(root.left), height(root.right)) + 1;
    // }

    public boolean isBalanced(TreeNode root) {
        /*
            SOLUTION:
                - We will find the depth of left subtree, right subtree.
                - if its greater than 1, return false;
                - TC: O(N^2) --> Since we are computing height at each node (in Skewed trees).

            OPTIMIZED SOLUTION:
                - We will start from the bottom (postorder)
                - Thus we will be visiting each node once only.
                - TC: O(N)
                - SC: O(H)
        */

        /*********************** OPTIMIZED SOLUTION **************** */

        if(root == null)
            return true;

        return checkHeight(root) != -1;


        /*********************** SOLUTION ************************** */
        // if(root == null)
        //     return true;

        // int leftHeight = height(root.left);
        // int rightHeight = height(root.right);

        // return (Math.abs(leftHeight - rightHeight) <= 1 && isBalanced(root.left) && isBalanced(root.right));

    }

    public int maxDepth(TreeNode root) {
        /*
            SOLUTION (RECURSIVE):
                - Get the leftDepth, rightDepth.
                - return max(leftDepth, rightDepth) + 1;
                - TC --> O(N) --> Since each node is visited once.
                - SC --> O(H) --> function call stack --> Max active recursive calls = Height of the tree.

            SOLUTION (USING QUEUES):
                - Basically we do level order traversal and increment the depth once completed.
                - Time Complexity: O(N)
                - Space Complexity: O(N) --> Since the last level could hold N/2 nodes.

            SOLUTION (USING STACKS):
                - We will use our own stacks. We will have Pair<TreeNode, Depth>
                - At each point, we will compare the depth and store the maxDepth.
                - TC: O(N)
                - SC: O(H) --> The stack will hold at max the height of the tree in it.
        */

        /********************** ITERATIVE APPROACH (USING STACKS) *******/

        // Stack<Pair<TreeNode, Integer>> stack = new Stack<>();
        // int maxDepth = 0;
        // if(root == null)
        //     return 0;

        // stack.push(new Pair<>(root,1));

        // while(!stack.isEmpty()){
        //     Pair<TreeNode, Integer> currPair = stack.pop();
        //     TreeNode currNode = currPair.getKey();
        //     int currDepth = currPair.getValue();

        //     if(currNode != null){
        //         maxDepth = Math.max(maxDepth, currDepth);
        //         stack.push(new Pair<>(currNode.left, currDepth + 1));
        //         stack.push(new Pair<>(currNode.right, currDepth + 1));
        //     }
        // }

        // return maxDepth;

        /********************** ITERATIVE APPROACH (USING QUEUES) ***** */

        // Queue<TreeNode> queue = new ArrayDeque<>();
        // int maxDepth = 0;

        // if(root == null)
        //     return 0;

        // queue.add(root);

        // while(!queue.isEmpty()){
        //     int levelSize = queue.size();
        //     for(int i = 0; i < levelSize; i++){
        //         TreeNode currNode = queue.remove();
        //         if(currNode.left != null)
        //             queue.add(currNode.left);
        //         if(currNode.right != null)
        //             queue.add(currNode.right);
        //     }

        //     maxDepth++;
        // }

        // return maxDepth;

        /********************** RECURSIVE APPROACH ******************** */

        if(root == null){
            return 0;
        }

        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);

        return 1 + Math.max(leftDepth, rightDepth);

    }
}
