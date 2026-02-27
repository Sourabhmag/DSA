package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Video - 139
 * Problem - https://leetcode.com/problems/wildcard-matching/
 */
public class DP_139_WildCardMatching {
	private int match(String s, String p, int i, int j, int dp[][]) {
		if (i < 0 && j < 0) {
			return 1;
		}

		if (i >= 0 && j < 0) {
			return 0;
		}

		if (i < 0 && j >= 0) {
			for (int val = 0; val <= j; val++) {
				if (p.charAt(val) != '*') {
					return 0;
				}
			}
			return 1;
		}

		if (dp[i][j] != -1) {
			return dp[i][j];
		}

		boolean res = false;
		if (s.charAt(i) == p.charAt(j) || p.charAt(j) == '?') {
			res = res || (match(s, p, i - 1, j - 1, dp) == 1 ? true : false);
		} else if (p.charAt(j) == '*') {
			boolean res1 = (match(s, p, i - 1, j, dp) == 1 ? true : false);
			boolean res2 = (match(s, p, i, j - 1, dp) == 1 ? true : false);
			res = res || res1 || res2;
		}

		return dp[i][j] = res ? 1 : 0;
	}

	public boolean isMatch(String s, String p) {
		int m = s.length();
		int n = p.length();

		int dp[][] = new int[m][n];
		for (int i = 0; i < m; i++) {
			Arrays.fill(dp[i], -1);
		}

		return match(s, p, m - 1, n - 1, dp) == 1 ? true : false;
	}
}
