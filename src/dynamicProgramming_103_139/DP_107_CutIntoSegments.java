package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/cut-into-segments_1214651?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 107
 */
public class DP_107_CutIntoSegments {
	public static int cutSegments(int n, int x, int y, int z) {
		int dp[] = new int[n + 1];
		Arrays.fill(dp, Integer.MIN_VALUE);
		dp[0] = 0;

		for (int i = 1; i <= n; i++) {
			int a = 1 + ((i - x) < 0 ? Integer.MIN_VALUE : dp[i - x]);
			int b = 1 + ((i - y) < 0 ? Integer.MIN_VALUE : dp[i - y]);
			int c = 1 + ((i - z) < 0 ? Integer.MIN_VALUE : dp[i - z]);

			dp[i] = Math.max(a, Math.max(b, c));
		}
		return dp[n] > 0 ? dp[n] : 0;
	}
}
