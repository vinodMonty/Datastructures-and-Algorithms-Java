package com.datastructues.Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class ArrayProblemsEasy {

    public int largestElementInArray(int[] arr){

        //*********** For Loop Traversal Method********
        /*
        Time Complexity: O(N) => Since traversing the array
        Space Complexity: O(1)
         */

//        int largest = Integer.MIN_VALUE;
//
//        for(int i = 0; i < arr.length; i++){
//            if(arr[i] > largest){
//                largest = arr[i];
//            }
//        }
//
//        return largest;

        //******** Sorting Method **************

        /*
        Time Complexity: O(N*logN) => Sorting
        Space Complexity: O(N)
         */

        Arrays.sort(arr);
        return arr[arr.length - 1];
    }

    public ArrayList<Integer> secondLargestAndSecondSmallest(int[] arr){
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] > largest){
                secondLargest = largest;
                largest = arr[i];
            } else if(arr[i] > secondLargest && arr[i] != largest){
                secondLargest = arr[i];
            }

            if(arr[i] < smallest){
                secondSmallest = smallest;
                smallest = arr[i];
            } else if(arr[i] < secondSmallest && arr[i] != smallest){
                secondSmallest = arr[i];
            }
        }

        ArrayList<Integer> array = new ArrayList<>();
        array.add(secondLargest);
        array.add(secondSmallest);

        return array;
    }

    public boolean ifArraySorted(int[] arr){

        /*
        Time Complexity: O(N)
         */

        boolean ans = false;
        for(int i = 0; i < arr.length - 1; i++){
            if(arr[i] <= arr[i + 1]){
                ans = true;
            } else {
                ans = false;
            }
        }
        return ans;
    }

    public void removeDuplicateInPlace(int[] arr){
        int i = 0;
        for(int j = 0; j < arr.length; j++){
            if(arr[i] != arr[j]){
                i++;
                arr[i] = arr[j];
            }
        }

        System.out.println(i + 1);
    }

    public void leftRotateArrayByOne(int[] arr){
        int temp = arr[0];
        for(int i = 1; i < arr.length; i++){
            arr[i - 1] = arr[i];
        }
        arr[arr.length - 1] = temp;

        for(int i : arr){
            System.out.print(i + " ");
        }
    }

    public void rotateArrayByK(int[] arr){
        /*
        Approach 1: Creating Temp Array => Time Complexity: O(N) Space Complexity O(K)
        Approach 2: Reverse Rotation => Time Complexity: O(N), Space Complexity: O(1)
         */

        int k = 3;

//        leftRotateByK(arr,k);
//        System.out.println("Left Rotation: ");
//        for(int i : arr){
//            System.out.print(i + " ");
//        }
        System.out.println();
        rightRotateByK(arr,k);
        System.out.println("Right Rotation: ");
        for(int i : arr){
            System.out.print(i + " ");
        }
    }

    public void rightRotateByK(int[] arr, int k){
        k = k % arr.length;

        int[] tempArray = new int[k];

        //Copying last k elements in tempArray
        for(int i = arr.length - k; i < arr.length; i++){
            tempArray[i - arr.length + k] = arr[i];
        }
        //Shifting the arr elements towards right by k
        for(int i = arr.length - k - 1; i >= 0; i--){
            arr[i + k] = arr[i];
        }

        //Copying the array from temp to main array
        //Implemented to the above loop
        for(int i = 0; i < tempArray.length; i++){
            arr[i] = tempArray[i];
        }

    }

    public void leftRotateByK(int[] arr, int k){
        //Creating temp Array;

        k = k % arr.length;

        int[] tempArray = new int[k];
        for(int i = 0; i < k; i++){
            tempArray[i] = arr[i];
        }

        for(int i = 0; i < arr.length - k; i++){
            arr[i] = arr[i + k];
        }

        for(int i = arr.length - k; i < arr.length; i++){
            arr[i] = tempArray[i - arr.length +k];
        }

    }

    public void reverse(int[] arr, int i, int j){
        while(i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public void leftRotationByReversalAlgorithm(int[] arr, int k){
        k = k % arr.length;
        reverse(arr, 0, k - 1);
        reverse(arr, k, arr.length - 1);
        reverse(arr,0,arr.length - 1);
        for(int i : arr){
            System.out.print(i + " ");
        }
    }

    public void leftRotationByReversalAlgorithm(int[] arr){
        int k = 2;
        leftRotationByReversalAlgorithm(arr, k);
    }

    public void rightRotationByReversalAlgorithm(int[] arr, int k){
        k = k % arr.length;
        reverse(arr,0,arr.length - k - 1);
        reverse(arr,arr.length - k, arr.length - 1);
        reverse(arr, 0, arr.length - 1);
        for(int i : arr){
            System.out.print(i + " ");
        }
    }

    public void rightRotationByReversalAlgorithm(int[] arr){
        int k = 3;
        rightRotationByReversalAlgorithm(arr,k);
    }

    public void moveAllZerosToTheEnd(int[] arr){

        //The below code doesn't follow order.

        int i = 0;
        int j = arr.length - 1;
        while(i < j){
            if(arr[i] == 0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j--;
            } else {
                i++;
            }
        }

        for(int k : arr){
            System.out.print(k + " ");
        }
    }

    public void moveAllZerosToEndMaintainOrder(int[] nums){
        int j = -1;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 0){
                j = i;
                break;
            }
        }

        if(j == -1)
            return;

        for(int i = j + 1; i < nums.length; i++){
            if(nums[i] != 0){
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
                j++;
            }
        }

        for(int k : nums){
            System.out.print(k + " ");
        }
    }

    public void unionOfTwoSortedArrays(int[] arr1, int[] arr2){
        //{1,2,3,4,5}
        //{2,3,4,4,5}
        //{1,2,3,4,5}

        //Using Maps;

        /*
            SpaceComplexity: O(m + n) //If all elements are unique
            TimeComplexity: O((m+n)log(m+n)) // Insertion in map takes log(n)

         */

        HashMap<Integer, Integer> mapp = new HashMap<>();
        ArrayList<Integer> unionArray = new ArrayList<>();

        for(int i = 0; i < arr1.length; i++){
            mapp.put(arr1[i], mapp.getOrDefault(arr1[i], 0) + 1);
        }

        for(int i = 0; i < arr2.length; i++){
            mapp.put(arr2[i], mapp.getOrDefault(arr2[i], 0) + 1);
        }

        for(int i : mapp.keySet()){
            unionArray.add(i);
        }

        for(int i : unionArray){
            System.out.print(i + " ");
        }
    }

    public void longestSubarrayWithSumk(int[] arr, int k){
        //Brute Force Approach
//        int maxSubArray = 0;
//        for(int i = 0; i < arr.length; i++){
//            int sum = 0;
//            for(int j = i; j < arr.length; j++){
//                sum += arr[j];
//                if(sum == k){
//                    maxSubArray = Math.max(maxSubArray, j - i + 1);
//                }
//            }
//        }

        //Two Pointer Approach
        //Works if array only has positive numbers
        int maxSubArray = 0;
        int sum = arr[0];
        int left = 0;
        int right = 0;

        while(right < arr.length){
            while(left <= right && sum > k){
                sum -= arr[left];
                left++;
            }

            if(sum == k){
                maxSubArray = Math.max(maxSubArray, right - left + 1);
            }

            right++;
            if(right < arr.length){
                sum += arr[right];
            }
        }
        System.out.println(maxSubArray);
    }

    public int subarraySum(int[] nums, int k) {
        /*
            Brute Force Solution:
                - Use nested loops for checking the subarray.
                - Maintain a count
                - Return the count;

                Time Complexity: O(N^2)
                Space Complexity: O(1)

            Optimal Approach:
                - We will use Hashmap and store prefix sum and count
                - The intuition is that when we store the count of prefix,
                  we subtract the sum - k => prefixSum.
                  Eg: If prefixSum count is 2 that means when we remove the prefixSum part
                      from the totalSum, we get the subarray with sum k.
                      Count = 2 means there are 2 subarrays.

                Time Complexity: O(N)
                Space Complexity: O(N)
        */

        //************* OPTIMIZED SOLUTION ********************* */

        HashMap<Integer, Integer> prefixSumMap = new HashMap<>();
        int subArrayCount = 0;
        int arraySum = 0;
        prefixSumMap.put(0,1);

        for(int i = 0; i < nums.length; i++){
            arraySum += nums[i];
            subArrayCount += prefixSumMap.getOrDefault(arraySum - k, 0);
            prefixSumMap.put(arraySum, prefixSumMap.getOrDefault(arraySum, 0) + 1);
        }

        return subArrayCount;

        //*********** BRUTE FORCE SOLUTION ********************* */
        // int subArrayCount = 0;


        // for(int i = 0; i < nums.length; i++){
        //     int sum = 0;
        //     for(int j = i; j < nums.length; j++){
        //         sum += nums[j];
        //         if(sum == k){
        //             subArrayCount++;
        //         }
        //     }
        // }
        // return subArrayCount;
    }
}
