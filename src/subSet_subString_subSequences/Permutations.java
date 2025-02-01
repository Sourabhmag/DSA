package subSet_subString_subSequences;

import java.util.ArrayList;
import java.util.List;

/**
 * @author smagdum
 * Problem -  https://leetcode.com/problems/permutations/
 * Input: nums = [1,2,3]
 * Output: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
 * Video 39
 */
public class Permutations {
	public void swap(int nums[], int i, int j) {
		int temp = nums[i];
		nums[i] = nums[j];
		nums[j] = temp;
	}

	public void solve(int[] nums, int index, List<List<Integer>> ans, int n) {

		if (index >= n) {
			List<Integer> res = new ArrayList<>(n);
			for (int val : nums) {
				res.add(val);
			}
			ans.add(res);
			return;
		}
		for (int i = index; i < n; i++) {
			swap(nums, i, index);
			solve(nums, index + 1, ans, n);
			swap(nums, i, index);
		}
	}

	public List<List<Integer>> permute(int[] nums) {
		int n = nums.length;
		List<List<Integer>> ans = new ArrayList<>();
		solve(nums, 0, ans, n);
		return ans;
	}
}
