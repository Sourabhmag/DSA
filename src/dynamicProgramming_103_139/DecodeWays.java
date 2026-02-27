package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/decode-ways/
 */
public class DecodeWays {
	public int numDecodings(String s) {
		int n = s.length();
		int[] dp = new int[n + 1];
		Arrays.fill(dp, -1);
		return decode(s, 0, dp);
	}

	private int decode(String s, int i, int[] dp) {
		int n = s.length();
		if (i == n)
			return 1;
		if (s.charAt(i) == '0')
			return 0;
		if (dp[i] != -1)
			return dp[i];

		int ways = decode(s, i + 1, dp); // single digit

		if (i + 1 < n) {
			int num = (s.charAt(i) - '0') * 10 + (s.charAt(i + 1) - '0');
			if (num <= 26) {
				ways += decode(s, i + 2, dp); // two digits
			}
		}

		dp[i] = ways;
		return ways;
	}
}
