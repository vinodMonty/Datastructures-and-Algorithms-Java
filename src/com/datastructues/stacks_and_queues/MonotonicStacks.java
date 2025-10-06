package com.datastructues.stacks_and_queues;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class MonotonicStacks {

    public int largestRectangleArea(int[] heights) {

        /*
            SOLUTION:
                - Area = height * width.
                - We know that the height can be the height of current bar and greater. It cannot be lesser. So the height = currElement.
                - We have to find the width.
                    --> We can keep track of leftMinIndex and rightMinIndex of currentElement.
                    --> Then the width = rightMinIndex - leftMinIndex - 1;
                - Time Complexity: O(N)
                - Space Complexity: O(N)
        */

        int largestArea = 0;
        int[] leftMinIndex = new int[heights.length];
        int[] rightMinIndex = new int[heights.length];
        Stack<Integer> stack = new Stack<>();

        for(int i = heights.length - 1; i >= 0; i--){
            while(!stack.isEmpty() && heights[stack.peek()] >= heights[i])
                stack.pop();

            rightMinIndex[i] = stack.isEmpty() ? heights.length : stack.peek();

            stack.push(i);
        }

        stack.clear();

        for(int i = 0; i < heights.length; i++){
            while(!stack.isEmpty() && heights[stack.peek()] > heights[i])
                stack.pop();

            leftMinIndex[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        for(int i = 0; i < heights.length; i++){
            int currArea = heights[i] * (rightMinIndex[i] - leftMinIndex[i] - 1);
            largestArea = Math.max(largestArea, currArea);
        }

        return largestArea;
    }

    public String removeKdigits(String num, int k) {
        /*
            SOLUTION:
                - We will use stacks and store the least numbers. This will help in forming the least number
                - We have to take care of the edge cases:
                    - If k elements are not removed (stack is monotonically increasing, then elements wont be popped).
                        --> In that case remove the last k elements.
                    - If k == num.length
                        --> return "0" since all elements will be removed.
                    - Remove 0 from the front of the formed string.
        */

        Stack<Character> stack = new Stack<>();

        for(int i = 0; i < num.length(); i++){
            while(!stack.isEmpty() && k > 0 && stack.peek() - '0' > num.charAt(i) - '0'){
                stack.pop();
                k--;
            }
            stack.push(num.charAt(i));
        }

        while(k > 0){
            stack.pop();
            k--;
        }

        if(stack.isEmpty()){
            return "0";
        }

        StringBuilder str = new StringBuilder();

        while(!stack.isEmpty()){
            str.append(stack.peek());
            stack.pop();
        }

        while(str.length() > 1 && str.charAt(str.length() - 1) == '0'){
            str.deleteCharAt(str.length() - 1);
        }

        return str.reverse().toString();
    }

    public long subArrayRanges(int[] nums) {
        /*
            BRUTE FORCE METHOD:
                - Find the max and min for each subarrays
                - Then subtract it and get the sum of subarray ranges.
                - Time Complexity: O(N^2)
                - Space Complexity: O(1)

            OPTIMAL SOLUTION:
                - Find the sum of max and sum of subarray mins.
                - The final answer will be sum of max - sum of min.
                - Time Complexity: O(N)
                - Space Complexity: O(N)
        */

//        ********************* OPTIMAL METHOD **************************

        long total = 0;
        int[] prevMinIndex = new int[nums.length];
        int[] nextMinIndex = new int[nums.length];
        int[] prevMaxIndex = new int[nums.length];
        int[] nextMaxIndex = new int[nums.length];
        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i < nums.length; i++){
            while(!stack.isEmpty() && nums[stack.peek()] > nums[i]){
                stack.pop();
            }
            prevMinIndex[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear();

        for(int i = nums.length - 1; i >= 0; i--){
            while(!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            nextMinIndex[i] = stack.isEmpty() ? nums.length : stack.peek();
            stack.push(i);
        }

        stack.clear();

        for(int i = 0; i < nums.length; i++){
            while(!stack.isEmpty() && nums[stack.peek()] <= nums[i]){
                stack.pop();
            }

            prevMaxIndex[i] = stack.isEmpty() ? -1 : stack.peek();

            stack.push(i);
        }

        stack.clear();

        for(int i = nums.length - 1; i >= 0; i--){
            while(!stack.isEmpty() && nums[stack.peek()] < nums[i]){
                stack.pop();
            }

            nextMaxIndex[i] = stack.isEmpty() ? nums.length : stack.peek();
            stack.push(i);
        }

        long maximum = 0;
        long minimum = 0;

        for(int i = 0; i < nums.length; i++){
            int leftMinRange = i - prevMinIndex[i];
            int rightMinRange = nextMinIndex[i] - i;
            int leftMaxRange = i - prevMaxIndex[i];
            int rightMaxRange = nextMaxIndex[i] - i;

            minimum += (long)nums[i] * leftMinRange * rightMinRange;
            maximum += (long)nums[i] * leftMaxRange * rightMaxRange;
        }

        return maximum - minimum;


//        ****************** BRUTE FORCE METHOD ***********************
//        long total = 0;
//        for(int i= 0; i < nums.length; i++){
//            int max = nums[i];
//            int min = nums[i];
//            for(int j = i; j < nums.length; j++){
//                max = Math.max(max, nums[j]);
//                min = Math.min(min, nums[j]);
//                total += (max - min);
//            }
//        }
//
//        return total;
    }

    public int sumSubarrayMins(int[] arr) {
        /*
            BRUTE FORCE METHOD:
                - At every range of subarrays, we find the minimum and add it.
                - Time Complexity: O(N^2)
                - Space Complexity: O(1)

            OPTIMAL SOLUTION:
                - We will find the left min index and right min index separately for each element.
                - We will keep track of indexes through monotonic stacks.
        */

        /********************* OPTIMAL SOLUTION ************************************* */

        int[] leftMinIndex = new int[arr.length];
        int[] rightMinIndex = new int[arr.length];
        Stack<Integer> stack = new Stack<>();


        for(int i = 0; i < arr.length; i++){
            while(!stack.isEmpty() && arr[stack.peek()] >= arr[i]){
                stack.pop();
            }

            leftMinIndex[i] = stack.isEmpty() ? -1 : stack.peek();

            stack.push(i);
        }
        stack.clear();

        for(int i = arr.length - 1; i >= 0; i--){
            while(!stack.isEmpty() && arr[stack.peek()] > arr[i]){
                stack.pop();
            }

            rightMinIndex[i] = stack.isEmpty() ? arr.length : stack.peek();

            stack.push(i);
        }

        long total = 0;

        for (int i = 0; i < arr.length; i++) {
            long leftLength = i - leftMinIndex[i];
            long rightLength = rightMinIndex[i] - i;
            total = (total + (long) arr[i] * leftLength * rightLength) % 1000000007;
        }

        return (int)total;





        /********************* BRUTE FORCE METHOD *********************************** */

        // int total = 0;

        // for(int i = 0; i < arr.length; i++){
        //     int min = arr[i];
        //     for(int j = i; j < arr.length; j++){
        //         min = Math.min(min, arr[j]);
        //         total = (total + min) % 1000000007 ;
        //     }
        // }

        // return total;
    }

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
