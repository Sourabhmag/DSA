package dynamicProgramming_103_139;

import java.util.Arrays;


/**
 * @author smagdum
 * Video 128
 * Problem - https://leetcode.com/problems/guess-number-higher-or-lower-ii/
 */
public class DP_128_GuessNumberHigherOrLower2 {
	private int helper(int start, int end, int dp[][]) {
		if (start >= end) {
			return 0;
		}

		if (dp[start][end] != -1)
			return dp[start][end];
		int max = Integer.MAX_VALUE;
		for (int i = start; i <= end; i++) {
			max = Math.min(max, i + Math.max(helper(start, i - 1, dp), helper(i + 1, end, dp)));
		}
		dp[start][end] = max;
		return max;
	}

	public int getMoneyAmount(int n) {
		int dp[][] = new int[n + 1][];
		for (int i = 0; i <= n; i++) {
			dp[i] = new int[n + 1];
			Arrays.fill(dp[i], -1);
		}
		return helper(1, n, dp);
	}
}
