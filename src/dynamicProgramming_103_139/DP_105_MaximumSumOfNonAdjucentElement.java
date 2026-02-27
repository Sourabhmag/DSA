package dynamicProgramming_103_139;

import java.util.ArrayList;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/maximum-sum-of-non-adjacent-elements_843261?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 105
 */
public class DP_105_MaximumSumOfNonAdjucentElement {
	private static int memoization(ArrayList<Integer> nums, int i, int dp[]) {
		if (i >= nums.size()) {
			return 0;
		}

		if (dp[i] != -1)
			return dp[i];
		int taken = nums.get(i) + memoization(nums, i + 2, dp);
		int skip = memoization(nums, i + 1, dp);

		dp[i] = Math.max(taken, skip);
		return dp[i];
	}

	public static int maximumNonAdjacentSum(ArrayList<Integer> nums) {
		int prev1 = nums.get(0);
		int prev2 = 0;
		for (int i = 1; i < nums.size(); i++) {
			int incl = nums.get(i) + prev2;
			int exc = prev1;
			prev2 = prev1;
			prev1 = Math.max(incl, exc);
		}
		return prev1;
	}
}
