package sorting;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/
 * Video 21
 */
public class CheckIfArrayIsSortedAndRotated {
	public boolean check(int[] nums) {
		int cnt = 0;
		int n = nums.length;
		for (int i = 0; i < n; i++) {
			if (nums[i] > nums[(i + 1) % n]) {
				cnt++;
			}
			if (cnt > 1) {
				return false;
			}
		}
		return true;
	}
}
