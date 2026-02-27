package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum \
 * Problem - https://www.naukri.com/code360/problems/ninja-and-the-fence_3210208?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * video 109
 */
public class DP_109_NinjaAndTheFence {
	static long mod = (long) Math.pow(10, 9) + 7;

	private static long helper(int n, int k, long dp[]) {
		if (n == 1) {
			return k;
		}

		if (n == 2) {
			return k * k;
		}

		if (dp[n] != -1)
			return dp[n];
		dp[n] = ((k - 1) * (helper(n - 1, k, dp) % mod + helper(n - 2, k, dp) % mod)) % mod;
		return dp[n];
	}

	/*
	 * Approach 1 - Memoization
	 */
	public static int numberOfWays1(int n, int k) {
		long dp[] = new long[n + 1];
		Arrays.fill(dp, -1);
		return (int) helper(n, k, dp);
	}

	/*
	 * memory optimized
	 */
	public static int numberOfWays(int n, int k) {

		long prev1 = k * k;
		long prev2 = k;

		for (int i = 3; i <= n; i++) {
			long curr = (long) ((k - 1) * (prev1 % mod + prev2 % mod)) % mod;
			prev2 = prev1;
			prev1 = curr;
		}
		return (int) prev1;
	}
}
