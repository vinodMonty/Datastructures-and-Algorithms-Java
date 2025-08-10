package com.datastructues.BitManipulation;

public class Basics{

    public int divide(int dividend, int divisor) {
        /*
            APPROACH:
                - First get the resultant sign
                - Convert the dividend and divisor to positive
                - Then use bit manipulation to convert the quotient to sum of powers of 2.
                - Reduce them and store the powers.
                - Sum of the powers of 2 is the answer.
        */

        if(dividend == Integer.MIN_VALUE && divisor == -1){
            return Integer.MAX_VALUE;
        }

        boolean sign = false;
        if(dividend < 0 && divisor > 0)
            sign = true;
        else if(dividend > 0 && divisor < 0)
            sign = true;

        long absDividend = Math.abs((long)dividend);
        long absDivisor = Math.abs((long)divisor);

        long quotient = 0;

        while(absDividend >= absDivisor){
            long count = 0;
            while(absDividend >= (absDivisor << (count + 1))){
                count++;
            }
            quotient += 1 << count;
            absDividend -= ((absDivisor << count));
        }
        if(sign){
            return (int) (-1 * quotient);
        } else {
            return (int)quotient;
        }
    }

    public int countSetBits(int n){
        int count = 0;

        // It searches for rightmost bit, turns off and increases count.
        // Ideally no. of rightmost bit == count of bits.
        while(n != 0){
            n = n & (n - 1);
            count++;
        }

//        while(n != 0){
//            if((n & 1) == 1){
//                count++;
//            }
//            n = n >> 1;
//        }

        return count;
    }
    public boolean isPowerof2(int n){
        if((n & (n - 1)) == 0){
            return true;
        } else {
            return false;
        }
    }
    public int removeLastSetBitRightMost(int n){
        /*
            - When we do N - 1, the last bit is set to 0 and the bits to the right are set to 1 and bits to the left remain same.
            - We can do AND Operation to remove the last set bit
         */

        n = n & (n - 1);
        return n;
    }
    public int toggleIthBit(int n, int i){
        // To Toggle, we can use XOR

        n = n ^ (1 << i);
        return n;
    }
    public int clearIthBit(int n, int i){
        /*
            - First move the 1 under the bit that should be cleared.
            - Invert all the bits.
            - Use & Operator
         */

        n = n & (~(1 << i));

        return n;
    }

    public int setIthBit(int n, int i){
        n = n | (1 << i);
        return n;
    }

    public boolean isIthBitSet(int n, int i){

        //Using Left Shift Operator
        if((n & (1 << i)) != 0){
            return true;
        } else {
            return false;
        }

        //Using Right Shift Operator
//        if(((n >> i) & 1) != 0){
//            return true;
//        } else {
//            return false;
//        }
    }

    public void swapTwoNumbers(int a, int b){
        /*
            Swapping two numbers using Xor
                --> a = a ^ b;
                --> b = a ^ b --> (a ^ b) ^ b = a;
                --> a = a ^ b --> (a ^ b) ^ a = b;
         */
//        int temp = a;
//        a = b;
//        b = temp;

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println(a);
        System.out.println(b);
        
    }


}



