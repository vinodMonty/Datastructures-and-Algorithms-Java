package com.datastructues.Arrays;

import java.util.*;

public class ArrayProblemsMedium {

    public void twoSum(int[] arr, int target){

        /*
            Brute Force Approach:
                - Using 2 For Loops:
                    Complexity: O(N^2)
            Using HashMaps:
                - Time Complexity: O(N)
                - Space Complexity: O(N)
            Two Pointer Approach:


         */

        int[] ansArr = new int[]{-1,-1};

//        outerloop:
//        for(int i = 0; i < arr.length; i++){
//            for(int j = i + 1; j < arr.length; j++){
//                if(arr[i] + arr[j] == target){
//                    ansArr[0] = i;
//                    ansArr[1] = j;
//                    break outerloop;
//                }
//            }
//        }

//        HashMap<Integer, Integer> mapp = new HashMap<>();
//
//        for(int i = 0; i < arr.length; i++){
//            if(mapp.containsKey(target - arr[i])){
//                ansArr[0] = i;
//                ansArr[1] = mapp.get(target - arr[i]);
//                break;
//            }
//
//            mapp.put(arr[i], i);
//        }

        //Two Pointer Approach
        //Method when u dont want correct index;

        int left = 0; int right = arr.length - 1;
        Arrays.sort(arr);
        while(left < right){
            if(arr[left] + arr[right] > target){
                right--;
            }
            if(arr[left] + arr[right] < target){
                left++;
            }

            if(arr[left] + arr[right] == target){
                System.out.println(true);
                break;

            }
        }


        for(int i : ansArr){
            System.out.print(i + " ");
        }

    }

    public void sortArray012(int[] arr) {

        //Dutch National Flag Algorithm:
        // - Values from 0 to low - 1 => 0
        // - Values from low to mid - 1 => 1
        // - Values from high+1 to n - 1 => 2

        int low = 0;
        int mid = 0;

        int high = arr.length - 1;

        while(mid <= high){
            if(arr[mid] == 0){
                int temp = arr[mid];
                arr[mid] = arr[low];
                arr[low] = temp;
                low++;
                mid++;
            } else if(arr[mid] == 1){
                mid++;
            } else {
                int temp = arr[high];
                arr[high] = arr[mid];
                arr[mid] = temp;
                high--;
            }
        }



        //Brute Force Approach
        //Time Complexity: O(N)

        // int count1 = 0;
        // int count2 = 0;
        // int count3 = 0;

        // for(int i = 0; i < nums.length; i++){
        //     if(nums[i] == 0){
        //         count1++;
        //     } else if(nums[i] == 1){
        //         count2++;
        //     } else {
        //         count3++;
        //     }
        // }

        // for(int i = 0; i < count1; i++){
        //     nums[i] = 0;
        // }

        // for(int i = count1; i < count1 + count2; i++){
        //     nums[i] = 1;
        // }

        // for(int i = count1 + count2; i < nums.length; i++){
        //     nums[i] = 2;
        // }

    }

    public void majorityElement(int[] nums) {

        /*
            Using Boyer Moore Majority Vote Algoritm:
                Time Complexity: O(N)
                Space Complexity: O(1)
        */

        int majority = 0;
        int count = 0;

        for(int i = 0; i < nums.length; i++){
            if(count == 0){
                majority = nums[i];
            }

            if(nums[i] == majority){
                count++;
            } else {
                count--;
            }
        }

        System.out.println(majority);


        /*
            Brute Force Approach
                Time Complexity: O(N^2)
                Space Complexity: O(1)
        */

        // int limit = nums.length / 2;

        // for(int i = 0; i < nums.length; i++){
        //     int count = 0;
        //     for(int j = 0; j < nums.length; j++){
        //         if(nums[j] == nums[i])
        //             count++;
        //     }
        //     if(count > limit)
        //         return nums[i];
        // }
        //This will never reach here as there is always a majority element.
        // return -1;
    }

    public void maxSubArrayKadaneAlgorithm(int[] nums) {
        /*
            Brute Force Approach:
                Using Three Nested Loops for each subarray and finding sum.
                Time Complexity: O(N^3)

            Better Approach 1:
                Using 2 Nested Loop:
                Time Complexity: O(N^2)

            Kadane Algorithm:

                Using a single for loop
                Time Complexity: O(N)

                    - Add consecutive elements to sum

                    - If sum is negative, make it 0;

                    - Check if it is greater than maxSubArraySum

        */

        int maxSubArraySum = Integer.MIN_VALUE;
        int sum = 0;
        // int start = 0;
        // int ansStart = 0, ansEnd = 0;
        for(int i = 0; i < nums.length; i++){

            // if(sum == 0){
            //     start = i;
            // }

            sum += nums[i];

            if(sum < 0){
                sum = 0;
            }

            if(sum > maxSubArraySum){
                maxSubArraySum = sum;
                //ansStart = start;
                //ansEnd = i;
            }

        }



        // for(int i = 0; i < nums.length; i++){
        //     int sum = 0;
        //     for(int j = i; j < nums.length; j++){
        //         sum += nums[j];
        //         maxSubArraySum = Math.max(maxSubArraySum,sum);
        //     }

        // }

        // int maxSubArraySum = Integer.MIN_VALUE;

        // for(int i = 0; i < nums.length; i++){
        //     for(int j = i; j < nums.length; j++){
        //         int sum = 0;
        //         for(int k = i; k <= j; k++){
        //             sum += nums[k];
        //         }
        //         maxSubArraySum = Math.max(maxSubArraySum, sum);
        //     }
        // }

        System.out.println(maxSubArraySum);
    }

    public void maxProfit_BuySellStock(int[] prices) {
        /*
            Brute Force Approach:
                Using nested loop to find maximum profit and store it in a variable

                Time Complexity: O(N^2)
                Space Complexity: O(1)

            Using Single Traversal:

                - Initialize MinPrice to Integer.MAX_VALUE (High Value)
                - If current element < minPrice, update it
                - Then subtract minPrice from current element.
                - Compare the profit and maxProfit
                - If greater, maxProfit = profit;

            Time Complexity: O(N)
            Space Complexity: O(1)
        */

        int maxProfit = 0;

        int minPrice = Integer.MAX_VALUE;

        for(int i = 0; i < prices.length; i++){
            if(prices[i] < minPrice){
                minPrice = prices[i];
            }

            int profit = prices[i] - minPrice;

            if(profit > maxProfit){
                maxProfit = profit;
            }
        }

        // for(int i = 0; i < prices.length; i++){
        //     for(int j = i + 1; j < prices.length; j++){
        //         int profit = 0;
        //         if(prices[j] > prices[i]){
        //             profit = prices[j] - prices[i];
        //         }
        //         maxProfit = Math.max(maxProfit,profit);
        //     }
        // }

        System.out.println(maxProfit);
    }

    public void swap(int[] nums, int first, int second){
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }

    public void reverse(int[] nums, int first, int second){
        while(first < second){
            swap(nums,first, second);
            first++;
            second--;
        }
    }

    public void nextPermutation(int[] nums) {
        /*
            - Find the break point (arr[i] < arr[i + 1]).
            - Then Find the next greatest element after arr[breakpoint] from the right side of arr.
            - Swap with it.
            - Reverse the right part of the array.

            Time Complexity: O(3N) => O(N)
            Space Complexity: O(1)
         */

        int breakPoint = -1;
        // int justLargest = -1;
        for(int i = nums.length - 2; i >= 0; i--){
            if(nums[i] < nums[i + 1]){
                breakPoint = i;
                break;
            }
        }

        if(breakPoint == -1){
            reverse(nums, 0, nums.length - 1);
        } else {
            for(int i = nums.length - 1; i >= breakPoint; i--){
                if(nums[i] > nums[breakPoint]){
                    swap(nums,i,breakPoint);
                    break;
                }
            }
            reverse(nums,breakPoint+1, nums.length - 1);
        }

    }

    public ArrayList<Integer> leaders(int[] nums) {

        /*
            Brute Force Solution:
                - Use Nested For loops to traverse the array.
                - If No greater element found, then that is the leader.
                - Add that to the ArrayList and return it.

                Time Complexity: O(N^2)
                Space Complexity: O(1)

            Optimized Solution:
                - Traverse from Backward.
                - Create a Max Variable and Assign it to last element.
                - If element > Max, then it is a leader.
                - Add that element to arraylist and assign it to max.
         */

        ArrayList<Integer> ansArray = new ArrayList<>();

//        for(int i = 0; i < nums.length; i++){
//            // int currentLeader = nums[i];
//            boolean flag = true;
//            for(int j = i; j < nums.length; j++){
//                if(nums[j] > nums[i]){
//                    flag = false;
//                    break;
//                }
//            }
//
//            if(flag){
//                ansArray.add(nums[i]);
//            }
//        }
        int max = Integer.MIN_VALUE;
        for(int i = nums.length - 1; i >= 0; i--){
            if(nums[i] > max){
                max = nums[i];
                ansArray.add(nums[i]);
            }
        }

        Collections.sort(ansArray, Collections.reverseOrder());

        return ansArray;
    }

    public boolean linearSearch(int[] nums, int num){
        boolean ans = false;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == num){
                ans = true;
                break;
            }
        }

        return ans;
    }

    public int longestConsecutive(int[] nums) {
        /*
            Brute Force Approach (Using Linear Search):

                - Pick a number and search its consecutive number.

                Time Complexity: O(N^2)
                Space Complexity: O(1)

            Better Approach (Using Sorting):

                - Sort the Array
                - Get the length of the sequence

                Time Complexity: O(NlogN)
                Space Complexity: O(1)

            Optimal Approach (Using Set):

                - Put all the array elements in set
                - We will find the starting numbers (number - 1 doesnt exist)
                - Then for those numbers, we will find the length of consecutive numbers.
                - Store it in count and set to longest using Math.max()
                - Store it in longest and return.
        */

        //************** OPTIMAL APPROACH ***********************

        if(nums.length == 0){
            return 0;
        }

        int longest = 1;
        Set<Integer> set = new HashSet<>();

        for(int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }

        for(int it : set){
            if(!set.contains(it - 1)){
                int count = 1;
                int x = it;
                while(set.contains(x + 1)){
                    x++;
                    count++;
                }

                longest = Math.max(longest,count);
            }
        }

        return longest;


        //************** BETTER APPROACH **************

        // Arrays.sort(nums);
        // int longest = 1;
        // int lastSmallest = Integer.MIN_VALUE;
        // int count = 0;
        // for(int i = 0; i < nums.length; i++){
        //     if(nums[i] - 1 == lastSmallest){
        //         count++;
        //         lastSmallest = nums[i];
        //     } else if(nums[i] != lastSmallest){
        //         count = 1;
        //         lastSmallest = nums[i];
        //     }
        //     longest = Math.max(longest, count);
        // }

        // return count;




        // ************** BRUTE FORCE******************
        // int longest = 1;

        // for(int i = 0; i < nums.length; i++){
        //     int x = nums[i];
        //     int count = 1;
        //     while(linearSearch(nums,x+1) == true){
        //         x += 1;
        //         count += 1;
        //     }

        //     longest = Math.max(longest, count);
        // }

        // return longest;
    }

    public void markRows(int[][] matrix, int row){
        for(int i = 0; i < matrix[0].length; i++){
            if(matrix[row][i] != 0){
                matrix[row][i] = -1;
            }
        }
    }

    public void markCols(int[][] matrix, int col){
        for(int i = 0; i < matrix.length; i++){
            if(matrix[i][col] != 0){
                matrix[i][col] = -1;
            }
        }
    }

    public void setZeroes(int[][] matrix) {
        /*
            Brute Force:
                - Traverse and Find where zero occurs.
                - Then mark all the elements with -1 where element != 0
                - Once done, Again find the elements that are equal to -1 and replace them
                  with 0
                - If matrix has -ve elements then it will cause problem.

                Complexity Analysis:

                Time Complexity: O(M * N); (O(M * N) * O(N + M)) + O(M * N)
                Space Complexity: O(1);

            Better Approach:

                - Instead of Marking the elements as -1, we will mark the rows and cols
                  in a separate array.
                - Then we will use that to mark the matrix.

                Time Complexity: O(M * N) + O(M * N) => O(M * N)
                Space Complexity: O(M) + O(N)

            Optimal Approach:

                -  Make use of the First row and First Column for marking the rows and cols
                   instead of using a separate array for rows and cols.

                Time Complexity:
                Space Complexity:

        */

        //*************** OPTIMAL SOLUTION ************************* */

        // First we are marking the rows and cols to zero

        boolean firstRow = false;
        boolean firstCol = false;

        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[0].length; j++){
                if(matrix[i][j] == 0){
                    if(i == 0) firstRow = true;
                    if(j == 0) firstCol = true;
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        //Checking the first row and col, if there is zero in particular row/col, then change
        // it to zero.
        for(int i = 1; i < matrix.length; i++){
            for(int j = 1; j < matrix[0].length; j++){
                if(matrix[0][j] == 0 || matrix[i][0] == 0){
                    matrix[i][j] = 0;
                }
            }
        }

        //traverse the first row and col.
        if(firstRow){
            for(int j = 0; j < matrix[0].length; j++){
                matrix[0][j] = 0;
            }
        }

        if(firstCol){
            for(int i = 0; i < matrix.length; i++){
                matrix[i][0] = 0;
            }
        }


        //*************** BETTER SOLUTION ************************** */

        //     int[] row = new int[matrix.length];
        //     int[] col = new int[matrix[0].length];

        // for(int i = 0; i < matrix.length; i++){
        //     for(int j = 0; j < matrix[0].length; j++){
        //         if(matrix[i][j] == 0){
        //             row[i] = 1;
        //             col[j] = 1;
        //         }
        //     }
        // }

        // for(int i = 0; i < matrix.length; i++){
        //     for(int j = 0; j < matrix[0].length; j++){
        //         if(row[i] == 1 || col[j] == 1){
        //             matrix[i][j] = 0;
        //         }
        //     }
        // }

        //*************** BRUTE FORCE APPROACH ********************* */
        //     for(int i = 0; i < matrix.length; i++){
        //         for(int j = 0; j < matrix[0].length; j++){
        //             if(matrix[i][j] == 0){
        //                 markRows(matrix, i);
        //                 markCols(matrix,j);
        //             }
        //         }
        //     }

        //     for(int i = 0; i < matrix.length; i++){
        //         for(int j = 0; j < matrix[0].length; j++){
        //             if(matrix[i][j] == -1){
        //                 matrix[i][j] = 0;
        //             }
        //         }
        //     }
    }
}
