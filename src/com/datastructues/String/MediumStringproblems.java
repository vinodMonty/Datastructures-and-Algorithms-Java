package com.datastructues.String;


import java.net.Inet4Address;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class MediumStringproblems {

    public int getBeauty(String subString){
        HashMap<Character,Integer> freqMap = new HashMap<>();
        for(int i = 0; i < subString.length(); i++){
            freqMap.put(subString.charAt(i), freqMap.getOrDefault(subString.charAt(i), 0) + 1);
        }
        Integer maxValue = Collections.max(freqMap.values());
        Integer minValue = Collections.min(freqMap.values());

        return maxValue - minValue;
    }

    public int getMinCount(int[] freq){
        int minCount = Integer.MAX_VALUE;
        for(int i = 0; i < freq.length; i++){
            if(freq[i] != 0){
                minCount = Math.min(minCount, freq[i]);
            }
        }
        return  minCount;
    }

    public int getMaxCount(int[] freq){
        int maxCount = Integer.MIN_VALUE;
        for(int i = 0; i < freq.length; i++){
            maxCount = Math.max(maxCount, freq[i]);
        }
        return maxCount;
    }

    public int beautySum(String s) {
        /*
            BRUTE FORCE SOLUTION:
                - Find the beauty for all substring.
                - Sum it and return.
            OPTIMIZED SOLUTION:
                - Use Frequency Array
                - Find the min and max count of the array.
                - Find beauty
                - Return beauty sum
        */

        //***************** OPTIMIZED SOLUTION ***************************

        int totalBeautySum = 0;

        for(int i = 0; i < s.length(); i++){
            int[] freq = new int[26];
            for(int j = i; j < s.length(); j++){
                freq[s.charAt(j) - 'a']++;
                int maxCount = 0;
                int minCount = Integer.MAX_VALUE;
                for(int c : freq){
                    if(c > 0){
                        maxCount = Math.max(maxCount,c);
                        minCount = Math.min(minCount,c);
                    }
                }
//                int maxCount = getMaxCount(freq);
//                int minCount = getMinCount(freq);
                totalBeautySum += (maxCount - minCount);
            }
        }

        return totalBeautySum;


//        ***************** BRUTE FORCE SOLUTION *************************
//        int totalBeautySum = 0;
//
//        for(int i = 0; i < s.length(); i++){
//            for(int j = i; j < s.length(); j++){
//                String subString = s.substring(i, j + 1);
//                totalBeautySum += getBeauty(subString);
//            }
//        }
//
//        return totalBeautySum;
    }

    public boolean validateSubstring(String subString){
        String reversedString = new StringBuilder(subString).reverse().toString();
        if(reversedString.equals(subString))
            return true;
        return false;
    }

    public String validateSubstringLength(String s, int low, int high){
        while(low >= 0 && high <= s.length() - 1 && (s.charAt(low) == s.charAt(high))){
            low--;
            high++;
        }
        return s.substring(low + 1, high);
    }

    public String longestPalindrome(String s) {
        /*
            BRUTE FORCE SOLUTION:
                - Get all Palindromes
                - Store the palindrome and its length
                - Return after checking each palindrome
                - Time Complexity: O(N^3)
                - Space Complexity: O(N) -> Storing substring and their reverse string per call.
            OPTIMIZED SOLUTION:
                - We can start from a character and move left and right
                - If the left and right are equal, store the maxLength and substring.
                - Return the substring with longestPalindrome.
        */

        //***************** OPTIMIZED SOLUTION **************************

        String longestPalindromeSubstring = "";
        int longestPalindromeLength = Integer.MIN_VALUE;

        for(int i = 0; i < s.length(); i++){
            String oddLengthString = validateSubstringLength(s,i,i);
            if(oddLengthString.length() > longestPalindromeSubstring.length()){
                longestPalindromeSubstring = oddLengthString;
            }
            String evenLengthString = validateSubstringLength(s,i,i + 1);
            if(evenLengthString.length() > longestPalindromeSubstring.length()) {
                longestPalindromeSubstring = evenLengthString;
            }
        }

        return longestPalindromeSubstring;


        //***************** BRUTE FORCE SOLUTION ************************

//        String longestPalindromeString = "";
//        int longestPalindromeLength = Integer.MIN_VALUE;

//        for(int i = 0; i < s.length(); i++){
//            for(int j = i; j < s.length(); j++){
//                String subString = new String();
//                subString = s.substring(i, j + 1);
//                if(validateSubstring(subString)){
//                    if(subString.length() > longestPalindromeLength){
//                        longestPalindromeString = subString;
//                        longestPalindromeLength = subString.length();
//                    }
//                }
//            }
//        }
//        return longestPalindromeString;
    }

    public int myAtoi(String s) {
        /*
            - Remove Leading white spaces
            - Keep the sign
            - Rounding
        */

        s = s.trim();
        if(s.length() == 0){
            return 0;
        }
        int index = 0;
        int sign = 1;
        long sum = 0;
        if(s.charAt(index) == '-' || s.charAt(index) == '+'){
            sign = s.charAt(index) == '-' ? -1 : 1;
            index++;
        }

        while(index < s.length() && Character.isDigit(s.charAt(index))){
            sum = sum * 10 + (s.charAt(index) - '0');
            if(sum * sign > Integer.MAX_VALUE){
                return Integer.MAX_VALUE;
            } else if(sum * sign < Integer.MIN_VALUE){
                return Integer.MIN_VALUE;
            }
            index++;
        }

        return (int) sum * sign;


//        s = s.trim();
//        int num = 0;
//        int sign = 1;
//        for(int i = 0; i < s.length(); i++){
//            if((s.charAt(i) == '-' || s.charAt(i) == '+') && i == 0){
//                sign = s.charAt(i) == '-' ? -1 : 1;
//            } else if(!Character.isDigit(s.charAt(i))){
//                break;
//            } else {
//                num = (num * 10) + s.charAt(i) - '0';
//            }
//            if(num * sign > Integer.MAX_VALUE){
//                return Integer.MAX_VALUE;
//            } else if(num * sign < Integer.MIN_VALUE){
//                return Integer.MIN_VALUE;
//            }
//        }
//
//
//        return num * sign;
    }

    public int romanToInt(String s) {

        /*
            We can use HashMap or Switch Case Statement
         */

        int result = 0;
        int prev = 0;

        for(int i = s.length() - 1; i >= 0; i--){
            int curr = 0;
            char c = s.charAt(i);
            switch (c){
                case 'I' : curr = 1; break;
                case 'V' : curr = 5; break;
                case 'X' : curr = 10; break;
                case 'L' : curr = 50; break;
                case 'C' : curr = 100; break;
                case 'D' : curr = 500; break;
                case 'M' : curr = 1000; break;
            }

            if(curr < prev){
                result -= curr;
            } else {
                result += curr;
            }
            prev = curr;
        }

        return result;

//        HashMap<Character, Integer> characterMap = new HashMap<>();
//        characterMap.put('I',1);
//        characterMap.put('V',5);
//        characterMap.put('X',10);
//        characterMap.put('L',50);
//        characterMap.put('C',100);
//        characterMap.put('D',500);
//        characterMap.put('M',1000);
//
//        int result = characterMap.get(s.charAt(s.length() - 1));
//
//        for(int i = 0; i < s.length() - 1; i++){
//            char currentChar = s.charAt(i);
//            char nextChar = s.charAt(i + 1);
//            if(characterMap.get(currentChar) < characterMap.get(nextChar)){
//                result -= characterMap.get(currentChar);
//            } else {
//                result += characterMap.get(currentChar);
//            }
//        }
//
//        return result;
    }

    public int maxDepth(String s) {
        int maxDepth = Integer.MIN_VALUE;
        int count = 0;
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '('){
                count++;
            } else if(s.charAt(i) == ')'){
                count--;
            }
            maxDepth = Math.max(maxDepth, count);
        }

        return maxDepth;
    }

    public String frequencySort(String s) {
        HashMap<Character, Integer> frequencyMap = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            frequencyMap.put(s.charAt(i), frequencyMap.getOrDefault(s.charAt(i),0) + 1);
        }

        //PriorityQueue
        PriorityQueue<Map.Entry<Character, Integer>> maxHeap = new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

        maxHeap.addAll(frequencyMap.entrySet());

        StringBuilder ansString = new StringBuilder();

        while(!maxHeap.isEmpty()){
            Map.Entry<Character, Integer> entry = maxHeap.poll();
            char c = entry.getKey();
            int freq = entry.getValue();
            for(int i = 0; i < freq; i++){
                ansString.append(c);
            }
        }

        return ansString.toString();
    }
}
