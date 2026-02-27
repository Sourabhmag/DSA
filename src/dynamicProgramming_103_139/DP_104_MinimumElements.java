package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum Problem -
 *         https://www.naukri.com/code360/problems/minimum-elements_3843091?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar
 *         Video 104
 */
public class DP_104_MinimumElements {
	private static long getCount(int num[], int target, int i, long dp[][]) {
		if (target == 0) {
			return 0;
		}

		if (i >= num.length || target < 0) {
			return Integer.MAX_VALUE;
		}

		if (dp[i][target] != -1)
			return dp[i][target];

		long res1 = 1 + getCount(num, target - num[i], i, dp);
		long res2 = getCount(num, target, i + 1, dp);

		dp[i][target] = Math.min(res1, res2);
		return dp[i][target];
	}

	public static int minimumElements1(int num[], int x) {
		int n = num.length;
		long dp[][] = new long[n][x + 1];
		for (int i = 0; i < n; i++) {
			dp[i] = new long[x + 1];
			Arrays.fill(dp[i], -1);
		}

		int res = (int) getCount(num, x, 0, dp);
		return res != Integer.MAX_VALUE ? res : -1;
	}

	public static int minimumElements(int num[], int x) {
		int n = num.length;
		int[] dp = new int[x + 1];

		Arrays.fill(dp, Integer.MAX_VALUE);
		dp[0] = 0;

		for (int i = 0; i < n; i++) {
			for (int target = num[i]; target <= x; target++) {
				if (dp[target - num[i]] != Integer.MAX_VALUE) {
					dp[target] = Math.min(dp[target], 1 + dp[target - num[i]]);
				}
			}
		}

		return dp[x] == Integer.MAX_VALUE ? -1 : dp[x];
	}
}
