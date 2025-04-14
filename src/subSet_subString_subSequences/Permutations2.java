package subSet_subString_subSequences;

import java.util.ArrayList;
import java.util.List;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/permutations-ii/
 */
public class Permutations2 {
	public boolean isDuplicate(int[] nums, int start, int end) {
		for (int i = start; i < end; i++) {
			if (nums[i] == nums[end])
				return true;
		}
		return false;
	}

	private void swap(int input[], int i, int j) {
		int temp = input[i];
		input[i] = input[j];
		input[j] = temp;
	}

	private void getPermutations(int input[], List<List<Integer>> res, int index, int n) {
		if (index >= n) {
			List<Integer> list = new ArrayList<>();
			for (int val : input) {
				list.add(val);
			}
			res.add(list);
			return;
		}

		for (int i = index; i < n; i++) {
			if (isDuplicate(input, index, i))
				continue;
			swap(input, i, index);
			getPermutations(input, res, index + 1, n);
			swap(input, i, index);
		}
	}

	public List<List<Integer>> permuteUnique(int[] input) {
		List<List<Integer>> res = new ArrayList<>();
		getPermutations(input, res, 0, input.length);
		return res;
	}
}
