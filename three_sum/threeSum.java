/*Problem Statement: Given an array of N integers, your task is to find unique triplets that add up to give a sum of zero. 
In short, you need to return an array of all the unique triplets [arr[a], arr[b], arr[c]] such that i!=j, j!=k, k!=i, 
and their sum is equal to zero. */

package three_sum;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class threeSum {
    public List<List<Integer>> threeSums(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1])
                continue; //-->skip duplicates
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while (left < right && nums[left] == nums[left + 1]) left++; //-->skip the left duplicate
                    while (left < right && nums[right] == nums[right - 1])  right--; //-->skip the right duplicate
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }

            }
        }
        return result;
    }
    public static void main(String[] args) {
        threeSum sol = new threeSum();
        int[] nums = {-1, 0, 1, 2, -1, -4};
        List<List<Integer>> result = sol.threeSums(nums);
        System.out.println(result); 
    }
}

/*
TC: O(n2)
Patterm: two pointers
 */