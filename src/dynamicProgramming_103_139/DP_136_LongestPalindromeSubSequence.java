package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Video - 136
 * Problem - https://leetcode.com/problems/longest-palindromic-subsequence/
 */
public class DP_136_LongestPalindromeSubSequence {
	private int longestCommonSubsequence(String str1, String str2, int i, int j, int dp[][]) {
		if (i >= str1.length() || j >= str2.length()) {
			return 0;
		}

		if (dp[i][j] != -1)
			return dp[i][j];

		int ans = 0;
		if (str1.charAt(i) == str2.charAt(j)) {
			ans = Math.max(ans, 1 + longestCommonSubsequence(str1, str2, i + 1, j + 1, dp));
		}

		ans = Math.max(ans, longestCommonSubsequence(str1, str2, i + 1, j, dp));
		ans = Math.max(ans, longestCommonSubsequence(str1, str2, i, j + 1, dp));

		return dp[i][j] = ans;
	}

	public int longestPalindromeSubseq(String s) {

		int n = s.length();
		int dp[][] = new int[n][];

		for (int i = 0; i < n; i++) {
			dp[i] = new int[n];
			Arrays.fill(dp[i], -1);
		}

		return longestCommonSubsequence(s, new StringBuilder(s).reverse().toString(), 0, 0, dp);

	}
}
