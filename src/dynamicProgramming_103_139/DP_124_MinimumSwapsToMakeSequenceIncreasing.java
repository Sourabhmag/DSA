package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * video - 124
 * Problem - https://leetcode.com/problems/minimum-swaps-to-make-sequences-increasing/
 */
public class DP_124_MinimumSwapsToMakeSequenceIncreasing {
	private int helper(int nums1[], int nums2[], int i, int dp[][], int isSwap) {
		if (i >= nums1.length) {
			return 0;
		}

		if (dp[i][isSwap] != -1)
			return dp[i][isSwap];

		int prev1 = -1;
		int prev2 = -1;
		if (i != 0 && isSwap == 0) {
			prev1 = nums1[i - 1];
			prev2 = nums2[i - 1];
		} else if (i != 0 && isSwap == 1) {
			prev2 = nums1[i - 1];
			prev1 = nums2[i - 1];
		}

		int ans = Integer.MAX_VALUE;
		if (nums1[i] > prev1 && nums2[i] > prev2) {
			ans = helper(nums1, nums2, i + 1, dp, 0);
		}

		if (nums1[i] > prev2 && nums2[i] > prev1) {
			ans = Math.min(ans, 1 + helper(nums1, nums2, i + 1, dp, 1));
		}

		dp[i][isSwap] = ans;
		return ans;
	}

	public int minSwap(int[] nums1, int[] nums2) {
		int dp[][] = new int[nums1.length][];
		for (int i = 0; i < nums1.length; i++) {
			dp[i] = new int[2];
			Arrays.fill(dp[i], -1);
		}
		return helper(nums1, nums2, 0, dp, 0);
	}
}
