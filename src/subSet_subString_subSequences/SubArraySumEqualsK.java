package subSet_subString_subSequences;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/subarray-sum-equals-k/
 */
public class SubArraySumEqualsK {
	public int subarraySum(int[] nums, int k) {
		for (int i = 1; i < nums.length; i++) {
			nums[i] += nums[i - 1];
		}

		int count = 0;
		for (int i = 0; i < nums.length; i++) {
			if (nums[i] == k) {
				count++;
			}
			for (int j = 0; j < i; j++) {
				if (nums[i] - nums[j] == k) {
					count++;
				}
			}
		}
		return count;
	}
}
