package com.datastructues.binaryTrees;

import java.util.*;

public class HardProblems {

    private TreeNode getIP(TreeNode node, TreeNode currNode){
        while(node.right != null && node.right != currNode){
            node = node.right;
        }
        return node;
    }

    public void flatten(TreeNode root) {
        /*
            BRUTE FORCE APPROACH:
                --> Create a new treenode
                --> Do preorder traversal, create and add the nodes to the new treeNode.
                --> return that treenode.

            TC: O(N)
            SC: O(N)

            OPTIMAL APPROACH:
                --> Making changes inplace.
                --> We will find the IP, and point it to the currNode.right.
                --> Break the currNode connection and point it to the curr.left.
                --> Make currNode.left = null
                --> Move to next node.
        */

        /************************* OPTIMAL SOLUTION *********************** */

        TreeNode currNode = root;

        while(currNode != null){
            if(currNode.left != null){
                TreeNode predecessor = currNode.left;
                while(predecessor.right != null){
                    predecessor = predecessor.right;
                }
                predecessor.right = currNode.right;
                currNode.right = currNode.left;
                currNode.left = null;
                currNode = currNode.right;
            } else {
                currNode = currNode.right;
            }
        }

        /************************* BRUTE FORCE SOLUTION ******************* */

        // TreeNode listRootNode = new TreeNode(-1);
        // TreeNode listCurrNode = listRootNode;
        // TreeNode currNode = root;

        // while(currNode != null){
        //     if(currNode.left == null){
        //         listCurrNode.right = new TreeNode(currNode.val);
        //         listCurrNode = listCurrNode.right;
        //         currNode = currNode.right;
        //     } else {
        //         TreeNode inOrderPredecessor = getIP(currNode.left, currNode);
        //         if(inOrderPredecessor.right == null){
        //             inOrderPredecessor.right = currNode;
        //             listCurrNode.right = new TreeNode(currNode.val);
        //             listCurrNode = listCurrNode.right;
        //             currNode = currNode.left;
        //         } else {
        //             inOrderPredecessor.right = null;
        //             currNode = currNode.right;
        //         }
        //     }
        // }

        // // Copying the listRootNode values to root;
        // listRootNode = listRootNode.right;
        // currNode = root;
        // while(listRootNode != null){
        //     currNode.val = listRootNode.val;

        //     if(listRootNode.right == null){
        //         currNode.left = null;
        //         currNode.right = null;
        //         break;
        //     }
        //     if(currNode.right == null){
        //         currNode.right = new TreeNode();
        //     }
        //     currNode.left = null;
        //     currNode = currNode.right;
        //     listRootNode = listRootNode.right;
        // }
    }

    private TreeNode getInorderPredecessor(TreeNode node, TreeNode currNode){
        while(node.right != null && node.right != currNode){
            node = node.right;
        }
        return node;
    }

    private List<Integer> morrisTraversalPreOrder(TreeNode root){
        List<Integer> ansList = new ArrayList<>();
        TreeNode currNode = root;

        //preorder --> root -- left -- right;
        while(currNode != null){
            if(currNode.left == null){
                ansList.add(currNode.val);
                currNode = currNode.right;
            } else {
                TreeNode inorderPredecessor = getInorderPredecessor(currNode.left, currNode);
                if(inorderPredecessor.right == null){
                    inorderPredecessor.right = currNode;
                    ansList.add(currNode.val);
                    currNode = currNode.left;
                } else {
                    inorderPredecessor.right = null;
                    currNode = currNode.right;
                }
            }
        }

        return ansList;
    }

    public TreeNode getRightMostNode(TreeNode root, TreeNode currNode){
        while(root.right != null && root.right != currNode){
            root = root.right;
        }
        return root;
    }


    public List<Integer> morrisTraversal(TreeNode root){
        List<Integer> ansList = new ArrayList<>();
        TreeNode currNode = root;
        while(currNode != null){
            if(currNode.left == null){
                ansList.add(currNode.val);
                currNode = currNode.right;
            } else {
                TreeNode rightMostNode = getRightMostNode(currNode.left, currNode);
                if(rightMostNode.right == null){
                    rightMostNode.right = currNode;
                    currNode = currNode.left;
                } else {
                    rightMostNode.right = null;
                    ansList.add(currNode.val);
                    currNode = currNode.right;
                }
            }
        }

        return ansList;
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

        //************ MORRIS TRAVERSAL METHOD ************ */

        return morrisTraversal(root);

    }


    int postOrderIndex = 0;

    private TreeNode buildTreePostOrder(int[] inorder, int[] postorder, int left, int right, Map<Integer, Integer> map){
        if(left > right){
            return null;
        }
        TreeNode root = new TreeNode(postorder[postOrderIndex]);
        int inOrderIndex = map.get(postorder[postOrderIndex]);
        postOrderIndex--;

        root.right = buildTreePostOrder(inorder, postorder, inOrderIndex + 1, right, map);
        root.left = buildTreePostOrder(inorder, postorder, left, inOrderIndex - 1, map);

        return root;
    }

    public TreeNode buildTreePostOrder(int[] inorder, int[] postorder) {
        /*
            APPROACH:
                -- Postorder --> left, right, root.
                -- We will follow the similar approach as in preorder and inorder.
                -- We will build the root, then right and then left.
        */
        postOrderIndex = postorder.length - 1;
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < inorder.length; i++){
            map.put(inorder[i], i);
        }
        return buildTreePostOrder(inorder, postorder, 0, inorder.length - 1, map);
    }

    int preOrderIndex = 0;

    private TreeNode buildTree(int[] preorder, int[] inorder,  int left, int right, Map<Integer,Integer> map){
        if(left > right){
            return null;
        }

        TreeNode root = new TreeNode(preorder[preOrderIndex]);
        int inOrderIndex = map.get(preorder[preOrderIndex]);
        preOrderIndex++;

        root.left = buildTree(preorder, inorder, left, inOrderIndex - 1, map);
        root.right = buildTree(preorder, inorder, inOrderIndex + 1, right, map);

        return root;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
       /*
            APPROACH:
                --> Traverse the preorder array
                --> Create node when visiting the root.
                --> Use inorder to track the left and right subtree

            TC: O(N) --> Creating each Nodes.
            SC: O(N) --> Recursion Stack and HashMap
       */

        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < inorder.length; i++){
            map.put(inorder[i], i);
        }
        return buildTree(preorder, inorder, 0, inorder.length - 1, map);
    }

    public int getLeftHeight(TreeNode root){
        int count = 0;
        while(root != null){
            count++;
            root = root.left;
        }
        return count;
    }

    public int getRightHeight(TreeNode root){
        int count = 0;
        while(root != null){
            count++;
            root = root.right;
        }
        return count;
    }

    public int countNodes(TreeNode root) {
        /*
            BFS APPROACH:
            - We can do level order traversal and when we are popping from queue, we increase the count;
            - Time Complexity: O(N)
            - Space Complexity: O(N)

            DFS APPROACH:
            - Get the count from left.
            - Get the count from right.
            - Add +1 and return
            - Time Complexity: O(N)
            - Space Complexity: O(H)

            MORE OPTIMAL METHOD:
                - Since it is a complete binary tree, the nodes in CBT will be 2^h - 1;

        */

        //*************************** MOST OPTIMAL APPROACH ****************** */

        if(root == null)
            return 0;

        int leftHeight = getLeftHeight(root);
        int rightHeight = getRightHeight(root);

        if(leftHeight == rightHeight)
            return (1<<leftHeight) - 1;

        return countNodes(root.left) + countNodes(root.right) + 1;


        //*************************** DFS METHOD ***************************** */

        // if(root == null)
        //     return 0;

        // int leftCount = countNodes(root.left);
        // int rightCount = countNodes(root.right);

        // return leftCount + rightCount + 1;

        //*************************** BFS METHOD ***************************** */

        // int count = 0;
        // if(root == null)
        //     return 0;
        // Queue<TreeNode> queue = new ArrayDeque<>();
        // queue.add(root);

        // while(!queue.isEmpty()){
        //     TreeNode currNode = queue.remove();
        //     count++;
        //     if(currNode.left != null)
        //         queue.add(currNode.left);
        //     if(currNode.right != null)
        //         queue.add(currNode.right);
        // }

        // return count;
    }

    public void getParents(TreeNode root, TreeNode parent, Map<TreeNode, TreeNode> parentMap){
        if(root == null)
            return;
        parentMap.put(root,parent);
        getParents(root.left, root, parentMap);
        getParents(root.right, root, parentMap);
    }

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        /*
            - The Idea to the problem is to try traversing in all the three directions
                - left, right, parent.
            - We will use Hashmaps to store the parent of each node.
            - Then we will use BFS and traverse from the target.
            - We will keep track of visited nodes.
            - When level == k, break from the while loop.
            - The stack will contain the nodes that are k distance away.
        */

        List<Integer> ansList = new ArrayList<>();
        Map<TreeNode, TreeNode> parentMap = new HashMap<>(); // <Child,Parent>
        Queue<TreeNode> queue = new ArrayDeque<>();
        Set<TreeNode> visited = new HashSet<>();
        //Build Parent Map
        getParents(root, null, parentMap);

        //Do BFS traversal
        queue.add(target);
        visited.add(target);

        int currentLevel = 0;
        while(!queue.isEmpty()){
            int queueSize = queue.size();
            if(currentLevel == k)
                break;
            for(int i = 0; i < queueSize; i++){
                TreeNode currNode = queue.remove();

                if(currNode.left != null && !visited.contains(currNode.left)){
                    visited.add(currNode.left);
                    queue.add(currNode.left);
                }

                if(currNode.right != null && !visited.contains(currNode.right)){
                    visited.add(currNode.right);
                    queue.add(currNode.right);
                }

                if(parentMap.get(currNode) != null && !visited.contains(parentMap.get(currNode))){
                    visited.add(parentMap.get(currNode));
                    queue.add(parentMap.get(currNode));
                }
            }
            currentLevel++;
        }

        while(!queue.isEmpty()){
            ansList.add(queue.remove().val);
        }

        return ansList;
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        /*
            Intuition for this problem is as below:
                - Whenever the root is equal to one of the nodes p and q, we return them.
                - We traverse from the root to bottom.
                - We search the left subtree for p and q
                - We search the right subtree for p and q
                - Four cases arises:
                    - If leftSubtree && rightSubtree are valid, then it means the root is the LCA.
                    - If either one of them is null, return the other node.
                    - If both are null, return NULL.

                Time Complexity: O(N) --> Visiting all nodes.
                Space Complexity: O(N) --> In case of skewed tree, we may get O(N).
        */

        if(root == null)
            return null;

        if(root == p || root == q)
            return root;

        TreeNode leftLCA = lowestCommonAncestor(root.left, p, q);
        TreeNode rightLCA = lowestCommonAncestor(root.right, p, q);

        if(leftLCA != null && rightLCA != null)
            return root;
        else if(leftLCA != null && rightLCA == null)
            return leftLCA;
        else
            return rightLCA;

    }

    class TreeNodeIndex {
        TreeNode treeNode;
        int index;

        public TreeNodeIndex(TreeNode treeNode, int index){
            this.treeNode = treeNode;
            this.index = index;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {

        /*
            - We approach this problem by moving in the level order traversal.
            - We use CBT (Complete Binary Tree) Indexing.
                --> For left node, --> 2i + 1
                --> For right node, --> 2i + 2
                --> For parent node, --> (i - 1) / 2;
            - Then the width is endingIndex - startingIndex + 1;
        */

        if(root == null)
            return 0;
        int maxWidth = 0;
        // Queue<Pair<TreeNode, Integer>> queue = new LinkedList<>();
        // queue.add(new Pair<TreeNode, Integer>(root, 0));
        Queue<TreeNodeIndex> queue = new LinkedList<>();
        queue.add(new TreeNodeIndex(root, 0));

        while(!queue.isEmpty()){
            int levelSize = queue.size();
            // int minIndex = queue.peek().getValue();
            int minIndex = queue.peek().index;
            int startingIndex = 0;
            int endingIndex = 0;

            for(int i = 0; i < levelSize; i++){
                // Pair<TreeNode, Integer> currPair = queue.remove();
                TreeNodeIndex currTreeNodeIndex = queue.remove();
                if(i == 0){
                    // startingIndex = currPair.getValue() - minIndex;
                    startingIndex = currTreeNodeIndex.index - minIndex;
                }

                if(i == levelSize - 1){
                    // endingIndex = currPair.getValue() - minIndex;
                    endingIndex = currTreeNodeIndex.index - minIndex;
                }

                if(currTreeNodeIndex.treeNode.left != null){
                    // queue.add(new Pair<TreeNode, Integer>(currPair.getKey().left, 2 * currPair.getValue() + 1));
                    queue.add(new TreeNodeIndex(currTreeNodeIndex.treeNode.left, currTreeNodeIndex.index * 2 + 1));
                }

                if(currTreeNodeIndex.treeNode.right != null){
                    // queue.add(new Pair<TreeNode,Integer>(currPair.getKey().right, 2 * currPair.getValue() + 2));
                    queue.add(new TreeNodeIndex(currTreeNodeIndex.treeNode.right, currTreeNodeIndex.index * 2 + 2));
                }
            }
            maxWidth = Math.max(maxWidth, endingIndex - startingIndex + 1);
        }
        return maxWidth;
    }

}
