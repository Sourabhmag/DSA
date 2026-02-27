package dynamicProgramming_103_139;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/unique-paths/
 */
public class UniquePath {
	int[][] dp;
	int m, n;

	public int getPaths(int i, int j) {
		if (dp[i][j] != 0)
			return dp[i][j];

		if (i == m - 1 && j == n - 1) {
			return 1;
		}
		int sum = 0;
		if (j < n - 1) {
			sum += getPaths(i, j + 1);
		}

		if (i < m - 1) {
			sum += getPaths(i + 1, j);
		}
		return dp[i][j] = sum;
	}

	public int uniquePaths(int m, int n) {
		this.m = m;
		this.n = n;
		dp = new int[m][n];
		return getPaths(0, 0);
	}
}
