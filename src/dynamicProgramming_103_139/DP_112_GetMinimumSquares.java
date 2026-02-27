package dynamicProgramming_103_139;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/get-minimum-squares0538/1
 * Video 112
 */
public class DP_112_GetMinimumSquares {
	/*
	 * Approach 1 - Memoization
	 */
	private int getSquare(int n, int dp[]) {
		if (n == 0) {
			return 0;
		}

		if (dp[n] != -1)
			return dp[n];
		int ans = Integer.MAX_VALUE;
		for (int i = 1; i * i <= n; i++) {
			int temp = i * i;
			ans = Math.min(ans, 1 + getSquare(n - temp, dp));
		}

		dp[n] = ans;
		return ans;
	}

	/*
	 * Approach 2 = Tabulation
	 */
	public int MinSquares(int n) {
		int dp[] = new int[n + 1];
		// Arrays.fill(dp, -1);
		// return getSquare(n, dp);
		// dp[1] = 1;

		for (int i = 1; i <= n; i++) {
			int ans = Integer.MAX_VALUE;
			for (int j = 1; j * j <= i; j++) {
				int temp = j * j;
				if (i - temp >= 0)
					ans = Math.min(ans, 1 + dp[i - temp]);
			}
			dp[i] = ans;
		}
		// print(dp);
		return dp[n];
	}
}
