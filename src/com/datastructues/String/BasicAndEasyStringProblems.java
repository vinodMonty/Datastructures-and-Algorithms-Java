package com.datastructues.String;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Stack;

public class BasicAndEasyStringProblems {

    public String largestOddNumber(String num) {
        /*
            BRUTE FORCE SOLUTION:
                - Get all the substrings.
                - Convert to int and find the max odd substring
                - Convert it back to string and return it
                - Time Complexity: O(N^2)

            OPTIMIZED SOLUTION:
                - Traverse the string in reverse, when u find the first odd integer, break from loop
                  return the substring.
                - Time Complexity: O(N)
                - Space Complexity: O(1)

            NOTE:
                - In java, char is stored as unicode values
                - So we subtract the character with '0', thus giving the integer value.

        */

        //************* OPTIMIZED SOLUTION ****************** */

        for(int i = num.length() - 1; i >= 0; i--){
            if((num.charAt(i) - '0')  % 2 == 1){
                return num.substring(0, i + 1);
            }
        }

        return "";

        //************* BRUTE FORCE SOLUTION **************** */

        // long maxOdd = -1;

        // for(int i = 0; i < num.length(); i++){
        //     for(int j = i; j < num.length(); j++){
        //         String subString = num.substring(i,j + 1);
        //         long val = Long.parseLong(subString);
        //         if(val % 2 == 1){
        //             maxOdd = Math.max(maxOdd, val);
        //         }
        //     }
        // }

        // return maxOdd != -1 ? Long.toString(maxOdd) : "";
    }
    public String reverseWords(String s) {

        /*
            BASE SOLUTION:
                - This solution will work if we have one space only between words and no space
                  at the start and end of the words.
                - Time Complexity: O(N)
                - Space Complexity: O(N)

            USING INBUILT FUNCTION:
                - we can use split() to split the string to array string.
                - we will then traverse the array and add the word to stringbuilder.
                - Then convert the stringbuilder to string and return it.
                - We can use regex function to remove spaces in the array (thus we can have lesser length of arrayString)
                    - s.trim().split("\\s+")
                - Time Complexity: O(N)
                - Space Complexity: O(N) --> StringBuilder
        */

        //*********** INBUILT FUNCTION ********* */

        String[] arrayString = s.trim().split("\\s+");
        StringBuilder resultString = new StringBuilder("");

        for(int i = arrayString.length - 1; i >= 0; i--){
            if(resultString.length() == 0){
                resultString.append(arrayString[i]);
            } else {
                resultString.append(" " + arrayString[i]);
            }
        }

        return resultString.toString();

        //*********** BASE SOLUTION ************* */

        // Stack<String> bucket = new Stack<>();
        // String ansString = "";
        // String word = "";
        // for(int i = 0; i < s.length(); i++){
        //     char c = s.charAt(i);
        //     if(c == ' '){
        //         bucket.push(word);
        //         word = "";
        //     } else {
        //         word += c;
        //     }
        // }

        // bucket.push(word);

        // while(bucket.size() != 1){
        //     ansString = ansString + bucket.peek() + " ";
        //     bucket.pop();
        // }
        // ansString += bucket.pop();

        // return ansString;
    }
    public String removeOuterParentheses(String s) {
        /*
            BRUTE FORCE APPROACH:
                - We can use the count variable to track the depth of the parenthesis
                - If count == 0, it means we are in the outermost parenthesis
                - If count != 0, we are in the innermost parenthesis and we can append the parenthesis
                  in our stringbuilder.

                Time Complexity: O(N)
                Space Complexity: O(N)

            SOLUTION USING STACKS:
                - Time Complexity: O(N)
                - Space Complexity: O(N)
        */

        //************** SOLUTION USING STACKS ***************** */

        Stack<Character> stack = new Stack<>();
        StringBuilder ansString = new StringBuilder("");

        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);

            if(c == '('){
                if(stack.size() > 0){
                    ansString.append(c);
                }
                stack.push(c);
            } else {
                stack.pop();
                if(stack.size() > 0){
                    ansString.append(c);
                }
            }
        }

        return ansString.toString();

        //************** BRUTE FORCE SOLUTION ****************** */

        // StringBuilder ansString = new StringBuilder();

        // int count = 0;

        // for(int i = 0; i < s.length(); i++){
        //     char c = s.charAt(i);

        //     if(c == ')'){
        //         count--;
        //     }
        //     if(count != 0){
        //         ansString.append(c);
        //     }

        //     if(c == '('){
        //         count++;
        //     }
        // }
        // return ansString.toString();
    }

    public String longestCommonPrefix(String[] prefix){

        /*
            SOLUTION:
                - Sort the strings
                - Take the first string
                - Compare it with the last string
                - Return the common prefix amongst both.
                - Time Complexity: O(n * m * log N + firstString.length()) --> O(N)
                - Space Complexity: O(prefixLength)
        */

        if(prefix == null || prefix.length == 0){
            return "";
        }

        Arrays.sort(prefix);
        String firstString = prefix[0];
        String lastString = prefix[prefix.length - 1];
        StringBuilder ansString = new StringBuilder();

        for(int i = 0; i < firstString.length(); i++){
            if(firstString.charAt(i) == lastString.charAt(i)){
                ansString.append(firstString.charAt(i));
            }
        }

        return ansString.toString();
    }

    public boolean isIsomorphic(String s, String t) {

        /*
            SOLUTION:
                - We will use hashmap to store the character mappings
                - If we find a mapping already present and if is not same, then we return false as it cannot be
                  isomorphic strings.
                - check in both directions/ find the value if it exists in mapp. If yes return false as it will create
                  conflict.
                - Time Complexity: O(N)
                - Space Complexity: O(1)
        */

        if(s.length() != t.length()){
            return false;
        }

        HashMap<Character, Character> characterMappings = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);

            if(!characterMappings.containsKey(c1)){
                if(!characterMappings.containsValue(c2)){
                    characterMappings.put(c1, c2);
                } else {
                    return false;
                }
            } else {
                if(characterMappings.get(c1) != c2){
                    return false;
                }
            }

        }

        return true;
    }

    public StringBuilder shiftStringByOne(StringBuilder s){
        StringBuilder ansString = new StringBuilder();
        for(int i = 1; i < s.length(); i++){
            ansString.append(s.charAt(i));
        }
        ansString.append(s.charAt(0));
        return ansString;
    }

    public boolean rotateString(String s, String goal) {

        /*
            - BRUTE FORCE SOLUTION:
                - Find each rotation and then compare it with the goal.
                - If matches, return true, else return false.

            - OPTIMAL SOLUTION:
                - Add the string s
                - Once done we will have all possible rotations in one string.
                - Return if that string contains goals.
        */

        //**************** OPTIMAL SOLUTION *********************** */

        String addedString = s + s;
        if(s.length() == goal.length() && addedString.contains(goal)){
            return true;
        } else {
            return false;
        }

        //**************** BRUTE FORCE SOLUTION ******************* */

        // StringBuilder shiftedString = new StringBuilder(s);
        // for(int i = 0; i <= s.length() - 1; i++){
        //     shiftedString = shiftStringByOne(shiftedString);
        //     if(shiftedString.toString().equals(goal)){
        //      return true;
        //     }

        // }
        // return false;
    }
}
