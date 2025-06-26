package com.datastructues.BinarySearch;

public class BinarySearch1DArrays {

    public int findPeakElement(int[] nums) {
        /*
            Binary Search Method
                - If one neighbour of mid is greater, then the peak is expected that side
                - We move to that side.
            - Time Complexity: O(logN)
            - Space Complexity: O(1)
        */

        int start = 0;
        int end = nums.length - 1;

        if(nums.length == 1){
            return 0;
        }

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(mid > 0 && nums[mid - 1] > nums[mid]){
                end = mid - 1;
            } else if(mid < nums.length - 1 && nums[mid + 1] > nums[mid]){
                start = mid + 1;
            } else {
                return mid;
            }
        }

        return -1;
//        ************** BRUTE FORCE SOLUTION ************************
//
//        int peakIndex = -1;
//        int peakElement = Integer.MIN_VALUE;
//
//        if(nums.length == 1){
//            return 0;
//        }
//
//        for(int i = 0; i < nums.length; i++){
//            if(i == 0){
//                if(nums[i] > nums[i + 1] && nums[i] > peakElement){
//                    peakElement = nums[i];
//                    peakIndex = i;
//                }
//            } else if(i == nums.length - 1){
//                if(nums[i] > nums[i - 1] && nums[i] > peakElement){
//                    peakElement = nums[i];
//                    peakIndex = i;
//                }
//            } else {
//                if(nums[i] > nums[i + 1] && nums[i] > nums[i - 1]){
//                    peakElement = nums[i];
//                    peakIndex = i;
//                    break; // Using break since one peak is enough - So returning first peak
//                }
//            }
//        }
//
//        return peakIndex;
    }

    public int rotationCount(int[] nums){
        /*
            Brute Force Approach
                - We could notice that the index of the smallest element represents
                  the no.of rotation
                - We can use this fact and find the rotation count
                - Time Complexity: O(N)

            Optimal Solution: Binary Search
                - Since the array is sorted and rotated, we can use Binary Search

                - Time Complexity: O(logN)
         */

        //******************* OPTIMAL SOLUTION **********************

        int start = 0;
        int end = nums.length - 1;
        int minIndex = -1;
        int min = Integer.MAX_VALUE;
        while(start <= end){
            int mid = start + (end - start) / 2;

            if(nums[start] <= nums[end]){
                if(nums[start] < min){
                    minIndex = start;
                    min = nums[start];
                }
                break;
            } else if(nums[start] <= nums[mid]){
                if(nums[start] < min){
                    min = nums[start];
                    minIndex = start;
                }
                start = mid + 1;
            } else {
                if (nums[mid] < min) {
                    min = nums[mid];
                    minIndex = mid;
                }
                end = mid - 1;
            }
        }

        return minIndex;



        //******************* BRUTE FORCE SOLUTION ******************

//        int minIndex = -1;
//        int min = Integer.MAX_VALUE;
//
//        for(int i = 0; i < nums.length; i++){
//            if(nums[i] < min){
//                min = nums[i];
//                minIndex = i;
//            }
//        }
//
//        return minIndex;
    }

    public int findMin(int[] nums) {
        /*
            Brute Force Approach - Linear Search
                - Traverse the array
                - Find the minimum element
                - Return it
            Time Complexity: O(N)

            Optimal Solution - Binary Search
                - Since the array is sorted, we can use Binary Search
                -
            Time Complexity: O(logN)
        */

        int start = 0;
        int end = nums.length - 1;
        int min = Integer.MAX_VALUE;

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(nums[start] <= nums[end]){
                min = Math.min(min,nums[start]);
                break;
            } else if(nums[start] <= nums[mid]){
                min = Math.min(min,nums[start]);
                start = mid + 1;
            } else {
                min = Math.min(min,nums[mid]);
                end = mid - 1;
            }
        }
        return min;
        //******************* BRUTE FORCE METHOD ******************** */

        // int min = Integer.MAX_VALUE;

        // for(int i = 0; i < nums.length; i++){
        //     if(nums[i] < min){
        //         min = nums[i];
        //     }
        // }

        // return min;
    }

    public int searchRotatedArray(int[] nums, int target) {
        /*
            Brute Force Solution: Linear Search
                - Traverse the Array and find the index
                - Time Complexity: O(N)
                - Space Complexity: O(1)

            Optimized Solution: Binary Search
                - Since the array is sorted, we can use binarySearch
                - But since the array is rotated, we may have problem
                - Steps to follow:
                    - We know that for any point of mid, the array of one side is sorted
                    - First we find which side of array is sorted.
                    - Then we find if the target is present in that sorted array.
                    - We move the pointers according to the presence of target.
                - Time Complexity: O(logN)
                - Space Complexity: O(1)



        */

        /************* BINARY SEARCH APPROACH ********** */

        int start = 0;
        int end = nums.length - 1;

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(nums[mid] == target){
                return mid;
            }

            if(nums[start] <= nums[mid]){
                if(nums[start] <= target && target <= nums[mid]){
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if(target >= nums[mid] && target <= nums[end]){
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }

        return -1;

        /************* BRUTE FORCE APPROACH ************ */

        //     int index = -1;

        //     for(int i = 0; i < nums.length; i++){
        //         if(nums[i] == target){
        //             index = i;
        //             break;
        //         }
        //     }

        //     return index;
    }

    public boolean searchRotatedArrayWithDuplicates(int[] nums, int target) {
        /*
            Brute Force Approach: Linear Search
                - Traverse the Array
                - If the element is present, return true as answer

            Time Complexity: O(N)
            Space Complexity: O(1)

            Optimal Solution: Binary Search
                - We will use binary search for finding the target
                - We will find the sorted part of the array and make our assignments accordingly
                - Here is a catch:
                    - If nums[start] == nums[end] == nums[mid]
                        - Then we cannot find which side is sorted.

            Time Complexity: O(logN)
            Space Complexity: O(1)
        */

        //******************** BINARY SEARCH METHOD ************/

        int start = 0;
        int end = nums.length - 1;

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(nums[mid] == target){
                return true;
            }

            if(nums[start] == nums[mid] && nums[mid] == nums[end]){
                start++;
                end --;
            } else if(nums[start] <= nums[mid]){
                if(nums[start] <= target && target <= nums[mid]){
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if(nums[mid] <= target && target <= nums[end]){
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }

        return false;

        //******************** BRUTE FORCE APPROACH ***********/

        // for(int i = 0; i < nums.length; i++){
        //     if(nums[i] == target){
        //         return true;
        //     }
        // }

        // return false;
    }

    public int countOccurences(int[] nums, int target){
        /*
            Brute Force Approach - Linear Traversal
                - Traverse the array and maintain count
                - Time Complexity: O(N)

            Optimal Solution - Binary Search
                - Use Binary Search to find first and last occurence.
                - total occurence = lastOccurence - firstOccurence + 1;
                - Time Complexity: O(logN)

         */

        //***************** BINARY SEARCH METHOD ********************* /

        int firstOccurence = binarySearchLeft(nums, target);
        int lastOccurence = binarySearchRight(nums, target);
        return lastOccurence - firstOccurence + 1;

        //****************** LINEAR SEARCH METHOD ******************** /
//        int count = 0;
//
//        for(int i = 0; i < nums.length; i++){
//            if(nums[i] == target){
//                count++;
//            }
//        }
//        return count;
    }

    public int[] searchRange(int[] nums, int target) {
        /*
            Brute Force Solution:
                - We can traverse the array and mark the indexes of first and last position of Element.

            Time Complexity: O(N)

            Optimized Solution:
                - We can use Binary search as the array is sorted.

            Time Complexity: O(logN)
        */

        //************* BINARY SEARCH ALGORITHM *********************** */

        int first = binarySearchLeft(nums, target);
        int last = binarySearchRight(nums, target);

        return new int[]{first, last};

        //************* LINEAR SEARCH ALGORITHM *********************** */
        // int[] ans = new int[]{-1, -1};

        // // if(nums.length == 1 && nums[0] == target){
        // //     return new int[]{0,0};
        // // }

        // for(int i = 0; i < nums.length; i++){
        //     if(nums[i] == target){
        //         if(ans[0] == -1){
        //             ans[0] = i;
        //
        //         }
        //          ans[1] = i;
        //     }
        // }

        // return ans;
    }

    public int binarySearchLeft(int[] nums, int target){
        int index = -1;
        int start = 0;
        int end = nums.length - 1;

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(nums[mid] == target){
                index = mid;
                end = mid - 1;
            } else if(nums[mid] < target){
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return index;
    }

    public int binarySearchRight(int[] nums, int target){
        int index = -1;
        int start = 0;
        int end = nums.length - 1;

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(nums[mid] == target){
                index = mid;
                start = mid + 1;
            } else if(nums[mid] < target){
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return index;
    }


    public int[] floorAndCeil(int[] nums, int x){
        /*
            Floor - largest element in the array which is just smaller than target
            Ceil - smallest element int the array which is just greater than target

            Since the array is sorted, we will use Binary Search:

            - If arr[mid] < target
                - We found a ceil
            - If arr[mid] > target
                - We found a floor
            - If arr[mid] == target
                - We found both floor and ceil

            Time Complexity: O(logN)
            Space Complexity: O(1)
         */

        int floor = -1;
        int ceil = -1;

        int start = 0;
        int end = nums.length - 1;

        while(start <= end){
            int mid = start + (end - start) / 2;
            if(nums[mid] == x){
                return new int[]{nums[mid], nums[mid]};
            } else if(nums[mid] < x){
                floor = nums[mid];
                start = mid  + 1;
            } else {
                ceil = nums[mid];
                end = mid - 1;
            }
        }

        return new int[]{floor, ceil};
    }

    public int searchInsert(int[] nums, int target) {
        /*
            Binary Search Method
                - Since the array is sorted, we would use Binary Search Method

                - Since we want the target element index if present / the index of element just less than target.

                - Thus we follow the lower bound algorithm of binary search.

                - We can also return start index with the normal binary search algorithm.

                - Time Complexity: O(logN)


        */

        //*************** BINARY SEARCH METHOD **************/

        // int start = 0;
        // int end = nums.length - 1;

        // int ans = nums.length;

        // while(start <= end){
        //     int mid = start + (end - start)/ 2;

        //     if(nums[mid] >= target){
        //         ans = mid;
        //         end = mid - 1;
        //     } else {
        //         start = mid + 1;
        //     }
        // }

        // return ans;

        int start = 0;
        int end = nums.length - 1;
        while(start <= end){
            int mid = (start + end) / 2;
            if(nums[mid] == target)
                return mid;
            else if(nums[mid] < target)
                start = mid + 1;
            else
                end = mid - 1;
        }
        return start;
    }

    public  int upperBound(int[] nums, int x){
        /*
            Upper Bound:
                - nums[i] > x
                - smallest index where element is just greater than x
                - Return the size of arr if none exist.

                Time Complexity: O(N)
         */

        int start = 0;
        int end = nums.length - 1;
        int ans = nums.length;

        while(start <= end){
            int mid = start + (end - start) / 2;
            if(nums[mid] > x){
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return ans;
    }

    public int lowerBound(int[] nums, int x){
        /*
            Lower Bound:
                - nums[i] >= x
                - smallest index satisfying the above equation is lower bound
                - If none exist, then return the size of the nums array.

            Linear Search Method:
                - Traverse the Array and return the index satisfying the condition
                Time Complexity: O(N)

            Binary Search Method:
                - Time Complexity: O(logN)

         */

        //************ BINARY SEARCH METHOD ********************

        int ans = nums.length;
        int start = 0;
        int end = nums.length - 1;

        while(start <= end){
            int mid = start + (end - start) / 2;
            if(nums[mid] >= x){
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return ans;
        //************ LINEAR SEARCH METHOD ********************
//        for(int i = 0; i < nums.length; i++){
//            if(nums[i] >= x){
//                return i;
//            }
//        }
//        return nums.length;
    }


    public int binarySearch(int[] nums, int target, int start, int end){
        if(start > end){
            return -1;
        }

        int mid = start + (end - start) / 2;

        if(nums[mid] == target){
            return mid;
        } else if(target < nums[mid]){
            return binarySearch(nums, target, start, mid - 1);
        } else {
            return binarySearch(nums, target, mid + 1, end);
        }
    }

    public int search(int[] nums, int target) {
        /*
            BINARY SEARCH
                - Binary Search is only possible in sorted search space
                - We divide the search space into half and search which space has the target.
                  Then we reduce the search space and find the target.

            Iterative Implementation of Binary Search
                - Assign two variables to start and end of sorted Array
                - Find Mid
                - compare arr[mid] with target
                - If not equal, reduce the search space and try again.

                Time Complexity: O(logN)

            Recursive Implementation of Binary Search
                - Create a function. Pass array,target, start and end index
                - Base case Handling
                - Find mid
                - Comparison
                - Based on search space modify the start and end index

                Time Complexity: O(logN)
        */

        //********** ITERATIVE IMPLEMENTATION OF BINARY SEARCH ******************* */

        // int start = 0;
        // int end = nums.length - 1;

        // while(start <= end){
        //     int mid = (start + end) / 2; // start + (end - start) / 2;
        //     if(nums[mid] == target){
        //         return mid;
        //     } else if(target < nums[mid]){
        //         end = mid - 1;
        //     } else {
        //         start = mid + 1;
        //     }
        // }

        // return -1;

        //************* RECURSIVE APPROACH ********************** */

        return binarySearch(nums, target, 0, nums.length - 1);
    }
}
