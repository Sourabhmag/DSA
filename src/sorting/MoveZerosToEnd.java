package sorting;

/**
 * @author smagdum 
 * Problem -
 *         https://leetcode.com/problems/move-zeroes/description/
 * Video - 20
 */
public class MoveZerosToEnd {
	public void moveZeroes(int[] nums) {
		int nonZeroIndex = 0;
		for (int i = 0; i < nums.length; i++) {
			if (nums[i] != 0) {
				nums[nonZeroIndex++] = nums[i];
			}
		}
		while (nonZeroIndex < nums.length) {
			nums[nonZeroIndex++] = 0;
		}
	}
}
