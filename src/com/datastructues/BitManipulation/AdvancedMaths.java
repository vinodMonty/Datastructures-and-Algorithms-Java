package com.datastructues.BitManipulation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AdvancedMaths {


    public int xorForRange(int l, int r){
        /*
            APPROACH:
                - Find xor from [1,r] and [1,l]

                - Answer is [1,l] ^ [1,r]
         */

        return xorForRange(r) ^ xorForRange(l);
    }

    public int xorForRange(int n){
        /*

           - BRUTE FORCE:

                - Run a for loop from 1 to n
                - Do ans ^= xor
                - Return ans

                - TC: O(N)
                - SC: O(1)

           ***************** PATTERN ***************

                    N % 4 == 0 ===> N
                    N % 4 == 1 ===> 1
                    N % 4 == 2 ===> N + 1
                    N % 4 == 3 ===> 0

           Time Complexity: O(1)
           Space Complexity: O(1)

         */

        if(n % 4 == 0){
            return n;
        } else if(n % 4 == 1){
            return 1;
        } else if(n % 4 == 2){
            return n + 1;
        } else {
            return 0;
        }
    }


    public int countPrimes(int n) {
        /*
            APPROACH (Sieve of Eratosthenes):
                - For a range, consider all to be prime.
                - Then mark the non-prime numbers
                - Count the no of primes.

                - Time Complexity: O(n * log(log n))
                - Space Complexity: O(n)
        */

        if(n <= 2){
            return 0;
        }

        boolean[] isPrime = new boolean[n];
        Arrays.fill(isPrime, true);

        isPrime[0] = false;
        isPrime[1] = false;

        for(int i = 2; i * i < n; i++){
            if(isPrime[i]){
                for(int j = i * i; j < n; j+=i){
                    isPrime[j] = false;
                }
            }
        }

        int count = 0;

        for(int i = 0; i < isPrime.length; i++){
            if(isPrime[i]){
                count++;
            }
        }

        return count;
    }

    public void generateSubsetsBitManipulation(List<List<Integer>> ansList, int outerRange, int[] nums){
        for(int i = 0; i <= outerRange; i++){
            List<Integer> tempList = new ArrayList<>();

            for(int j = 0; j < nums.length; j++){
                if((i & (1 << j)) != 0){
                    tempList.add(nums[j]);
                }
            }
            ansList.add(tempList);
        }
    }

    public List<List<Integer>> subsets(int[] nums) {
        /*
            APPROACH:
                - We use the helper function.
                - Here we make 2 choices
                    --> Adding current element
                    --> Excluding current element
                - Time Complexity: O(2^N * N)
                - Space Complexity: O(2^N * N)

            BIT MANIPULATION APPROACH:
                - We can have 2 ^ N subsets.
                - We will convert the number range [0 - (2^n - 1)] to Binary.
                - If the bit for a particular number is 1 ---> We have to add the number in list
                - If the bit for a particular number is 0 ---> Dont add it.

                Return the main List after adding all the obtained lists.

                - Time Complexity: O(2 ^ N) * O(N)
                - Space Complexity: O(2 ^ N) * O(N)
        */



        // List<List<Integer>> ansList = new ArrayList<>();
        // List<Integer> tempList = new ArrayList<>();

        // subsetsHelper(0, ansList, tempList, nums);

        // return ansList;

        // ------------------- BIT MANIPULATION APPROACH --------------------

        List<List<Integer>> ansList = new ArrayList<>();
        generateSubsetsBitManipulation(ansList, (1 << (nums.length)) - 1, nums);
        return ansList;
    }
}
