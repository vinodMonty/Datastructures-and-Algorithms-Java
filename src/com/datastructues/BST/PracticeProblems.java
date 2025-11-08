package com.datastructues.BST;

import com.datastructues.binaryTrees.TreeNode;

import java.util.List;
import java.util.Set;

public class PracticeProblems {

    int arrayListIndex = 0;

    TreeNode first = null;
    TreeNode second = null;
    TreeNode prev = null;

    private void inorderTraversal(TreeNode root, List<Integer> arrayList){
        if(root == null){
            return;
        }
        inorderTraversal(root.left, arrayList);
        arrayList.add(root.val);
        inorderTraversal(root.right, arrayList);
    }

    private void inorderTraversalChangeValues(TreeNode root, List<Integer> arrayList){
        if(root == null){
            return;
        }
        inorderTraversalChangeValues(root.left, arrayList);
        root.val = arrayList.get(arrayListIndex++);
        inorderTraversalChangeValues(root.right, arrayList);
    }

    private void inorderTraversalOptimalAppraoch(TreeNode root){
        if(root == null){
            return;
        }

        inorderTraversalOptimalAppraoch(root.left);
        if(prev != null && root.val < prev.val){
            if(first == null){
                first = prev;
            }
            second = root;
        }
        prev = root;
        inorderTraversalOptimalAppraoch(root.right);
    }

//    private TreeNode getInorderPredecessor(TreeNode root, TreeNode currNode){
//        while(root.right != null && root.right != currNode){
//            root = root.right;
//        }
//        return root;
//    }

    public void recoverTree(TreeNode root) {
        /*
            BRUTE FORCE:
                - Use inorder traversal and store the ans in an arrayList
                - Then sort the arrayList.
                - Then again change the values in the tree.

                - Time Complexity: O(N) + O(NlogN) + O(N) --> O(NlogN)
                - Space Complexity: O(N) --> ArrayList storing values

            OPTIMAL APPROACH:
                - We will use two nodes for tracking the anomaly node and one node to track previous.
                - We will do inorder traversal.
                    -> Get the first, second anomaly node.
                    -> Then we swap the values for those nodes.

                - TC --> O(N) --> Traversing all the nodes and processing them
                - SC --> O(height of the tree) --> Recursion stack. Worst case O(N) in case of skewed trees.

            SPACE OPTIMIZATION APPROACH USING MORRIS TRAVERSAL:
                - We can avoid the Recursion stack using morris inorder traversal.
                - SC --> O(1)
                - TC --> O(N)

        */

        /************************* MORRIS TRAVERSAL ************************ */

        TreeNode currNode = root;

        while(currNode != null){
            if(currNode.left == null){
                if(prev != null && prev.val > currNode.val){
                    if(first == null){
                        first = prev;
                    }
                    second = currNode;
                }
                prev = currNode;
                currNode = currNode.right;
            } else {
                TreeNode inorderPredecessor = getInorderPredecessor(currNode.left, currNode);
                if(inorderPredecessor.right == null){
                    inorderPredecessor.right = currNode;
                    currNode = currNode.left;
                } else {
                    inorderPredecessor.right = null;
                    if(prev != null && prev.val > currNode.val){
                        if(first == null){
                            first = prev;
                        }
                        second = currNode;
                    }
                    prev = currNode;
                    currNode = currNode.right;
                }
            }
        }

        int temp = first.val;
        first.val = second.val;
        second.val = temp;

        /************************* OPTIMAL APPROACH ************************ */

        // inorderTraversalOptimalAppraoch(root);

        // int temp = first.val;
        // first.val = second.val;
        // second.val = temp;

        /************************* BRUTE FORCE APPROACH ******************** */

        // List<Integer> ansList = new ArrayList<>();
        // inorderTraversal(root, ansList);
        // Collections.sort(ansList);
        // inorderTraversalChangeValues(root, ansList);
    }

    private void inorder(TreeNode root, List<Integer> sortedList){
        if(root == null){
            return;
        }
        inorder(root.left, sortedList);
        sortedList.add(root.val);
        inorder(root.right, sortedList);
    }

    private boolean dfs(TreeNode root, Set<Integer> set, int k){
        if(root == null)
            return false;

        if(set.contains(k - root.val)){
            return true;
        }
        set.add(root.val);
        return dfs(root.left, set, k) || dfs(root.right, set, k);
    }

    public boolean findTarget(TreeNode root, int k) {
        /*
            BRUTE FORCE APPROACH:
                - Do Inorder traversal
                - Store the ans in arraylist.
                - Traverse from left and right

                Time complexity --> O(N) --> Traversing the node & finding node in list
                Space Complexity --> O(N) --> Storing the values in list

            ANOTHER APPROACH:
                - We can do DFS
                - We can store the elements in the set
                - If curr - k contains in the set, then return true

                Time Complexity --> O(N) --> Traversing all nodes
                Space Complexity --> O(N) --> Storing elements in set;

            BETTER SOLUTION:
                - We can use BFS Iterators

        */

        /************************** BETTER SOLUTION **************************** */

        BFSIterator leftIterator = new BFSIterator(root, true);
        BFSIterator rightIterator = new BFSIterator(root, false);

        int leftVal = leftIterator.next();
        int rightVal = rightIterator.next();

        while(leftVal < rightVal){
            int currSum = leftVal + rightVal;
            if(currSum == k){
                return true;
            } else if(currSum > k){
                if(rightIterator.hasNext()){
                    rightVal = rightIterator.next();
                } else {
                    return false;
                }
            } else {
                if(leftIterator.hasNext()){
                    leftVal = leftIterator.next();
                } else {
                    return false;
                }
            }
        }

        return false;

        /*************************** ANOTHER APPROACH ************************** */

        // Set<Integer> set = new HashSet<>();

        // return dfs(root, set, k);


        /*************************** BRUTE FORCE APPROACH ********************** */
        // List<Integer> sortedList = new ArrayList<>();
        // inorder(root, sortedList);
        // int left = 0;
        // int right = sortedList.size() - 1;
        // while(left < right){
        //     if(sortedList.get(left) + sortedList.get(right) == k){
        //         return true;
        //     } else if(sortedList.get(left) + sortedList.get(right) > k){
        //         right--;
        //     } else {
        //         left++;
        //     }
        // }
        // return false;
    }

    private int preorderIndex = 0;

    private TreeNode bstFromPreorder(int[] preorder, int upperBound){

        if(preorderIndex >= preorder.length || preorder[preorderIndex] > upperBound){
            return null;
        }

        TreeNode root = new TreeNode(preorder[preorderIndex]);
        preorderIndex++;
        root.left = bstFromPreorder(preorder, root.val);
        root.right = bstFromPreorder(preorder, upperBound);

        return root;
    }

    public TreeNode bstFromPreorder(int[] preorder) {
        /*
            APPRAOCH:
                --> We keep track of upperbound

            TC: O(N)
            SC: O(H) --> Recursion Stack
        */

        return bstFromPreorder(preorder,Integer.MAX_VALUE);
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        /*
            APPROACH:
                --> The approach is same as the binary tree.
                --> The difference is that we check only the subtree that will have the value.

            TC: O()

            OPTIMAL APPROACH:
                --> We will use while loop.
                --> We will traverse the tree
                --> If both the values are not present in the same subtree, we will return current node.
        */

        /*************************** OPTIMAL APPROACH ********************* */

        while(root != null){
            if(root.val > p.val && root.val > q.val){
                root = root.left;
            } else if(root.val < p.val && root.val < q.val){
                root = root.right;
            } else {
                return root;
            }
        }

        return null;

        /*************************** APPROACH ***************************** */
        // if(root == null){
        //     return null;
        // }

        // if(root.val < p.val && root.val < q.val){
        //     return lowestCommonAncestor(root.right, p, q);
        // } else if(root.val > p.val && root.val > q.val){
        //     return lowestCommonAncestor(root.left, p, q);
        // } else {
        //     return root;
        // }
    }

    public boolean isValidBST(TreeNode root) {

        /*
            APPROACH:
                - We will make preorder traversal.
                - Keep a track of the range of min and max values.

            TC: O(N)
            SC: O(heightOfTheTree)
        */

        return isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public boolean isValidBST(TreeNode root, long min, long max){
        if(root == null){
            return true;
        }

        if(root.val <= min || root.val >= max){
            return false;
        }

        return isValidBST(root.left, min, root.val) && isValidBST(root.right, root.val, max);
    }

    private TreeNode getInorderPredecessor(TreeNode node, TreeNode currNode){
        while(node.right != null && node.right != currNode){
            node = node.right;
        }

        return node;
    }

    private int kthSmallestElementMorrisTraversal(TreeNode root, int k){
        int count = 0;
        TreeNode currNode = root;

        while(currNode != null){
            if(currNode.left == null){
                count++;
                if(count == k){
                    return currNode.val;
                }
                currNode = currNode.right;
            } else {
                TreeNode inorderPredecessor = getInorderPredecessor(currNode.left, currNode);
                if(inorderPredecessor.right == null){
                    inorderPredecessor.right = currNode;
                    currNode = currNode.left;
                } else {
                    inorderPredecessor.right = null;
                    count++;
                    if(count == k){
                        return currNode.val;
                    }
                    currNode = currNode.right;
                }
            }
        }
        return -1;
    }


    public int kthSmallest(TreeNode root, int k) {
        /*
            APPROACH:
                --> Inorder Traversal in BST will give the nodes in ascending order.
                --> We will store them in a list and get the kth element.

            TC: O(N) --> Traversing the node
            SC: O(N) --> List that stores the nodes.

            BETTER SOLUTION:
                - We can use Morris Inorder Traversal to Reduce the space complexity.
                - We will track the count. When it equals K, we are processing Kth smallest node.
                - We will return that node.

            TC: O(N) --> Traversing the nodes
            SC: O(1) --> Constant space.
        */
        /********************* BETTER APPROACH ******************* */

        return kthSmallestElementMorrisTraversal(root, k);


        /********************* APPROACH ************************** */
        // List<Integer> list = new ArrayList<>();
        // elementsInSortedOrder(root, list);
        // return list.get(k - 1);
    }

    public void elementsInSortedOrder(TreeNode root, List<Integer> list){
        if(root == null){
            return;
        }
        elementsInSortedOrder(root.left, list);
        list.add(root.val);
        elementsInSortedOrder(root.right, list);
    }
    public TreeNode getRightMostNode(TreeNode root){
        while(root.right != null){
            root = root.right;
        }
        return root;
    }

    public TreeNode deleteHelper(TreeNode root){
        if(root.left == null){
            return root.right;
        } else if(root.right == null){
            return root.left;
        }
        TreeNode rightNode = root.right;
        TreeNode leftSideRightMostNode = getRightMostNode(root.left);
        leftSideRightMostNode.right = rightNode;
        return root.left;
    }

    public TreeNode deleteNode(TreeNode root, int key) {
        /*
            APPROACH:
                - Find the node to be deleted.
                - Map that node's right to the righmost node of the left
                - return the root.

            TC: O(height of the Tree)
            SC: O(1)
        */

        if(root == null)
            return null;

        if(root.val == key){
            return deleteHelper(root);
        }
        TreeNode currNode = root;
        while(currNode != null){
            if(currNode.val > key){
                if(currNode.left != null && currNode.left.val == key){
                    currNode.left = deleteHelper(currNode.left);
                } else {
                    currNode = currNode.left;
                }
            } else {
                if(currNode.right != null && currNode.right.val == key){
                    currNode.right = deleteHelper(currNode.right);
                } else {
                    currNode = currNode.right;
                }
            }
        }
        return root;
    }
    public TreeNode insertIntoBST(TreeNode root, int val) {
        /*
            APPROACH:
                - We will be adding the node at the end of the leaf.
                - We will validate the place where the node will be located.
                - If its the leaf node, we will add it to either right or left based on validation.

            - TC --> O(height of Tree)
            - SC --> O(1)

        */

        if(root == null){
            return new TreeNode(val);
        }
        TreeNode currNode = root;
        while(true){
            if(currNode.val < val){
                if(currNode.right != null){
                    currNode = currNode.right;
                } else {
                    currNode.right = new TreeNode(val);
                    break;
                }
            } else {
                if(currNode.left != null){
                    currNode = currNode.left;
                } else {
                    currNode.left = new TreeNode(val);
                    break;
                }
            }
        }
        return root;
    }
    public TreeNode searchBST(TreeNode root, int val) {

        /*
            RECURSIVE APPROACH:
                - Time Complexity: O(height of tree) [Best case --> O(logN), Worst Case --> O(N)]
                - Space Complexity: O(height of tree) [Recursive call stack]
        */

        /********************* ITERATIVE APPROACH ********************* */

        while(root != null){
            if(root.val == val){
                return root;
            } else if(root.val > val){
                root = root.left;
            } else {
                root = root.right;
            }
        }

        return root;

        /********************* RECURSIVE APPROACH ********************* */

        // if(root == null){
        //     return null;
        // }
        // if(root.val == val){
        //     return root;
        // } else if(val < root.val){
        //     return searchBST(root.left, val);
        // } else {
        //     return searchBST(root.right, val);
        // }
    }
}
