package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Video - 137
 * Problem - https://leetcode.com/problems/edit-distance/
 */
public class DP_137_EditDistance {
	public int dist(String word1, String word2, int i, int j, int dp[][]) {

		if (i == word1.length()) {
			return word2.length() - j;
		}

		if (j == word2.length()) {
			return word1.length() - i;
		}

		if (dp[i][j] != -1)
			return dp[i][j];

		int val = Integer.MAX_VALUE;

		if (word1.charAt(i) == word2.charAt(j)) {
			val = dist(word1, word2, i + 1, j + 1, dp);
		} else {
			int replace = 1 + dist(word1, word2, i + 1, j + 1, dp);
			int insert = 1 + dist(word1, word2, i, j + 1, dp);
			int delete = 1 + dist(word1, word2, i + 1, j, dp);
			val = Math.min(delete, Math.min(replace, insert));
		}

		return dp[i][j] = val;
	}

	public int minDistance(String word1, String word2) {
		int m = word1.length();
		int n = word2.length();

		int dp[][] = new int[m][n];
		for (int i = 0; i < m; i++) {
			Arrays.fill(dp[i], -1);
		}

		return dist(word1, word2, 0, 0, dp);
	}
}
