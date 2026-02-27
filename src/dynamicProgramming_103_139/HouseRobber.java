package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/house-robber/?ref=bosscoder-academy-2.ghost.io
 */
public class HouseRobber {
	public int rob(int[] nums) {
		int n = nums.length;
		int[] dp = new int[n];
		Arrays.fill(dp, -1);
		return helper(nums, 0, n, dp);
	}

	/*
	 * Approach 1 - memoization
	 */
	public int helper(int[] nums, int i, int n, int[] dp) {
		if (i >= n)
			return 0;

		if (dp[i] != -1)
			return dp[i];

		int take = nums[i] + helper(nums, i + 2, n, dp);
		int skip = helper(nums, i + 1, n, dp);

		dp[i] = Math.max(take, skip);
		return dp[i];
	}
	
	/*
	 * Approach 2 - memory optimized
	 */
	public static int maxMoneyLooted(int[] houses) {
		int n = houses.length;
		int prev1 = houses[0];
		int prev2 = 0;
		for(int i=1; i<n; i++){
			int taken = houses[i] + prev2;
			int skip = prev1;
			prev2 = prev1;
			prev1 = Math.max(taken, skip);
		}
		return prev1;
	}
}
