package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum Problem -
 *         https://www.naukri.com/code360/problems/house-robber_839733?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar
 *         Video 106
 */
public class DP_106_HouseRobber_2 {
	private int helper(int nums[], int i, int isFirst, int dp[][]) {
		if (i >= nums.length) {
			return 0;
		}

		if (i == nums.length - 1) {
			if (isFirst == 1) {
				return 0;
			} else {
				return nums[i];
			}
		}

		if (dp[i][isFirst] != -1)
			return dp[i][isFirst];
		if (i == 0) {
			int take = nums[i] + helper(nums, i + 2, 1, dp);
			int skip = helper(nums, i + 1, 0, dp);

			dp[i][isFirst] = Math.max(take, skip);
			return dp[i][isFirst];
		} else {
			int take = nums[i] + helper(nums, i + 2, isFirst, dp);
			int skip = helper(nums, i + 1, isFirst, dp);

			dp[i][isFirst] = Math.max(take, skip);
			return dp[i][isFirst];
		}
	}

	public int rob(int[] nums) {
		int n = nums.length;
		int dp[][] = new int[n][];
		for (int i = 0; i < n; i++) {
			dp[i] = new int[2];
			Arrays.fill(dp[i], -1);
		}

		return helper(nums, 0, 0, dp);
	}
}
