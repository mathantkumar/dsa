/* Given an array that contains both negative and positive integers, find the maximum product subarray.

Examples Input: Nums = [1,2,3,4,5,0]
Output: 120
Explanation: In the given array, 1×2×3×4×5 gives maximum product value. */


package max_product_subarray;
public class maxProductSubarray {
    public int maxProduct(int[] nums) {
        int maxProduct = nums[0], minProduct = nums[0], result = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < 0) {
                int temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }
            maxProduct = Math.max(nums[i], maxProduct * nums[i]);
            minProduct = Math.min(nums[i], minProduct * nums[i]);
            result = Math.max(result, maxProduct);
        }
        return result;
    }
    public static void main(String[] args) {
        maxProductSubarray sol = new maxProductSubarray();
        int[] nums = {1, 2, 3, 4, 5, 0};
        int result = sol.maxProduct(nums);
        System.out.println(result); 
    }   
}

/* time complexity: O(n),pattern : Kadane's Algorithm */