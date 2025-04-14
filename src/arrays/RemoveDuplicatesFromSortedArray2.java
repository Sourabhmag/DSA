package arrays;
/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/?envType=study-plan-v2&envId=top-interview-150
 */
public class RemoveDuplicatesFromSortedArray2 {
	public int removeDuplicates(int[] nums) {
		int n = nums.length;
		if (n < 3) {
			return n;
		}
		int slot = -1;
		int count = 1;
		int prevE = nums[0];

		for (int i = 1; i < n; i++) {
			if (nums[i] == prevE) {
				count++;
				if (count <= 2 && slot != -1) {
					nums[slot] = nums[i];
					slot++;
				} else if (count > 2 && slot == -1) {
					slot = i;
				}
			} else {
				count = 1;
				prevE = nums[i];
				if (slot != -1) {
					nums[slot] = nums[i];
					slot++;
				}
			}
		}
		return slot != -1 ? slot : n;
	}
}
