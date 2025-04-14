package subSet_subString_subSequences;

import java.util.ArrayList;
import java.util.List;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/combination-sum/
 */
public class CombinationSum {
	public void solution(int[] candidates, int target, int n, List<List<Integer>> res, int i, int sum,
			List<Integer> ans) {

		if (sum == target) {
			System.out.println(ans);
			List<Integer> list = new ArrayList<>(ans);
			res.add(list);
			return;
		}
		if (i >= n || sum > target) {
			return;
		}

		ans.add(candidates[i]);
		solution(candidates, target, n, res, i, sum + candidates[i], ans);
		ans.remove(ans.size() - 1);
		solution(candidates, target, n, res, i + 1, sum, ans);
	}

	public List<List<Integer>> combinationSum(int[] candidates, int target) {
		List<List<Integer>> res = new ArrayList<>();
		solution(candidates, target, candidates.length, res, 0, 0, new ArrayList<>());
		return res;
	}
}
