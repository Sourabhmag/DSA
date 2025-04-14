package subSet_subString_subSequences;

import java.util.ArrayList;
import java.util.List;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/combination-sum-iii/
 */
public class CombinationSum3 {
	public void solve(int k, int n, int count, int nums[], int sum, List<List<Integer>> res, List<Integer> ans,
			int index) {
		if (count == k && sum == n) {
			res.add(new ArrayList<>(ans));
			return;
		}
		if (index >= 10) {
			return;
		}

		if (count < k) {
			ans.add(nums[index]);
			solve(k, n, count + 1, nums, sum + nums[index], res, ans, index + 1);
			ans.remove(ans.size() - 1);
			solve(k, n, count, nums, sum, res, ans, index + 1);
		}
	}

	public List<List<Integer>> combinationSum3(int k, int n) {
		List<List<Integer>> res = new ArrayList<>();
		int num[] = new int[10];
		for (int i = 1; i < 10; i++) {
			num[i] = i;
		}
		solve(k, n, 0, num, 0, res, new ArrayList<Integer>(), 1);
		return res;
	}
}
