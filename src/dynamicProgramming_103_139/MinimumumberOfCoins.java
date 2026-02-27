package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/minimum-elements_3843091?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 104
 */
public class MinimumumberOfCoins {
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
