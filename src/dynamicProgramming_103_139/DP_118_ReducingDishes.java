package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/reducing-dishes/
 * Video - 118
 */
public class DP_118_ReducingDishes {
	
	/*
	 * Approach 1 = Memoization
	 * TC = O(n2)
	 * SC = O(n2)
	 */
	private int memoization(int sat[], int i, int cnt, int dp[][]) {

		if (i >= sat.length) {
			return 0;
		}

		if (dp[i][cnt] != -1)
			return dp[i][cnt];
		int taken = (sat[i] * cnt) + memoization(sat, i + 1, cnt + 1, dp);
		int skip = memoization(sat, i + 1, cnt, dp);

		dp[i][cnt] = Math.max(taken, skip);
		return dp[i][cnt];
	}

	/*
	 * Approach 2 = Tabulation
	 * TC = O(n2)
	 * SC = O(n2)
	 */
	public int tabulation(int[] sat) {
		// Arrays.sort(sat);
		// int n = sat.length;
		// int dp[][] = new int[n][];
		// for(int i=0; i<n; i++){
		// dp[i] = new int[n+1];
		// Arrays.fill(dp[i], -1);
		// }
		// return helper(sat, 0, 1, dp);

		int n = sat.length;
		int dp[][] = new int[n + 1][n + 1];
		Arrays.sort(sat);

		for (int i = n - 1; i >= 0; i--) {
			for (int cnt = i; cnt >= 0; cnt--) {
				int taken = (sat[i] * (cnt + 1)) + dp[i + 1][cnt + 1];
				int skip = dp[i + 1][cnt];

				dp[i][cnt] = Math.max(taken, skip);
			}
		}
		return dp[0][0];
	}

	/*
	 * Approach 3 = Space optimized
	 * TC = O(n2)
	 * SC = O(n)
	 */
	public int maxSatisfaction(int[] sat) {

		int n = sat.length;
		int curr[] = new int[n + 1];
		int next[] = new int[n + 1];
		Arrays.sort(sat);

		for (int i = n - 1; i >= 0; i--) {
			for (int cnt = i; cnt >= 0; cnt--) {
				int taken = (sat[i] * (cnt + 1)) + next[cnt + 1];
				int skip = next[cnt];

				curr[cnt] = Math.max(taken, skip);
			}
			next = curr;
			curr = new int[n + 1];
		}
		return next[0];
	}
}
