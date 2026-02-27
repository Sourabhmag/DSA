package dynamicProgramming_103_139;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/number-of-ways_3755252?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * video 111
 */
public class DP_111_CombinationSumIV_111 {
	
	/*
	 * Approach 1 - memoization
	 * TC = O(n*t)
	 * SC = O(t)
	 */
	private static int memo(int num[], int tar, int dp[]) {
		if (tar == 0) {
			return 1;
		}

		if (tar < 0) {
			return 0;
		}

		if (dp[tar] != -1)
			return dp[tar];
		int sum = 0;
		for (int i = 0; i < num.length; i++) {
			sum += memo(num, tar - num[i], dp);
		}

		dp[tar] = sum;
		return sum;
	}

	/*
	 * Approach 2 - Tabulation
	 * TC = O(n*t)
	 * SC = O(t)
	 */
	public static int findWays(int num[], int tar) {
		// Write your code here..
		int dp[] = new int[tar + 1];
		dp[0] = 1;
		// Arrays.fill(dp, -1);
		// return memo(num, tar, dp);

		int target = tar;
		for (int k = 1; k <= tar; k++) {
			int sum = 0;
			for (int i = 0; i < num.length; i++) {
				if (k - num[i] >= 0) {
					sum += dp[k - num[i]];
				}
			}
			dp[k] = sum;
		}

		return dp[tar];
	}

}
