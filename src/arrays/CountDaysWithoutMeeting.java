package arrays;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/count-days-without-meetings/
 */
public class CountDaysWithoutMeeting {
	public int countDays(int days, int[][] meetings) {
		Arrays.sort(meetings, (a, b) -> Integer.compare(a[0], b[0]));

		int count = 0;
		int prevEnd = 0;

		for (int[] meeting : meetings) {
			int start = meeting[0];
			int end = meeting[1];

			if (start > prevEnd + 1) {
				count += (start - prevEnd - 1);
			}

			prevEnd = Math.max(prevEnd, end);
		}

		if (prevEnd < days) {
			count += (days - prevEnd);
		}

		return count;
	}
}
