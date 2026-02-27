package dynamicProgramming_103_139;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/dice-throw5349/1
 * Video 122
 */
public class DP_122_DiceThrow {
	static int helper(int m, int n, int x, int dp[][]) {
		if (n == 0 && x == 0) {
			return 1;
		}

		if (n == 0 || x < 0) {
			return 0;
		}

		if (dp[n][x] != -1)
			return dp[n][x];
		int res = 0;
		for (int i = 1; i <= m; i++) {
			res += helper(m, n - 1, x - i, dp);
		}

		dp[n][x] = res;
		return res;
	}

	static int noOfWays(int m, int n, int x) {
		int prev[] = new int[x + 1];
		int curr[] = new int[x + 1];
		// for(int i=0; i<=n; i++){
		// dp[i] = new int[x+1];
		// Arrays.fill(dp[i], -1);
		// }
		// return helper(m, n, x, dp);
		prev[0] = 1;
		for (int j = 1; j <= n; j++) {
			for (int k = 1; k <= x; k++) {
				int res = 0;
				for (int i = 1; i <= m; i++) {
					res += (k - i >= 0 ? prev[k - i] : 0);
				}
				curr[k] = res;
			}
			prev = curr;
			curr = new int[x + 1];
		}
		return prev[x];
	}
}
