package greedy;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/activity-selection-1587115620/1
 */
public class ActivitySelection {
	public int activitySelection(int[] start, int[] finish) {
		int n = start.length;
		int job[][] = new int[n][2];

		for (int i = 0; i < n; i++) {
			job[i][0] = start[i];
			job[i][1] = finish[i];
		}

		Arrays.sort(job, (a, b) -> Integer.compare(a[1], b[1]));

		int end = -1;
		int count = 0;

		for (int i = 0; i < n; i++) {
			if (end < job[i][0]) {
				count++;
				end = job[i][1];
			}
		}
		return count;

	}
}
