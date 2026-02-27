package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/minimum-sideway-jumps/description/
 * Video 117
 */
public class DP_117_MinimumSizeWayJumps {
	/*
	 * Approach 1 - Memoization 
	 * TC - O(n) 
	 * SC - O(n2)
	 */
	private int memoization(int ob[], int i, int line, int dp[][]) {
		if (i >= ob.length - 1) {
			return 0;
		}

		if (dp[i][line] != -1)
			return dp[i][line];
		int ans = 0;
		if (i + 1 < ob.length && ob[i + 1] != line) {
			ans = memoization(ob, i + 1, line, dp);
		} else {
			int a = Integer.MAX_VALUE;
			for (int j = 1; j <= 3; j++) {
				if (line != j && ob[i] != j) {
					a = Math.min(a, 1 + memoization(ob, i, j, dp));
				}
			}
			ans = a;
		}
		dp[i][line] = ans;
		return ans;

	}

	/*
	 * Approach 2 - Tabulation 
	 * TC - O(n) 
	 * SC - O(n2)
	 */
	public int tabulation(int[] ob) {
		int n = ob.length;
		int dp[][] = new int[n][];
		for (int i = 0; i < n; i++) {
			dp[i] = new int[4];
			Arrays.fill(dp[i], (int) 1e9);
		}

		for (int i = 0; i < 4; i++) {
			dp[n - 1][i] = 0;
		}

		// return helper(obstacles, 0,2, dp);

		for (int i = n - 2; i >= 0; i--) {
			for (int lane = 1; lane < 4; lane++) {
				if (i + 1 < ob.length && ob[i + 1] != lane) {
					dp[i][lane] = dp[i + 1][lane];
				} else {
					int ans = Integer.MAX_VALUE;
					for (int j = 1; j <= 3; j++) {
						if (lane != j && ob[i] != j) {
							ans = Math.min(ans, 1 + dp[i + 1][j]);
						}
					}
					dp[i][lane] = ans;
				}
			}
		}
		return Math.min(dp[0][2], Math.min(1 + dp[0][1], 1 + dp[0][3]));
	}

	/*
	 * Approach 3 - Memory Optimized 
	 * TC - O(n) 
	 * SC - O(n)
	 */
	public int minSideJumps(int[] ob) {
		int n = ob.length;
		int curr[] = new int[4];
		int next[] = new int[4];

		for (int i = n - 2; i >= 0; i--) {
			for (int lane = 1; lane < 4; lane++) {
				if (i + 1 < ob.length && ob[i + 1] != lane) {
					curr[lane] = next[lane];
				} else {
					int ans = Integer.MAX_VALUE;
					for (int j = 1; j <= 3; j++) {
						if (lane != j && ob[i] != j) {
							ans = Math.min(ans, 1 + next[j]);
						}
					}
					curr[lane] = ans;
				}
			}
			next = curr;
			curr = new int[4];
		}
		return Math.min(next[2], Math.min(1 + next[1], 1 + next[3]));
	}
}
