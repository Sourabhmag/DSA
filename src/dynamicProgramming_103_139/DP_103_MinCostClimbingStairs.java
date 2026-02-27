package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/min-cost-climbing-stairs/
 * Video 103
 */
public class DP_103_MinCostClimbingStairs {
	/**
	 * ======================== TopDown ========================
	 */
	private int topDown(int i, int cost[], int dp[]) {

		if (i == 0 || i == 1) {
			return cost[i];
		}

		if (i < 0)
			return 0;
		if (dp[i] != -1)
			return dp[i];

		int a = topDown(i - 1, cost, dp);
		int b = topDown(i - 2, cost, dp);
		dp[i] = cost[i] + Math.min(a, b);

		return dp[i];
	}

	public int minCostClimbingStairsTopDown(int[] cost) {
		int n = cost.length;
		int dp[] = new int[n];

		Arrays.fill(dp, -1);
		int first = topDown(n - 1, cost, dp);

		dp = new int[n];
		Arrays.fill(dp, -1);

		int second = topDown(n - 2, cost, dp);
		return Math.min(first, second);
	}

	// ==================================================================

	/**
	 * ============================ Bottom Up ===============================
	 */
	public int minCostClimbingStairsBottomUp(int[] cost) {
		int n = cost.length;
		int dp[] = new int[n];

		dp[0] = cost[0];
		dp[1] = cost[1];

		for (int i = 2; i < n; i++) {
			dp[i] = cost[i] + Math.min(dp[i - 1], dp[i - 2]);
		}

		return Math.min(dp[n - 1], dp[n - 2]);
	}
	// ========================================================

	/**
	 * ========================= Space Optimized ===========================
	 */
	public int minCostClimbingStairs(int[] cost) {
		int n = cost.length;
		int curr = Integer.MAX_VALUE;

		int prev1 = cost[1];
		int prev2 = cost[0];

		for (int i = 2; i <= n; i++) {
			curr = (i == n ? 0 : cost[i]) + Math.min(prev2, prev1);
			prev2 = prev1;
			prev1 = curr;
		}

		return Math.min(prev1, prev2);
	}
}
