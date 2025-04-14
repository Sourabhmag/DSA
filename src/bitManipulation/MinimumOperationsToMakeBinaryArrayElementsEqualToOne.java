package bitManipulation;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/minimum-operations-to-make-binary-array-elements-equal-to-one-i/?envType=daily-question&envId=2025-03-19
 */
public class MinimumOperationsToMakeBinaryArrayElementsEqualToOne {
	public int minOperations(int[] nums) {
		int n = nums.length;
		int i = 0;
		int count = 0;
		while (i <= n - 3) {
			if (nums[i] == 0) {
				nums[i] = 1;
				nums[i + 1] = 1 ^ nums[i + 1];
				nums[i + 2] = 1 ^ nums[i + 2];
				count++;
			}
			i++;
		}
		if (nums[n - 2] == 1 && nums[n - 1] == 1) {
			return count;
		}

		return -1;
	}
}
