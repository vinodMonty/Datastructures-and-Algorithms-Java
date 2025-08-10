package com.datastructues.BitManipulation;

import java.util.ArrayList;
import java.util.List;

public class InterviewProblems {

    public int singleNumber(int[] nums) {
        //Using XOR Approach:

        /*
            APPROACH:
                - When we XOR with 0, the answer is the same number.
                - When we XOR ^ XOR, the answer is 0.

         */

        int xor = 0;

        for(int i = 0; i < nums.length; i++){
            xor ^= nums[i];
        }

        return xor;

    }

    public int minBitFlips(int start, int goal) {

        /*
              APPROACH:
                - When we xor, we get the bits which are to be flipped.
                - Then we traverse the resultant xor and use AND operation to find if the current
                  bit is 1 or not.
                - If 1, the current bit to be flipped. Thus increasing count
                - Then we return the count
         */

        int xor = start ^ goal;
        int minFlips = 0;

        while(xor != 0){
            if((xor & 1) == 1){
                minFlips++;
            }
            xor = xor >> 1;
        }
        return minFlips;
    }
}
