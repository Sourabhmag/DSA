package arrays;

import java.util.ArrayList;
import java.util.List;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/find-all-duplicates-in-an-array/
 * Input: nums = [4,3,2,7,8,2,3,1]
 * Output: [2,3]
 */
public class FindAllDuplicatesInAnArray {
	public List<Integer> findDuplicates(int[] nums) {
		List<Integer> res = new ArrayList<>();
		for (int i = 0; i < nums.length; i++) {
			int index = Math.abs(nums[i]) - 1;
			if (nums[index] < 0) {
				res.add(index + 1);
			}
			nums[index] *= -1;
		}

		return res;
	}
}
