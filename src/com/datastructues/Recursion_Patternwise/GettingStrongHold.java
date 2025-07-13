package com.datastructues.Recursion_Patternwise;

public class GettingStrongHold {

    public double power(double x, long nn){
        if(nn == 0){
            return 1.0;
        }
        double half = power(x,nn/2);

        if(nn%2 == 0){
            return half * half;
        } else {
            return half * half * x;
        }
    }

    public double myPow(double x, int n) {
        /*
            BRUTE FORCE SOLUTION:
                - Loop through the values of n and multiply the x with itself
                - Time Complexity: O(N)
                - Space Complexity: O(1)

            OPTIMAL APPROACH:
                - We can find if the value of n is odd or even. Based on that we can reduce the power.
                    - If even power, then multiply x with x and reduce the power by half.
                    - If odd power, multiply x with ans and reduce power by 1.
                    - Accoding to power formula (a^m)^n = a^(m*n)
                -  Time Complexity: O(logN)
                -  Space Complexity: O(1)

           RECURSIVE SOLUTION:
                - Time Complexity: O(logN)
                - Space Complexity: O(logN) --> Recursive call stack

        */

//****************************** RECURSIVE SOLUTION **************

        long nn = n;
        if(n < 0){
            x = 1 / x;
            nn = -n;
        }

        return power(x,nn);

//************************ OPTIMAL SOLUTION ********************** */

//        double ans = 1.0;
//        long nn = n;
//        boolean isNegativePower = false;
//        if(nn < 0){
//            isNegativePower = true;
//            nn = nn * -1;
//        }
//
//        while(nn > 0){
//            if(nn % 2 == 1){
//                ans = ans * x;
//                nn = nn - 1;
//            } else {
//                x = x * x;
//                nn = nn / 2;
//            }
//        }
//
//        if(isNegativePower){
//            return (double) 1 / ans;
//        }
//
//        return ans;

//************************ BRUTE FORCE SOLUTION ********************** */

        // double ans = 1.0;
        // boolean isNegativePower = false;
        // if(n < 0){
        //     isNegativePower = true;
        //     n = n * -1;
        // }

        // for(int i = 1; i <= n; i++){
        //     ans = ans * x;
        // }

        // if(isNegativePower){
        //     return (double) 1 / ans;
        // }

        // return ans;
    }



    public int myAtoiHelper(String s, long result, int sign, int i){
        if(i >= s.length() || !Character.isDigit(s.charAt(i))){
            return (int) result * sign;
        }
        result = result * 10 + s.charAt(i) - '0';

        if(result * sign >= Integer.MAX_VALUE)
            return Integer.MAX_VALUE;
        if(result * sign <= Integer.MIN_VALUE)
            return Integer.MIN_VALUE;

        return myAtoiHelper(s,result,sign,i + 1);
    }

    public int myAtoi(String s){
        /*
            RECURSIVE APPROACH TO ATOI PROBLEM:
                - First Trim the string
                - Then find the sign
                - Then pass it to a helper function and do recursion
         */
        s = s.trim();
        int i = 0;
        int sign = 1;

        if(s == null || s.length() == 0){
            return 0;
        }

        if(s.charAt(i) == '+' || s.charAt(i) == '-'){
            sign = s.charAt(i) == '-' ? -1 : 1;
            i++;
        }

        while(i < s.length() && s.charAt(i) == 0){
            i++;
        }
        return myAtoiHelper(s,0L,sign, i);
    }

}
