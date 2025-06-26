package com.datastructues.sorting;

import java.util.ArrayList;

public class SortingAlgorithms {
    public void selectionSort(int[] baseArray){
        /*
            -> Create a Loop to traverse to the second last element in array
            -> Create an inner loop to find the minimum that is less than external index element.
            -> Swap the minimum with the external loop current index element
         */

        /*
            -> Time Complexity: O(N^2)
            -> Space Complexity: O(1)
         */

        for(int i = 0; i < baseArray.length - 1; i++){
            int min = i;

            for(int j = i + 1; j < baseArray.length; j++){
                if(baseArray[j] < baseArray[min])
                    min = j;
            }

            int temp = baseArray[i];
            baseArray[i] = baseArray[min];
            baseArray[min] = temp;
        }
    }

    public void bubbleSort(int[] array){
        /*
            -> We run the external loop backwards. ie n - 1 to 0
            -> Then we run the internal loop from 0 to i
            -> Swap the adjacent elements on each iteration if first one is greater than second.
            -> We can see that after each external loop iteration, the end part of the array is sorted.
         */

        /*
            -> Time Complexity: O(N^2)
            -> Space Complexity: O(1)
         */

        /*
            -> We can reduce the complexity to O(N) for one case...if the array is already sorted.
         */

        for(int i = array.length - 1; i >= 0; i--){
            int didSwap = 0;
            for(int j = 0; j < i; j++){
                if(array[j] > array[j + 1]){
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    didSwap = 1;
                }
            }
            if(didSwap == 0){
                break;
            }
        }
    }

    public void insertionSort(int[] arr){
        /*
            -> First create external loop till the end.
            -> For each external loop iteration, there is a subarray created on the left.
            -> Scan the subarray and place the elements in the correct index through swapping (In Reverse Order).
         */

        /*
            -> Time Complexity: O(N^2)
            -> Space Complexity: O(1)
         */

        for(int i = 0; i < arr.length; i++){
            for(int j = i; j > 0; j--){
                if(arr[j] < arr[j - 1]){
                    int temp = arr[j - 1];
                    arr[j - 1] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        //Refactored Code:

        /*
            -> Now the Best Time Complexity is O(N) since the internal loop wont run
               unlike the above code.
         */

        for(int i = 0; i < arr.length; i++){
            int j = i;
            while(j > 0 && arr[j] < arr[j - 1]){
                int temp = arr[j - 1];
                arr[j - 1] = arr[j];
                arr[j] = temp;
                j--;
            }
        }
    }

    public void mergeSort(int[] arr){
        /*
            -> It's a divide and conquer algorithm. (Divides the array into two parts and merges the two sorted parts)
            -> Two functions:
                - merge() => Merges the two parts of array (Merges sorted parts)
                - mergeSort() => Divides the arrays to two equal parts.
            -> Recursively split the array and go top-down.
         */

        /*
            -> Time Complexity: O(NLogN)
            -> Space Complexity: O(N)
         */

        mergeSort(arr, 0, arr.length - 1);
    }

    private void mergeSort(int[] arr, int low, int high) {
        if(low >= high){
            return;
        }

        int mid = low + (high - low) / 2;

        mergeSort(arr, low, mid); // Left Array
        mergeSort(arr, mid + 1, high); // Right Array
        merge(arr, low, mid, high);
    }

    private void merge(int[] arr, int low, int mid, int high){
        ArrayList<Integer> tempArray = new ArrayList<>();
        int first = low;
        int second = mid + 1;

        //Comparing the array till the end
        while(first <= mid && second <= high){
            if(arr[first] < arr[second]){
                tempArray.add(arr[first]);
                first++;
            } else {
                tempArray.add(arr[second]);
                second++;
            }
        }

        //Handle cases if any end elements are there.

        while(first <= mid){
            tempArray.add(arr[first]);
            first++;
        }

        while(second <= high){
            tempArray.add(arr[second]);
            second++;
        }

        for(int i = low; i <= high; i++){
            arr[i] = tempArray.get(i - low);
        }
    }

    public void quickSort(int[] arr){
        /*
            -> It is a divide and conquer algorithm. Like Merge Sort but doesn't use extra array space
            -> Repetition of two simple steps
                - Pick a pivot element and place it in the correct place in sorted array.
                - Shift element < pivot towards Left and element > pivot towards Right
            -> A Pivot can be anything:
                - The first element in array
                - The last element in array
                - Median of array
                - Any random element in array
         */

        quickSort(arr, 0, arr.length - 1);
    }

    public void quickSort(int[] arr, int low, int high){
        if(low < high){
            int pIndex = partition(arr, low, high);
            quickSort(arr, low, pIndex - 1);
            quickSort(arr, pIndex + 1, high);
        }
    }

    public int partition(int[] arr, int low, int high){
        int pivot = arr[low];
        int i = low;
        int j = high;

        while(i < j){
            while(arr[i] <= pivot && i < high){
                i++;
            }
            while(arr[j] > pivot && j > low){
                j--;
            }
            if(i < j){
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }

        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;

        return j;
    }

    public void recursiveBubbleSort(int[] arr){
        /*

         */

        recursiveBubbleSort(arr, arr.length);
    }

    public void recursiveBubbleSort(int[] arr, int n){
        if(n == 1){
            return;
        }

        for(int i = 0; i < n - 1; i++){
            if(arr[i] > arr[i + 1]) {
                int temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;
            }
        }

        recursiveBubbleSort(arr, n - 1);
    }

    public void recursiveInsertionSort(int[] arr){
        recursiveInsertionSort(arr, 0);
    }

    public void recursiveInsertionSort(int[] arr, int index){
        if(index == arr.length){
            return;
        }

        for(int i = index; i > 0; i--){
            if(arr[index] < arr[index - 1]){
                int temp = arr[index];
                arr[index] = arr[index - 1];
                arr[index - 1] = temp;
            }
        }

        recursiveInsertionSort(arr, index + 1);
    }

}
