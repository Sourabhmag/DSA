package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * video 135
 * Problem - https://leetcode.com/problems/longest-common-subsequence/
 */
public class DP_135_LongestCommonSubsequence {
	public int subSeq(String txt1, String txt2, int i, int j, int dp[][]) {
		if (i >= txt1.length() || j >= txt2.length()) {
			return 0;
		}

		if (dp[i][j] != -1)
			return dp[i][j];
		if (txt1.charAt(i) == txt2.charAt(j)) {
			dp[i][j] = 1 + subSeq(txt1, txt2, i + 1, j + 1, dp);
		} else {
			int a = subSeq(txt1, txt2, i + 1, j, dp);
			int b = subSeq(txt1, txt2, i, j + 1, dp);
			dp[i][j] = (int) Math.max(a, b);
		}
		return dp[i][j];
	}

	public int longestCommonSubsequence(String text1, String text2) {
		int dp[][] = new int[text1.length()][];
		for (int i = 0; i < text1.length(); i++) {
			dp[i] = new int[text2.length()];
			Arrays.fill(dp[i], -1);
		}
		int res = subSeq(text1, text2, 0, 0, dp);
		return res;
	}
}
