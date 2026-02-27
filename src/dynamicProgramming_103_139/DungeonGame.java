package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/dungeon-game/
 */
public class DungeonGame {
	public int helper(int[][] dungeon, int i, int j, int dp[][]) {

		if (i >= dungeon.length || j >= dungeon[0].length) {
			return Integer.MAX_VALUE;
		}

		if (i == dungeon.length - 1 && j == dungeon[0].length - 1) {
			return (int) Math.max(1, 1 - dungeon[i][j]);
		}
		if (dp[i][j] != -1)
			return dp[i][j];
		int down = helper(dungeon, i + 1, j, dp);
		int right = helper(dungeon, i, j + 1, dp);
		int minValue = (int) Math.min(down, right) - dungeon[i][j];
		dp[i][j] = Math.max(1, minValue);
		return dp[i][j];
	}

	public int calculateMinimumHP(int[][] dungeon) {
		int m = dungeon.length;
		int n = dungeon[0].length;
		int dp[][] = new int[m][];
		for (int i = 0; i < m; i++) {
			dp[i] = new int[n];
			Arrays.fill(dp[i], -1);
		}
		return helper(dungeon, 0, 0, dp);
	}
}
