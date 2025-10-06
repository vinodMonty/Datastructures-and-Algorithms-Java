package com.datastructues.sliding_window_two_pointer;

import java.util.HashSet;

public class MediumProblems {

    public int maxScore(int[] cardPoints, int k) {
        /*
            APPROACH 1:
                - Traverse the whole array. Get total of k cards.
                - Then remove one card from left and add from right. Get the Score.
                - Then we get the max of all the scores.


            APPROACH 2:
                - Using Sliding window Approach
                - We will consider the window that we dont take. This will form a contiguous array.
                - We will find the minimum sum
                    - This is because, when we subtract minimum sum from the total, we get the maximum sum.

        */

        /*************************** APPROACH 2 *********************** */

        int totalScore = 0;

        for(int points : cardPoints){
            totalScore += points;
        }

        int windowSize = cardPoints.length - k;
        int currScore = 0;
        int minScore = 0;

        for(int i = 0; i < windowSize; i++){
            currScore += cardPoints[i];
        }

        minScore = currScore;

        for(int i = windowSize; i < cardPoints.length; i++){
            currScore += cardPoints[i] - cardPoints[i - windowSize];
            minScore = Math.min(minScore, currScore);
        }

        return totalScore - minScore;

        /*************************** APPROACH 1 *********************** */
        // int maximumScore = 0;
        // int totalScore = 0;

        // for(int i = 0; i < k; i++){
        //     totalScore += cardPoints[i];
        // }

        // maximumScore = totalScore;

        // for(int i = 0; i < k; i++){
        //     totalScore -= cardPoints[k - 1 - i];
        //     totalScore += cardPoints[cardPoints.length - 1 - i];
        //     maximumScore = Math.max(maximumScore, totalScore);
        // }

        // return maximumScore;

    }

    public int numberOfSubstrings(String s) {


        /*
            BRUTE FORCE SOLUTION:
                - We get the subarrays.
                - Then validate if there is occurence of each of the characters.
                - We use the set. Once the set size == 3, we know that the upcoming subarrays will be true as well
                - So we use s.length() - j
                - Time Complexity: O(N^2)
                - Space Complexity: O(1);

            OPTIMAL SOLUTION:
                - We will use sliding window approach
                - Basically we will find the window when the conditions are met.
                - Then every subsequent subarray will be valid. So we will use the formula s.length() - right;

                - Time Complexity: O(N)
                - Space Complexity: O(1)
        */


        //*********************** OPTIMAL SOLUTION **************************** */

        int totalCount = 0;
        int left = 0;
        int right = 0;
        int[] trackArray = new int[3];
        while(right < s.length()){
            trackArray[s.charAt(right) - 'a']++;
            //Checking for the subarray when all the three characters are available.
            while(trackArray[0] > 0 && trackArray[1] > 0 && trackArray[2] > 0){
                totalCount += s.length() - right;
                trackArray[s.charAt(left) - 'a']--;
                left++;
            }
            right++;
        }

        return totalCount;

        //*********************** BRUTE FORCE SOLUTION ************************ */

        // int totalCount = 0;
        // Set<Character> set = new HashSet<>();

        // for(int i = 0; i < s.length(); i++){
        //     for(int j = i; j < s.length(); j++){
        //         set.add(s.charAt(j));
        //         if(set.size() == 3){
        //             totalCount+= s.length() - j;
        //             break;
        //         }
        //     }
        //     set.clear();
        // }

        // return totalCount;
    }

    public int numberOfSubarraysHelper(int[] nums, int k){

        int totalCount = 0;
        int count = 0;
        int left = 0;
        int right = 0;

        while(right < nums.length){
            if(nums[right] % 2 == 1){
                count++;
            }

            while(count > k){
                if(nums[left] % 2 == 1)
                    count--;
                left++;
            }

            totalCount += right - left + 1;
            right++;
        }

        return totalCount;
    }

    public int numberOfSubarrays(int[] nums, int k) {
        /*
            BRUTE FORCE SOLUTION:
                - We will traverse the subarray.
                - We will track the number of odd numbers in the array.
                - Time Complexity: O(N^2)
                - Space Complexity: O(1)

            OPTIMAL SOLUTION:
                - We will use two pointer - sliding window approach
                - Here we find atmost k - atmost k - 1.
                - Then we get the count with k.
        */

        /******************** OPTIMAL SOLUTION ********************* */

        return numberOfSubarraysHelper(nums, k) - numberOfSubarraysHelper(nums, k - 1);

        /******************** HASHMAP METHOD *********************** */

        // HashMap<Integer,Integer> freqMap = new HashMap<>();
        // int totalCount = 0;
        // int count = 0;
        // freqMap.put(0,1);

        // for(int i = 0; i < nums.length; i++){
        //     count += nums[i] % 2;

        //     // This will get the count - k which indicates the count of subarrays that had exactly k odd numbers
        //     // at that point.
        //     if(freqMap.containsKey(count - k)){
        //         totalCount += freqMap.get(count - k);
        //     }

        //     freqMap.put(count, freqMap.getOrDefault(count, 0) + 1);
        // }

        // return totalCount;


        /******************** BRUTE FORCE SOLUTION ***************** */

        // int totalCount = 0;

        // for(int i = 0; i < nums.length; i++){
        //     int count = 0;
        //     for(int j = i; j < nums.length; j++){
        //         if(nums[j] % 2 == 1){
        //             count++;
        //         }
        //         if(k == count){
        //         totalCount++;
        //         } else if(count > k) {
        //             break;
        //         }
        //     }

        // }

        // return totalCount;
    }


    public int numSubArraysWithSumHelper(int[] nums, int goal){
        int totalCount = 0;
        int left = 0;
        int right = 0;
        int sum = 0;

        if(goal < 0)
            return 0;

        while(right < nums.length){
            sum += nums[right];
            while(sum > goal){
                sum -= nums[left];
                left++;
            }

            totalCount += right - left + 1;
            right++;
        }

        return totalCount;
    }

    public int numSubarraysWithSum(int[] nums, int goal) {

        /*
            BRUTE FORCE APPROACH:
                - Traverse each subarrays and get the Current count.
                - If it equals the goal, then increase the count
                - Time Complexity: O(N^2)
                - Space Complexity: O(1)

            OPTIMAL SOLUTION:
                - We will use sliding window approach
                - But the catch is to find the count for <= goal and subtract with <= goal - 1
                -

        */

        /******************* OPTIMAL SOLUTION ************************* */

        return numSubArraysWithSumHelper(nums, goal) - numSubArraysWithSumHelper(nums,goal - 1);



        /******************* BRUTE FORCE SOLUTION ********************* */

        // int count = 0;

        // for(int i = 0; i < nums.length; i++){
        //     int currCount = 0;
        //     for(int j = i; j < nums.length; j++){
        //         currCount += nums[j];
        //         if(currCount == goal){
        //             count++;
        //         }
        //     }
        // }

        // return count;

    }

    public int characterReplacement(String s, int k) {
        /*
            BRUTE FORCE SOLUTION:
                - We traverse the string.
                - We will basically change the characters which have less frequency.
                - Then we will track the maximul length of the string.
                - We know that in a string, we will try to change the characters that have less frequency.
                - No of Changes = Length of String - maxFreq
                - Time Complexity: O(N^2)
                - Space Complexity: O(26) --> Constant Space

            OPTIMAL SOLUTION:
                - We will use two pointer approach with sliding window.

                Note:
                    - stale maxFreq can temporarily mark an invalid window as “valid.”
                    - Because we always expand right and recalc maxFreq upwards, eventually the frequency “catches up” with reality.

                - TC: O(N)
                - SC: O(26) --> Constant Space.


        */

        /************************* OPTIMAL SOLUTION ******************************** */

        int maxLength = 0;
        int[] freqArray = new int[26];
        int maxFreq = 0;
        int left = 0;
        int right = 0;

        while(right < s.length()){
            freqArray[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, freqArray[s.charAt(right) - 'A']);
            while(right - left + 1 - maxFreq > k){
                freqArray[s.charAt(left) - 'A']--;
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
            right++;
        }

        return maxLength;



        /************************* BRUTE FORCE SOLUTION **************************** */


        // int maxLength = 0;
        // for(int i = 0; i < s.length(); i++){
        //     int[] freqArr = new int[26];
        //     int maxFreq = 0;
        //     for(int j = i; j < s.length(); j++){
        //         freqArr[s.charAt(j) - 'A']++;
        //         maxFreq = Math.max(maxFreq, freqArr[s.charAt(j) - 'A']);
        //         int noOfChanges = j - i + 1 - maxFreq;
        //         if(noOfChanges <= k){
        //             maxLength = Math.max(maxLength, j - i + 1);
        //         } else {
        //             break;
        //         }
        //     }
        // }

        // return maxLength;
    }

    public int longestOnes(int[] nums, int k) {
        int left = 0;
        int right = 0;
        int longest = 0;
        int zeroes_flipped = 0;

        while(right < nums.length){
            if(nums[right] == 0){
                zeroes_flipped++;
            }

            while(zeroes_flipped > k){
                if(nums[left] == 0){
                    zeroes_flipped--;
                }
                left++;
            }
            longest = Math.max(longest, right - left + 1);
            right++;
        }

        return longest;

    }

    public int lengthOfLongestSubstring(String s) {
        /*
            BRUTE FORCE SOLUTION:
                - Have an Hashset to store frequency
                - Track the boundary of the substring using 2 pointers.
                - If unique character then add it to set and get the max.
        */

        int max = 0;
        int left = 0;
        int right = 0;
        HashSet<Character> set = new HashSet<>();

        while(right < s.length()){
            if(set.contains(s.charAt(right))){
                set.remove(s.charAt(left));
                left++;
            } else {
                set.add(s.charAt(right));
                max = Math.max(max, set.size());
                right++;
            }
        }

        return max;
    }
}
