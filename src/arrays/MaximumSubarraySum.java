package arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/maximum-subarray/
 */
public class MaximumSubarraySum {
	public int maxSubArray(int[] nums) {
		int n = nums.length;
		int res = nums[0];
		int max = nums[0];

		for (int i = 1; i < n; i++) {
			max = Math.max(max + nums[i], nums[i]);
			res = Math.max(res, max);
		}
		return res;
	}
}
