package subSet_subString_subSequences;

import java.util.ArrayList;
import java.util.List;

/**
 * @author smagdum
 * Problem -  https://leetcode.com/problems/subsets/
 * Input: nums = [1,2,3]
 * Output: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
 * Video 37
 */
public class SubSet {
	public void solve(int[] nums, List<Integer> output, int index, List<List<Integer>> ans) {
		ans.add(new ArrayList<>(output));

		for (int i = index; i < nums.length; i++) {
			// include nums[i]
			output.add(nums[i]);
			// recurse
			solve(nums, output, i + 1, ans);
			// remove nums[i]
			output.remove(output.size() - 1);
		}
	}

	public List<List<Integer>> subsets(int[] nums) {
		List<List<Integer>> ans = new ArrayList<>();
		List<Integer> output = new ArrayList<>();
		int index = 0;
		solve(nums, output, index, ans);
		return ans;
	}
}
