package com.datastructues.stacks_and_queues;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class MonotonicStacks {

    public int maximum(int start, int end, int[] height){
        int max = 0;
        while(start < end){
            max = Math.max(max, height[start]);
        }
        return max;
    }

    public int trap(int[] height) {
        /*

            BRUTE FORCE SOLUTION:
                - Find the left max and right max from an index
                - min(leftMax, rightMax)
                - Time Complexity: O(N^2)
                - Space Complexity: O(1)

            BETTER SOLUTION:
                - Prefix and suffix array.
                - Store left maximums in the prefix array
                - Store right maximums in the suffix array
                - Then find the water that can be trapped in the terrace.
                    --> min(leftMax, rightMax) - arr[i]

                - Time Complexity: O(3N) --> prefix, suffix array and validation.
                - Space Complexity: O(2N) --> Prefix and suffix array.

            OPTIMAL SOLUTION:
                - In this solution, we will reduce the space complexity.
                - We will use the two pointer approach.
                - We will find the leftmax and right max at every point.
                - Then we find the minimum from the both.
                - Then we subtract the height from the minimum. That will give us the value of rainwater trapped at that point.
                - Time Complexity: O(N)
                - Space Complexity: O(1)
        */

        //********************* OPTIMAL SOLUTION *********************************** */

        int total = 0;
        int leftIndex = 0;
        int rightIndex = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        while(leftIndex < rightIndex){
            leftMax = Math.max(leftMax, height[leftIndex]);
            rightMax = Math.max(rightMax, height[rightIndex]);

            if(leftMax < rightMax){
                total += leftMax - height[leftIndex];
                leftIndex++;
            } else {
                total += rightMax - height[rightIndex];
                rightIndex--;
            }
        }

        return total;

        //******************* BRUTE FORCE SOLUTION ********************** */

        // int total = 0;

        // for(int i = 0; i < height.length; i++){
        //     int leftMax = maximum(0, i, height);
        //     int rightMax = maximum(i, height.length - 1, height);

        //     total = Math.min(leftMax, rightMax) - height[i];
        // }

        // return total;

        //******************* BETTER SOLUTION ********************** */

        // int total = 0;

        // int[] prefixArray = new int[height.length];
        // int[] suffixArray = new int[height.length];

        // prefixArray[0] = height[0];
        // suffixArray[height.length - 1] = height[height.length - 1];

        // for(int i = 1; i < prefixArray.length; i++){
        //     prefixArray[i] = height[i] > prefixArray[i - 1] ? height[i] : prefixArray[i - 1];
        // }

        // for(int j = suffixArray.length - 2; j >= 0; j--){
        //     suffixArray[j] = height[j] > suffixArray[j + 1] ? height[j] : suffixArray[j + 1];
        // }

        // for(int k = 0; k < height.length; k++){
        //     total += Math.min(prefixArray[k], suffixArray[k]) - height[k];
        // }

        // return total;
    }

    public int[] nextGreaterElements(int[] nums) {

        /*
            BRUTE FORCE SOLUTION:
                - Create a nums array of double the size.
                - Then traverse the array and find the next greatest element.
                - Time Complexity: O(N^2)
                - Space Complexity: O(2N)

            OPTIMAL SOLUTION:
                - Using Monotonic Stacks
                - We will iterate the array twice (This is similar to traversing the nums twice)
        */

        Stack<Integer> stack = new Stack<>();
        int[] ans = new int[nums.length];

        //[1,2,3,1,2,3]

        for(int i = 2 * nums.length - 1; i >= 0; i--){
            while(!stack.isEmpty() && stack.peek() <= nums[i % nums.length]){
                stack.pop();
            }

            if(stack.isEmpty()){
                ans[i % nums.length] = -1;
            } else {
                ans[i % nums.length] = stack.peek();
            }

            stack.push(nums[i % nums.length]);
        }

        return ans;


        // int[] ans = new int[nums.length];
        // int[] doublenums = new int[2 * nums.length];

        // System.arraycopy(nums, 0, doublenums, 0, nums.length);
        // System.arraycopy(nums, 0, doublenums, nums.length, nums.length);

        // // doublenums --> [1,2,1,1,2,1]

        // for(int i = 0; i < nums.length; i++){
        //     ans[i] = -1;
        //     for(int j = i + 1; j < doublenums.length; j++){
        //         if(doublenums[j] > nums[i]){
        //             ans[i] = doublenums[j];
        //             break;
        //         }
        //     }
        // }

        // return ans;

    }


    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        /*
            BRUTE FORCE SOLUTION:
                Find the next greatest element by traversing the array.

                Time Complexity: O(M * N)
                Space Complexity: O(N) --> Ans array

            OPTIMIZED SOLUTION:
                - Using Monotonic Stacks
                - Create Next greatest element array
                    - First check if stack is empty or not
                    - If empty
                        - put -1
                        - Add the element in the stacks
                    - If not empty
                        - Compare the top element with the current
                            - If greater
                                - add this to the array. This is the next greatest.
                            - If lesser
                                - pop until we get the next greatest
                                - If stack empty. Add -1
                                - If not empty, add the top to array and add this element to stack.
        */

//******************** OPTIMIZED SOLUTION ********************** */

        Stack<Integer> stack = new Stack<>();
        int[] ans = new int[nums1.length];
        Map<Integer,Integer> nextGreatestElement = new HashMap<>();
        for(int i = nums2.length - 1; i >= 0; i--){
            int currElement = nums2[i];
            if(stack.isEmpty()){
                nextGreatestElement.put(currElement, -1);
                stack.push(currElement);
                continue;
            }
            if(stack.peek() > currElement){
                nextGreatestElement.put(currElement,stack.peek());
            } else {
                while(!stack.isEmpty() && stack.peek() <= currElement){
                    stack.pop();
                }
                if(!stack.isEmpty()){
                    nextGreatestElement.put(currElement,stack.peek());
                } else {
                    nextGreatestElement.put(currElement, -1);
                }
            }
            stack.push(currElement);
        }

        for(int j = 0; j < nums1.length; j++){
            ans[j] = nextGreatestElement.get(nums1[j]);
        }

        return ans;


//******************** BRUTE FORCE SOLUTION ******************** */

        // int[] ans = new int[nums1.length];

        // for(int i = 0; i < nums1.length; i++){
        //     int j = 0;
        //     while(j < nums2.length && nums2[j] != nums1[i]){
        //         j++;
        //     }
        //     int nextGreatest = -1;
        //     while(j < nums2.length){
        //         if(nums2[j] > nums1[i]){
        //             nextGreatest = nums2[j];
        //             break;
        //         }
        //         j++;
        //     }
        //     ans[i] = nextGreatest;
        // }
        // return ans;
    }
}
