package dynamicProgramming_103_139;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/minimum-coins_2180776?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=SUBMISSION
 * Video 114
 */
public class DP_113_NinjasTrip {
	/*
	 * Approach 1 - Memoization
	 */
	private static int getMinCoin(int i, int days[], int cost[], int dp[]) {
		if (i >= days.length) {
			return 0;
		}

		if (dp[i] != -1)
			return dp[i];
		int option1 = cost[0] + getMinCoin(i + 1, days, cost, dp);

		int j;
		for (j = i; j < days.length && days[j] < days[i] + 7; j++)
			;

		int option2 = cost[1] + getMinCoin(j, days, cost, dp);

		for (j = i; j < days.length && days[j] < days[i] + 30; j++)
			;

		int option3 = cost[2] + getMinCoin(j, days, cost, dp);

		dp[i] = Math.min(option1, Math.min(option2, option3));
		return dp[i];
	}

	/*
	 * Approach 2 - Tabulation
	 */
	public static int minimumCoins(int n, int[] days, int[] cost) {
		int dp[] = new int[n + 1];
		Arrays.fill(dp, Integer.MAX_VALUE);
		dp[n] = 0;

		// return getMinCoin(0, days, cost, dp);
		// Write your code here

		for (int i = n - 1; i >= 0; i--) {
			int option1 = cost[0] + dp[i + 1];
			int j;
			for (j = i; j < n && days[j] < days[i] + 7; j++)
				;

			int option2 = cost[1] + dp[j];

			for (j = i; j < n && days[j] < days[i] + 30; j++)
				;

			int option3 = cost[2] + dp[j];

			dp[i] = Math.min(option1, Math.min(option2, option3));
		}
		return dp[0];
	}

	/*
	 * Approach 3 - Space optimized O(1)
	 */
	public static int minimumCoins2(int n, int[] days, int[] cost) {
		int ans = 0;
		Queue<Pair> month = new LinkedList<>();
		Queue<Pair> week = new LinkedList<>();

		for (int day : days) {

			while (!month.isEmpty() && month.peek().day + 30 <= day) {
				month.poll();
			}

			while (!week.isEmpty() && week.peek().day + 7 <= day) {
				week.poll();
			}

			month.offer(new Pair(day, ans + cost[2]));
			week.offer(new Pair(day, ans + cost[1]));

			ans = Math.min(ans + cost[0], Math.min(month.peek().cost, week.peek().cost));
		}
		return ans;
	}

	static class Pair {
		int day;
		int cost;

		public Pair(int day, int cost) {
			this.day = day;
			this.cost = cost;
		}
	}

}
