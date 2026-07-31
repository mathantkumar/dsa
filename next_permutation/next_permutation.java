package next_permutation;
/*next_permutation : find next lexicographically greater permutation
Problem Statement: Given an array Arr[] of integers, rearrange the numbers
of the given array into the lexicographically next greater permutation of numbers.
If such an arrangement is not possible, it must rearrange to the 
lowest possible order (i.e., sorted in ascending order).

Examples
Input: Arr[] = {1,3,2}
Output: {2,1,3}
Explanation: All permutations of {1,2,3} are {{1,2,3} , 
        {1,3,2}, {2,13} , {2,3,1} , {3,1,2} , {3,2,1}}. 
        So, the next permutation just after {1,3,2} is {2,1,3}.
Input : Arr[] = {3,2,1}
Output: {1,2,3}
Explanation : As we see all permutations of {1,2,3}, we find {3,2,1} at the last position. 
So, we have to return the lowest permutation. */

/* Implementation: check all the permutations and find the next one to the given array
1. find all permuattions 
2. iterate through them to find the next  permutation 
3. if the given array is the last permutation, return the first permutation 
This will lead to O(n!) time complexity - too slow for large inputs */

/* Optimised solution is that traverse the given array from right to left to 
find the first element that is smaller than its next element and 
check if the permutation works by swapping elements */

import java.util.Arrays;

public class next_permutation {
    public void next_permutations(int[] arr) {
        int n = arr.length;
        int i = n - 2;
        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }
        if (i >= 0) {
            int j = n - 1;
            while (arr[j] <= arr[i]) {
                j--;
            }
            swap(arr, i, j);
        }
        reverse(arr, i + 1, n - 1);
    }
    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    private void reverse(int[] arr, int start, int end) {
        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }
     public static void main(String[] args) {
        next_permutation sol = new next_permutation();
        int[] arr = {1, 2, 3};
        sol.next_permutations(arr);
        System.out.println(Arrays.toString(arr)); 
    }
}

/*
TC- O(n) — 3 linear passes (finding pivot, find successor, reverse)
Pattern: Find pivot → Find successor → Swap → Reverse suffix
*/