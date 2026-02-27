package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/minimum-path-sum/
 */
public class MinimumPathSum {
	int helper(int[][] input, int row, int col, int i, int j, int dp[][]) {

		if (i == row - 1 && j == col - 1)
			return input[i][j];
		if (i >= row || j >= col)
			return Integer.MAX_VALUE;

		if (dp[i][j] != -1)
			return dp[i][j];

		int down = helper(input, row, col, i + 1, j, dp);
		int right = helper(input, row, col, i, j + 1, dp);

		dp[i][j] = input[i][j] + Math.min(down, right);
		return dp[i][j];
	}

	public int minPathSum(int[][] grid) {
		int row = grid.length;
		int col = grid[0].length;

		int dp[][] = new int[row][col];
		for (int i = 0; i < row; i++) {
			Arrays.fill(dp[i], -1);
		}
		return helper(grid, row, col, 0, 0, dp);
	}
}
