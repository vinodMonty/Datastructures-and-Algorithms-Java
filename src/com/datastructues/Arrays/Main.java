package com.datastructues.Arrays;

import java.util.ArrayList;

public class Main{
    public static void main(String[] args){
        //Declaration of Arrays
        int[] arr; //Stores Integer type
        char[] arr1; //Stores Character type

        int[] arr2 = {1,2,3,5,5,67,45,2}; //Initialization of Arrays

        //Fixed Size Arrays
        int[] arr3 = new int[5];

        //Dynamic Sized Arrays
        ArrayList<Integer> arr4 = new ArrayList<>();

        //Array Traversal
        int[] arr5 = {1,2,3,5,5,67,45,2};
        for(int i = 0; i < arr5.length; i++){
//            System.out.println(arr5[i] + " ");
        }

//        arr = new int[]{1, 2, 3, 3, 5, 5 , 67, 45, 2};
//        arr = new int[] {1,0,6,3,1,6,0,7,10,0,0,0,5,1};
        arr = new int[] {2,6,5,8,11};
        int[] sortedarr1 = new int[] {1,2,3,4,5,6,7,8,9,10}  ;
        int[] sortedarr2 = new int[]{2,3,4,4,5,11,12};

//        int ans = new ArrayProblemsEasy().largestElementInArray(arr);
//        ArrayList<Integer> ans = new ArrayProblemsEasy().secondLargestAndSecondSmallest(arr);
//        boolean ans = new ArrayProblemsEasy().ifArraySorted(arr);
//        new ArrayProblemsEasy().removeDuplicateInPlace(arr);
        for(int i : arr){
            System.out.print(i + " ");
        }
        System.out.println();
//        new ArrayProblemsEasy().leftRotateArrayByOne(arr);
//        System.out.println(ans);
//        new ArrayProblemsEasy().rotateArrayByK(arr);
//        new ArrayProblemsEasy().leftRotationByReversalAlgorithm(arr);
//        new ArrayProblemsEasy().rightRotationByReversalAlgorithm(arr);
//        new ArrayProblemsEasy().moveAllZerosToTheEnd(arr);
//        new ArrayProblemsEasy().moveAllZerosToEndMaintainOrder(arr);
//        new ArrayProblemsEasy().unionOfTwoSortedArrays(sortedarr1,sortedarr2);
        int k = 5;
//        new ArrayProblemsEasy().longestSubarrayWithSumk(arr,k);
        new ArrayProblemsMedium().twoSum(arr, 14);
    }

}
