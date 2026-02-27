package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Video 129
 * Problem - https://leetcode.com/problems/minimum-cost-tree-from-leaf-values/
 */
public class DP_129_MinimumCostTreeFromLeafValues {
	private int[][] maxi;

	private int helper(int arr[], int start, int end, int dp[][]) {
		if (end == start) {
			return 0;
		}

		if (dp[start][end] != -1)
			return dp[start][end];

		int min = Integer.MAX_VALUE;
		for (int i = start; i < end; i++) {
			min = Math.min(min,
					maxi[start][i] * maxi[i + 1][end] + helper(arr, start, i, dp) + helper(arr, i + 1, end, dp));
		}
		dp[start][end] = min;
		return min;
	}

	private void intervalMax(int[] arr) {
		int n = arr.length;
		maxi = new int[n][n];

		for (int i = 0; i < n; i++) {
			maxi[i][i] = arr[i];
			for (int j = i + 1; j < n; j++) {
				maxi[i][j] = Math.max(maxi[i][j - 1], arr[j]);
			}
		}
	}

	public int mctFromLeafValues(int[] arr) {
		intervalMax(arr);
		int n = arr.length;
		int dp[][] = new int[n][];

		for (int i = 0; i < n; i++) {
			dp[i] = new int[n];
			Arrays.fill(dp[i], -1);
		}
		return helper(arr, 0, n - 1, dp);
	}
}
