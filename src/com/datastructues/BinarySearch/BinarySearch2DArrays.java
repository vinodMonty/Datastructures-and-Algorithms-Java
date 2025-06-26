package com.datastructues.BinarySearch;

public class BinarySearch2DArrays {

    public boolean searchMatrix(int[][] matrix, int target) {
        /*
            BRUTE FORCE APPROACH
                - Traverse the whole array and find the target
                - Time Complexity: O(m * n)

            BETTER SOLUTION
                - We know that the array row elements are sorted in ascending order.
                - Compare the first and last element
                - If target is within that use binary search
                - Time Complexity: O(m + log(N))

            OPTIMAL SOLUTION
                - Now that the rows and cols are sorted, we can start from [0,m - 1] or [n - 1, 0]
                - We will compare.
                    - We take the case [0, m-1]
                    - If target is > , then we move the col, else we move in the row.
                    - At one point we reach the target if it exists.
                - Time Complexity: O(N + M)

        */

        //*************** OPTIMAL SOLUTION ************************ */

        int row = 0;
        int col = matrix[0].length - 1;

        while(row <= matrix.length - 1 && col >= 0){
            if(matrix[row][col] == target){
                return true;
            } else if(target > matrix[row][col]){
                row++;
            } else {
                col--;
            }
        }
        return false;

        //*************** BETTER SOLUTIION ************************ */

        // for(int i = 0; i < matrix.length; i++){
        //     if(target >= matrix[i][0] && target <= matrix[i][matrix[i].length - 1]){
        //         int start = 0;
        //         int end = matrix[i].length - 1;

        //         while(start <= end){
        //             int mid = start + (end - start) / 2;

        //             if(matrix[i][mid] == target){
        //                 return true;
        //             } else if(target > matrix[i][mid]){
        //                 start = mid + 1;
        //             } else {
        //                 end = mid - 1;
        //             }
        //         }
        //     }
        // }
        // return false;

        //*************** BRUTE FORCE SOLUTION ******************** */

        // for(int i = 0; i < matrix.length; i++){
        //     for(int j = 0; j < matrix[i].length; j++){
        //         if(matrix[i][j] == target){
        //             return true;
        //         }
        //     }
        // }

        // return false;
    }


    public int getRowOfMaxInCol(int[][] mat, int mid){
        int maxValue = Integer.MIN_VALUE;
        int rowIndex = -1;
        for(int i = 0; i < mat.length; i++){
            if(mat[i][mid] > maxValue){
                maxValue = mat[i][mid];
                rowIndex = i;
            }
        }

        return rowIndex;
    }

    public int[] findPeakGrid(int[][] mat) {
        /*
            BRUTE FORCE SOLUTION:
                - Traverse the array and compare all the sides of the array element
                - Return the index if greater
                - Time Complexity: O(m * n)
                - Space Complexity: O(1)

            OPTIMAL SOLUTION:
                - We can use binary search for this problem. It is an extension of Finding peak element-I
                - First we traverse the col using binary search. We take max of the column
                - Then we compare the left and right elements. We reduce the half based on it.

                - Time Complexity: O(n * log(m))
        */

        //*************** OPTIMIZED SOLUTION ****************** */

        int start = 0;
        int end = mat[0].length - 1;

        while(start <= end){
            int mid = start + (end - start) / 2;
            int rowIndex = getRowOfMaxInCol(mat, mid);
            int leftSide = mid - 1 >= 0 ? mat[rowIndex][mid - 1] : -1;
            int rightSide = mid + 1 <= mat[0].length - 1 ? mat[rowIndex][mid + 1] : -1;

            if(mat[rowIndex][mid] > leftSide && mat[rowIndex][mid] > rightSide){
                return new int[]{rowIndex, mid};
            } else if(mat[rowIndex][mid] < leftSide){
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return new int[]{-1,-1};

        //*************** BRUTE FORCE SOLUTION **************** */

        // for(int i = 0; i < mat.length; i++){
        //     for(int j = 0; j < mat[i].length; j++){
        //         int current = mat[i][j];
        //         boolean isPeak = true;

        //         if(i > 0 && mat[i - 1][j] > current)
        //             isPeak = false;
        //         if(i < mat.length - 1 && mat[i + 1][j] > current)
        //             isPeak = false;
        //         if(j > 0 && mat[i][j - 1] > current)
        //             isPeak = false;
        //         if(j < mat[i].length - 1 && mat[i][j + 1] > current)
        //             isPeak = false;

        //         if(isPeak){
        //             return new int[]{i, j};
        //         }
        //     }
        // }

        // return new int[]{-1,-1};
    }

    public boolean searchMatrix2D(int[][] matrix, int target) {
        /*
            Brute Force Solution
                - Traverse the matrix
                - If the target exist, return true, else return false;
            Time Complexity: O(M * N)

            Better Approach:
                - We find the row that may have our target
                - We use binary serach on it
                - Return the result

            Time Complexity: O(M + log(N))

            Optimzed Solution:
                - Since the array rows are sorted in ascending order and last element of prev row < first element of next row
                  we can use binary search.

                - Here we are 2-D Array as 1-D Array

                    - Row = i / m --> For ith index, it gives the corresponding row index
                    - Col = i % m --> For ith index, it gives the corresponding col index

                - Time Complexity: O(log(M * N))
        */

        //******************** OPTIMIZED SOLUTION ***************************** */


        int start = 0;
        int end = matrix.length * matrix[0].length - 1;

        while(start <= end){
            int mid = start + (end - start) / 2;

            int rowIndex = mid / matrix[0].length;
            int colIndex = mid % matrix[0].length;

            if(matrix[rowIndex][colIndex] == target){
                return true;
            } else if(matrix[rowIndex][colIndex] < target){
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return false;

        //********************* BETTER SOLUTION ******************************** */

        // for(int i = 0; i < matrix.length; i++){
        //     if(target >= matrix[i][0] && target <= matrix[i][matrix[i].length - 1]){
        //         int start = 0;
        //         int end = matrix[i].length - 1;

        //         while(start <= end){
        //             int mid = start + (end - start) / 2;

        //             if(matrix[i][mid] == target){
        //                 return true;
        //             }else if(target < matrix[i][mid]){
        //                 end = mid - 1;
        //             } else {
        //                 start = mid + 1;
        //             }
        //         }
        //     }
        // }

        // return false;

        //******************** BRUTE FORCE SOLUTION *************************** */

        // for(int i = 0; i < matrix.length; i++){
        //     for(int j = 0; j < matrix[i].length; j++){
        //         if(matrix[i][j] == target){
        //             return true;
        //         }
        //     }
        // }

        // return false;
    }
}
