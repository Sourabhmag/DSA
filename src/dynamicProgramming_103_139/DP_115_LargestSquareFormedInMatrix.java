package dynamicProgramming_103_139;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/largest-square-formed-in-a-matrix0806/1
 * Video 115
 */
public class DP_115_LargestSquareFormedInMatrix {
	static int max;

	/*
	 * Approach 1 - Memoization
	 * TC - m*n;
	 * SC = m*n;
	 */
	static int memoization(int mat[][], int i, int j, int dp[][]) {
		if (i >= mat.length || j >= mat[0].length) {
			return 0;
		}

		if (dp[i][j] != -1)
			return dp[i][j];

		int right = memoization(mat, i, j + 1, dp);
		int down = memoization(mat, i + 1, j, dp);
		int diagonal = memoization(mat, i + 1, j + 1, dp);

		if (mat[i][j] == 1) {
			int ans = 1 + Math.min(right, Math.min(down, diagonal));
			max = Math.max(max, ans);
			dp[i][j] = ans;
			return ans;
		} else {
			dp[i][j] = 0;
			return 0;
		}
	}

	/*
	 * Approach 2 - tabulation
	 * TC - m*n;
	 * SC = m*n;
	 */
	static int tabulation(int mat[][]) {
		int m = mat.length;
		int n = mat[0].length;
		int dp[][] = new int[m + 1][n + 1];

		for (int i = m - 1; i >= 0; i--) {
			for (int j = n - 1; j >= 0; j--) {
				int right = dp[i][j + 1];
				int down = dp[i + 1][j];
				int diagonal = dp[i + 1][j + 1];

				if (mat[i][j] == 1) {
					int ans = 1 + Math.min(right, Math.min(down, diagonal));
					max = Math.max(max, ans);
					dp[i][j] = ans;
				}
			}
		}
		return max;
	}

	/*
	 * Approach 3 - spaceOptimized
	 * TC - m*n;
	 * SC = m;
	 */
	static int spaceOptimized(int mat[][]) {
		int m = mat.length;
		int n = mat[0].length;
		max = 0;
		int curr[] = new int[n + 1];
		int next[] = new int[n + 1];
		for (int i = m - 1; i >= 0; i--) {
			for (int j = n - 1; j >= 0; j--) {
				int right = curr[j + 1];
				int down = next[j];
				int diagonal = next[j + 1];

				if (mat[i][j] == 1) {
					int ans = 1 + Math.min(right, Math.min(down, diagonal));
					max = Math.max(max, ans);
					curr[j] = ans;
				}
			}
			next = curr;
			curr = new int[n + 1];
		}
		return max;
	}

	/*
	 * Approach 4 - most space optimized
	 * TC - m*n;
	 * SC = 1;
	 */
	static int maxSquare(int mat[][]) {
		int m = mat.length;
		int n = mat[0].length;
		max = 0;
		for (int i = m - 1; i >= 0; i--) {
			for (int j = n - 1; j >= 0; j--) {
				if (mat[i][j] == 1) {
					if (i < m - 1 && j < n - 1) {
						mat[i][j] = 1 + Math.min(mat[i + 1][j], Math.min(mat[i][j + 1], mat[i + 1][j + 1]));
					}
					max = Math.max(max, mat[i][j]);
				}
			}
		}
		return max;
	}
}
