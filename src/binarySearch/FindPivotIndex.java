package binarySearch;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/find-pivot-index/
 * Input: nums = [1,7,3,6,5,6]
 * Output: 3
 * Explanation: 
 * 				The pivot index is 3.
 * 				Left sum = nums[0] + nums[1] + nums[2] = 1 + 7 + 3 = 11
 * 				Right sum = nums[4] + nums[5] = 5 + 6 = 11
 * Video 13
 */
public class FindPivotIndex {
	public int pivotIndex(int[] nums) {

		int n = nums.length;
		for (int i = 1; i < n; i++) {
			nums[i] += nums[i - 1];
		}
		int i = 0;
		if (nums[i] == nums[n - 1]) {
			return i;
		}
		i++;
		for (; i < n; i++) {
			if (nums[n - 1] - nums[i] == nums[i - 1]) {
				return i;
			}
		}

		return -1;
	}
}
