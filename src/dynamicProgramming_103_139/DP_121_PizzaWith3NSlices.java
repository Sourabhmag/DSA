package dynamicProgramming_103_139;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/pizza-with-3n-slices/
 * Video 121
 */
public class DP_121_PizzaWith3NSlices {
	private int helper(int nums[], int i, int dp[][], int lastIndex, int n) {
		if (i > lastIndex || n <= 0) {
			return 0;
		}

		if (dp[i][n - 1] != -1)
			return dp[i][n - 1];
		int take = nums[i] + helper(nums, i + 2, dp, lastIndex, n - 1);
		int skip = helper(nums, i + 1, dp, lastIndex, n);

		dp[i][n - 1] = Math.max(take, skip);
		return dp[i][n - 1];
	}

	public int maxSizeSlices(int[] slices) {
		int n = slices.length;
		int dp[][] = new int[n + 2][n / 3 + 1];

		for (int i = n - 2; i >= 0; i--) {
			for (int k = 1; k <= n / 3; k++) {
				int take = slices[i] + dp[i + 2][k - 1];
				int skip = dp[i + 1][k];

				dp[i][k] = Math.max(take, skip);
			}
		}
		int taken = dp[0][n / 3];

		int dp2[][] = new int[n + 2][n / 3 + 1];
		for (int i = n - 1; i > 0; i--) {
			for (int k = 1; k <= n / 3; k++) {
				int take = slices[i] + dp2[i + 2][k - 1];
				int skip = dp2[i + 1][k];

				dp2[i][k] = Math.max(take, skip);
			}
		}
		int skip = dp2[1][n / 3];

		return Math.max(skip, taken);
	}
}
