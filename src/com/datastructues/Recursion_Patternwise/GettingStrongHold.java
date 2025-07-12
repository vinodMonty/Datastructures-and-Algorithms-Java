package com.datastructues.Recursion_Patternwise;

public class GettingStrongHold {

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
