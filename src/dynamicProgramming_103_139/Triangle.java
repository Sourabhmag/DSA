package dynamicProgramming_103_139;

import java.util.Arrays;
import java.util.List;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/triangle/
 */
public class Triangle {
	private int helper(List<List<Integer>> input, int row, int col, int dp[][]) {
		if (row >= input.size()) {
			return 0;
		}

		if (col >= input.get(row).size()) {
			return 0;
		}

		if (dp[row][col] != -1)
			return dp[row][col];
		int num = input.get(row).get(col);
		dp[row][col] = Math.min(num + helper(input, row + 1, col, dp), num + helper(input, row + 1, col + 1, dp));
		return dp[row][col];
	}

	public int minimumTotal(List<List<Integer>> input) {
		int rows = input.size();
		int dp[][] = new int[rows][];

		for (int i = 0; i < rows; i++) {
			int cols = input.get(i).size();
			dp[i] = new int[cols];
			Arrays.fill(dp[i], -1);
		}

		helper(input, 0, 0, dp);
		return dp[0][0];
	}
}
