package dynamicProgramming_103_139;

import java.util.HashMap;
import java.util.Map;

/**
 * @author smagdum
 * Video 125
 * Problem - https://leetcode.com/problems/longest-arithmetic-subsequence/description/
 */
public class DP_125_LongestArithmeticSubsequence {
	private int solve(int index, int diff, int arr[], Map<Integer, Integer>[] dp) {
		if (dp[index].containsKey(diff)) {
			return dp[index].get(diff);
		}
		int ans = 0;

		for (int i = index - 1; i >= 0; i--) {
			if (arr[index] - arr[i] == diff) {
				ans = Math.max(ans, 1 + solve(i, diff, arr, dp));
			}
		}
		dp[index].put(diff, ans);
		return ans;
	}

	public int longestArithSeqLength(int[] arr) {

		int n = arr.length;
		if (n <= 2) {
			return n;
		}

		@SuppressWarnings("unchecked")
		Map<Integer, Integer>[] dp = new HashMap[n + 1];
		for (int i = 0; i <= n; i++) {
			dp[i] = new HashMap<>();
		}

		int ans = 0;

		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {
				ans = Math.max(ans, 2 + solve(i, arr[j] - arr[i], arr, dp));
			}
		}

		return ans;
	}
}
