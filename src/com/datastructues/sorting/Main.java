package com.datastructues.sorting;

public class Main {

    public static void main(String[] args) {
        int[] array = {13,46,24,52,20,9,988, 1000, 17};

//        new SortingAlgorithms().selectionSort(array);
//        new SortingAlgorithms().bubbleSort(array);
//        new SortingAlgorithms().insertionSort(array);
//        new SortingAlgorithms().mergeSort(array);
//        new SortingAlgorithms().quickSort(array);
//        new SortingAlgorithms().recursiveBubbleSort(array);
        new SortingAlgorithms().recursiveInsertionSort(array);
        for(int num : array){
            System.out.print(num + " ");
        }
    }


}
