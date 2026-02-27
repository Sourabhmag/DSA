package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Video 132
 * Problem - https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/description/
 */
public class DP_132_BestTimeToBuyAndSellStock_3 {
	private int profit(int pric[], int i, int buy, int count, int dp[][][]) {
		if (i >= pric.length || count == 2) {
			return 0;
		}

		if (dp[i][buy][count] != -1)
			return dp[i][buy][count];

		int ans = 0;
		if (buy == 0) {
			ans = Math.max(ans, -pric[i] + profit(pric, i + 1, 1, count, dp));
			ans = Math.max(ans, profit(pric, i + 1, buy, count, dp));
		}

		if (buy == 1) {
			ans = Math.max(ans, pric[i] + profit(pric, i + 1, 0, count + 1, dp));
			ans = Math.max(ans, profit(pric, i + 1, buy, count, dp));
		}

		dp[i][buy][count] = ans;
		return ans;
	}

	public int maxProfit(int[] prices) {
		int n = prices.length;
		int dp[][][] = new int[n][][];
		for (int i = 0; i < n; i++) {
			dp[i] = new int[2][];
			for (int j = 0; j < 2; j++) {
				dp[i][j] = new int[2];
				Arrays.fill(dp[i][j], -1);
			}
		}
		return profit(prices, 0, 0, 0, dp);
	}
}
