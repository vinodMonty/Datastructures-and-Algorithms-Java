package com.datastructues.Recursion_Patternwise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubsequencePatterns {

    public void subsetWithDup(int[] nums, int index, List<Integer> tempList, List<List<Integer>> ansList){

        ansList.add(new ArrayList<>(tempList));

        for(int i = index; i < nums.length; i++){
            if(i > index && nums[i] == nums[i - 1]){
                continue;
            }

            tempList.add(nums[i]);
            subsetWithDup(nums, i + 1, tempList, ansList);
            tempList.remove(tempList.size() - 1);
        }

        // //Adding the element
        // tempList.add(nums[index]);
        // subsetWithDup(nums, index + 1, tempList, ansList);
        // //Excluding the element
        // tempList.remove(tempList.size() - 1);
        // subsetWithDup(nums, index + 1, tempList, ansList);
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ansList = new ArrayList<>();
        List<Integer> tempList = new ArrayList<>();
        Arrays.sort(nums);
        subsetWithDup(nums, 0 ,tempList, ansList);

        return ansList;
    }

    public void combinationSum2Helper(int[] candidates, int index, int target, List<Integer> tempList, List<List<Integer>> ansList){
        if(target == 0){
            ansList.add(new ArrayList<>(tempList));
            return;
        }

        for(int i = index; i < candidates.length; i++){
            if(i > index && candidates[i] == candidates[i - 1])
                continue;

            if(candidates[i] > target){
                break;
            }

            tempList.add(candidates[i]);
            combinationSum2Helper(candidates, i + 1, target - candidates[i], tempList, ansList);
            tempList.remove(tempList.size() - 1);
        }

    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        /*
            APPROACH:
                - We first sort the candidates array
                - We use for loop to traverse through candidates and take only unique elements.
                - This is to avoid duplicate lists.
                - The for loop will handle the inclusion and exclusion of elements.

        */

        List<Integer> tempList = new ArrayList<> ();
        List<List<Integer>> ansList = new ArrayList<>();
        Arrays.sort(candidates);
        combinationSum2Helper(candidates, 0, target, tempList, ansList);

        return ansList;
    }

    public void combinationSumHelper(int[] candidates, int index, int target, List<List<Integer>> ansList, List<Integer> tempList){
        if(index == candidates.length){
            if(target == 0)
                ansList.add(new ArrayList<>(tempList));
            return;
        }

        if(candidates[index] <= target){
            tempList.add(candidates[index]);
            combinationSumHelper(candidates, index, target - candidates[index], ansList, tempList);
            tempList.remove(tempList.size() - 1);
        }

        combinationSumHelper(candidates, index + 1, target, ansList, tempList);

    }



    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        /*
            APPROACH:
                - Here consider two choices:
                    - Whether to add the numbers or not
                        - If numbers are added to the list, pass same index and subtract the value from target
                        - If not added, then just move to the next Index without changing the target

                - Time Complexity: O(2^T * k) where T is the min of candidates and could be the depth of recursion tree and k is the avg length of list added.
                - Space Complexity: O(T * k + T) where T is the depth of recursion tree and K is the valid combinations.

        */

        List<List<Integer>> ansList = new ArrayList<>();
        List<Integer> tempList = new ArrayList<>();

        combinationSumHelper(candidates, 0 ,target, ansList, tempList);

        return ansList;
    }

    public void subsetsHelper(int i, List<List<Integer>> ansList, List<Integer> tempList, int[] nums){
        if(i == nums.length){
            ansList.add(new ArrayList<>(tempList));
            return;
        }

        tempList.add(nums[i]);
        subsetsHelper(i + 1, ansList, tempList, nums);
        tempList.remove(tempList.size() - 1);
        subsetsHelper(i + 1, ansList, tempList, nums);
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
        */

        List<List<Integer>> ansList = new ArrayList<>();
        List<Integer> tempList = new ArrayList<>();

        subsetsHelper(0, ansList, tempList, nums);

        return ansList;
    }
    public void generateParenthesisHelper(int n, int open, int close, List<String> ansList, StringBuilder str){

        if(str.length() == 2 * n){
            ansList.add(str.toString());
            return;
        }

        if(open < n){
            str.append("(");
            generateParenthesisHelper(n, open + 1, close, ansList, str);
            str.deleteCharAt(str.length() - 1);
        }

        if(close < open){
            str.append(")");
            generateParenthesisHelper(n, open, close + 1, ansList, str);
            str.deleteCharAt(str.length() - 1);
        }

    }

    public List<String> generateParenthesis(int n) {
        /*
            APPROACH:
                - Maintain variables open and close to track the open and close parenthesis.
                - Add open parenthesis until open < n
                - Add close parenthesis only when close < open
                - Valid parenthesis String if its length == 2 * n

            OPTIMIZATION:
                - We can optimize the problem using StringBuilder
        */

        int open = 0;
        int close = 0;
        List<String> ansList = new ArrayList<String>();
        generateParenthesisHelper( n, open,  close, ansList, new StringBuilder(""));
        return ansList;
    }
}
