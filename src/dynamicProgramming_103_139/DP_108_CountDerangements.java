package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/count-derangements_873861?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 108
 */
public class DP_108_CountDerangements {
	private static long mod = (long) Math.pow(10, 9) + 7;

	private static long getDearrangements(int n, long dp[]) {
		if (n == 1 || n == 2) {
			return n - 1;
		}

		if (dp[n] != -1)
			return dp[n];

		long a = getDearrangements(n - 1, dp) % mod;
		long b = getDearrangements(n - 2, dp) % mod;

		dp[n] = ((n - 1) * (a + b)) % mod;
		return dp[n];
	}

	public static long countDerangements(int n) {
		long dp[] = new long[n + 1];
		Arrays.fill(dp, -1);
		return getDearrangements(n, dp);
	}
}
