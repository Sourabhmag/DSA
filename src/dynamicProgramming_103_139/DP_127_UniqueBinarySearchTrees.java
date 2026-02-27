package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Video - 127
 * Problem - https://leetcode.com/problems/unique-binary-search-trees/
 */
public class DP_127_UniqueBinarySearchTrees {
	private int helper(int n, int dp[]) {
		if (n <= 1) {
			return 1;
		}

		if (dp[n] != -1)
			return dp[n];
		int ans = 0;
		for (int i = 1; i <= n; i++) {
			ans += helper(i - 1, dp) * helper(n - i, dp);
		}

		return dp[n] = ans;
	}

	public int numTrees(int n) {
		int dp[] = new int[n + 1];
		Arrays.fill(dp, -1);
		return helper(n, dp);
	}
}
