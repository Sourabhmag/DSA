package dynamicProgramming_103_139;

import java.util.HashMap;
import java.util.Map;

/**
 * @author smagdum
 * Video - 126
 * Problem - https://leetcode.com/problems/longest-arithmetic-subsequence-of-given-difference/description/
 */
public class DP_126_LongestArithmeticSubsequenceOfGivenDifference {
	public int longestSubsequence(int[] arr, int diff) {
		int n = arr.length;
		Map<Integer, Integer> map = new HashMap<>();
		int ans = 0;

		for (int i = 0; i < n; i++) {
			int temp = arr[i] - diff;
			int tempCnt = 0;

			if (map.containsKey(temp)) {
				tempCnt = map.get(temp);
			}

			map.put(arr[i], 1 + tempCnt);
			ans = Math.max(ans, 1 + tempCnt);
		}

		return ans;
	}
}
