package com.datastructues.Arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ArrayProblemsHard {

    public int subarraysWithXorK(int[] arr, int k){
        /*
            Brute Force Approach
                - Use nested for loop and traverse the array.
                - xor = 0 => Any number when Xor'd with 0 gives the same number
                - Find Xor for all the subarrays
                - Get the count

                Time Complexity: O(N^2)
                Space Complexity: O(1)

            Optimized Approach
                - We use hashmap to store the prefix XOR
                - x = xor ^ k
                    - Mathematical Proof:
                        xor = x ^ k
                        xor both sides by k to find x
                        xor ^ k = x
                        Hence proved.
                - Add the count if x is present.
                - Add the xor values to mapp.

                Time Complexity: O(N)
                Space Complexity: O(N)
         */

        int count = 0;
        HashMap<Integer, Integer> mapp = new HashMap<>();
        mapp.put(0,1);
        int xor = 0;

        for(int i = 0; i < arr.length; i++){
            xor ^= arr[i];
            int x = xor ^ k;
            if(mapp.containsKey(x)){
                count += mapp.get(k);
            }
            mapp.put(xor, mapp.getOrDefault(xor, 0) + 1);
        }

        return count;

//        int count = 0;
//
//        for(int i = 0; i < arr.length; i++){
//            int xor = 0;
//            for(int j = i; j < arr.length; j++){
//                xor ^= arr[j];
//                if(xor == k){
//                    count++;
//                }
//            }
//        }
//
//        return count;
    }


    public List<List<Integer>> generate_PascalTriangle(int numRows) {
        /*
            Brute Force Solution:
                - ith element = ith element in prevRow - (i - 1) element in prevRow

                Time Complexity: O(N^2)
                Space Complexity: O(N^2)
        */

        List<List<Integer>> resultList = new ArrayList<>();
        if(numRows == 0)
            return resultList;
        List<Integer> prevRow = new ArrayList<>();
        prevRow.add(1);
        resultList.add(prevRow);

        for(int i = 2; i <= numRows; i++){
            List<Integer> curr = new ArrayList<>();
            curr.add(1);
            for(int j = 1; j < prevRow.size(); j++){
                curr.add(prevRow.get(j) + prevRow.get(j - 1));
            }
            curr.add(1);
            resultList.add(curr);
            prevRow = curr;
        }

        return resultList;
    }

    public List<Integer> majorityElement2(int[] nums) {
        /*
            Brute Force:
                - Store the frequencies in a HashMap
                - Find n/3
                - Get the keys that have frequencies > n/3

                Time Complexity: O(N)
                Space Complexity: O(N)

            Optimized Solution:
                - Use Boyer Moore Voting Algorithm
                - After finding potential candidates, confirm the count by traversing again
                - Then return the count in the list

                Time Complexity: O(N) + O(N) => O(N)
                Space Complexity: O(1)
        */

        //************** OPTIMIZED SOLUTION ****************** */

        List<Integer> resultList = new ArrayList<>();
        int count1 = 0;
        int count2 = 0;
        int majority1 = Integer.MIN_VALUE;
        int majority2 = Integer.MIN_VALUE;
        int limit = nums.length / 3;

        for(int i = 0; i < nums.length; i++){
            //If counts are 0, we are setting the majority
            if(count1 == 0 && majority2 != nums[i]){
                majority1 = nums[i];
            } else if(count2 == 0 && majority1 != nums[i]){
                majority2 = nums[i];
            }

            if(nums[i] == majority1){
                count1++;
            } else if(nums[i] == majority2){
                count2++;
            } else {
                count1--;
                count2--;
            }
        }

        //Validating the candidates

        count1 = 0;
        count2 = 0;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] == majority1)
                count1++;
            else if(nums[i] == majority2)
                count2++;
        }

        if(count1 > limit)
            resultList.add(majority1);
        if(count2 > limit)
            resultList.add(majority2);

        return resultList;


        //************** BRUTE FORCE APPROACH *************** */

        // List<Integer> resultList = new ArrayList<>();
        // HashMap<Integer,Integer> frequencyMap = new HashMap<>();
        // int limit = nums.length / 3;

        // for(int i = 0; i < nums.length; i++){
        //     frequencyMap.put(nums[i], frequencyMap.getOrDefault(nums[i],0) + 1);
        // }


        // for(Map.Entry<Integer,Integer> it : frequencyMap.entrySet()){
        //     if(it.getValue() > limit){
        //         resultList.add(it.getKey());
        //     }
        // }

        // // frequencyMap.forEach((key,value) -> {
        // //     if(value > limit){
        // //         resultList.add(key);
        // //     }
        // // });

        // return resultList;
    }
}
