package com.datastructues.BinarySearch;

public class BinarySearchOnAnswers {

    public boolean validateCapacity(int[] weights, int capacity, int days){
        int sum = 0;
        int count = 1;
        for(int i = 0; i < weights.length; i++){
            if(sum + weights[i] > capacity){
                count++;
                sum = 0;
            }
            sum += weights[i];
        }

        return count <= days;
    }

    public int shipWithinDays(int[] weights, int days) {
        /*

            Brute Force Solution:
                - Traverse the range and find the minimum capacity
                - Time Complexity: O(N * (max -- size));

            Binary Search:
                - Here we can see that the range of answer is from [max --> sum(weights)]
                - We will use this range and use binary search on this.
                - Use the helper function to validate if the capacity satisfies the given condition.
                - Time Complexity: O(weights.length * log([max-->sum].length))
        */

        //***************** BINARY SEARCH SOLUTION ***************** */

        int maxWeight = Integer.MIN_VALUE;
        int totalSum = 0;

        for(int i = 0; i < weights.length; i++){
            maxWeight = Math.max(maxWeight, weights[i]);
            totalSum += weights[i];
        }

        int start = maxWeight;
        int end = totalSum;

        while(start <= end){
            int mid = start + (end - start) / 2;

            boolean isPossible = validateCapacity(weights, mid, days);

            if(isPossible){
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return start;

        //****************** BRUTE FORCE SOLUTION ********************** */

        // int maxValue = Integer.MIN_VALUE;
        // int totalSum = 0;

        // for(int i : weights){
        //     maxValue = Math.max(maxValue, i);
        //     totalSum += i;
        // }

        // for(int i = maxValue; i <= totalSum; i++){
        //     if(validateCapacity(weights, i, days)){
        //         return i;
        //     }
        // }

        // return -1;
    }

    public int getNoBouquets(int[] bloomDay, int currentDay, int k){
        int count = 0;
        int numBouquets = 0;

        for(int i = 0; i < bloomDay.length; i++){
            if(bloomDay[i] <= currentDay){
                count++;
            } else {
                numBouquets += count / k;
                count = 0;
            }
        }
        numBouquets += count / k;

        return numBouquets;
    }


    public int minDays(int[] bloomDay, int m, int k) {
        /*
            BINARY SEARCH METHOD
                - The edge case is if the m * k (which is the no. of flowers) > size of bloomDay, then return -1 as making bouquet is not possible.
                - We know that the search space is [1 -- max(bloomDay)]
                - We will use binary search on this space
                - We will use the mid and find the no.of bouquets possible.
                    - In the helper function, we will maintain count and numbouquets.
                    - We calculate it and return it.
                - If numBouquets == m, return mid
                - Else if numBouquets is < mid, search in the right space
                - Else search the left space
        */

        if((long) m * k > bloomDay.length){
            return -1;
        }

        int maxDay = -1;
        // int minDay = -1;

        for(int i = 0; i < bloomDay.length; i++){
            maxDay = Math.max(bloomDay[i], maxDay);
            // minDay = Math.min(bloomDay[i], minDay);
        }

        int start = 0;
        int end = maxDay;

        while(start <= end){
            int mid = start + (end - start) / 2;
            int numBouquets = getNoBouquets(bloomDay, mid, k);

            if(numBouquets >= m){
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return start;
    }

    public int findTotalSum(int[] nums, int divisor){
        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            sum += (int) Math.ceil((double) nums[i]/ divisor);
        }

        return sum;
    }

    public int smallestDivisor(int[] nums, int threshold) {
        /*
            BRUTE FORCE:
                - Find the max of the array
                - [1 - max] --> Range of our divisors
                - Run a for loop, compute the sum, if it is less than threshold, return the divisor.
                - Time Complexity: O(max(nums) * n);

            OPTIMAL SOLUTION:
                - Since we got time limit exceeded in the last solution, we can use binary search to reduce our search space.
                - Time Complexity: O(n * log(max));

        */

        //********************* OPTIMAL SOLUTION ******************************** */

        int maxElement = Integer.MIN_VALUE;

        for(int i = 0; i < nums.length; i++){
            maxElement = Math.max(maxElement, nums[i]);
        }

        int start = 1;
        int end = maxElement;


        while(start <= end){

            int mid = start + (end - start) / 2;

            int sum = findTotalSum(nums, mid);

            if(sum <= threshold){
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return start;

        //********************* BRUTE FORCE APPROACH **************************** */

        // int maxElement = Integer.MIN_VALUE;

        // for(int i = 0; i < nums.length; i++){
        //     maxElement = Math.max(maxElement, nums[i]);
        // }

        // for(int i = 1; i <= maxElement; i++){
        //     int sum = 0;
        //     for(int j = 0; j < nums.length; j++){
        //         sum += (int) Math.ceil((double) nums[j] / i);
        //     }

        //     if(sum <= threshold){
        //         return i;
        //     }
        // }

        // return -1;
    }


    public boolean isValid(int[] piles, int h, int mid) {
        long totalTime = 0;
        for (int i = 0; i < piles.length; i++) {
            // totalTime += (int) Math.ceil((double) piles[i]/mid);
            totalTime += (piles[i] + mid - 1) / mid;
        }

        if (totalTime <= (long) h) {
            return true;
        }

        return false;
    }

    public int minEatingSpeed(int[] piles, int h) {

        /*
            BRUTE FORCE APPROACH
                - First Find the max of piles
                - [1 - k] -> From this find the min k that will satisfy the condition

                - Time Complexity: O(k * N)
                - Space Complexity: O(1)
        */

        //************** BINARY SEARCH SOLUTION ************ */

        int maxTime = -1;

        for (int i : piles) {
            maxTime = Math.max(i, maxTime);
        }

        int minTime = 1;

        while (minTime <= maxTime) {
            int mid = minTime + (maxTime - minTime) / 2;

            if (isValid(piles, h, mid)) {
                maxTime = mid - 1;
            } else {
                minTime = mid + 1;
            }
        }

        return minTime;

        //************** BRUTE FORCE SOLUTION ************** */


        // int k = Integer.MIN_VALUE;

        // for(int i = 0; i < piles.length; i++){
        //     k = Math.max(piles[i], k);
        // }

        // for(int i = 1; i <= k; i++){
        //     long count = 0;
        //     for(int j = 0; j < piles.length; j++){
        //         count += (long) Math.ceil((double)piles[j]/i);
        //     }

        //     if(count <= h){
        //         return i;
        //     }
        // }

        // return k;

    }

    public int squareRoot(int target) {
        /*
            Brute Force Approach: Linear Search
                - [i] * [i] <= target
                - Time Complexity: O(N)
                - Space Complexity:  O(1)
            Optimal Solution: Binary Search
                - Time Complexity: O(logN)
                - Space Complexity: O(1)
         */


//        Binary Search Method
//        [0,n]
        int start = 0;
        int end = target;
        int ans = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (mid * mid <= target) {
                ans = mid;
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return ans;


//        int ans = -1;
//
//        for(int i = 0; i <=target; i++){
//            if(i * i <= target){
//                ans = i;
//            }
//        }
//
//        return ans;
//    }
    }
}

