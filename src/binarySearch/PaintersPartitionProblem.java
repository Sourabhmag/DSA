package binarySearch;

import java.util.ArrayList;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/painter's-partition-problem_1089557?source=youtube&campaign=love_babbar_codestudio2&utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_codestudio2
 * Example :
 * Input: arr = [2, 1, 5, 6, 2, 3], k = 2
 * Output: 11
 * Explanation:
 * 			First painter can paint boards 1 to 3 in 8 units of time and the second painter can paint 
 * 			boards 4-6 in 11 units of time. Thus both painters will paint all the boards in max(8,11) = 11 
 * 			units of time. It can be shown that all the boards can't be painted in less than 11 units of time.
 * 
 * Video 15
 */
public class PaintersPartitionProblem {
	public static boolean isPossible(ArrayList<Integer> boards, int k, int mid) {
		int painterCount = 1;
		int boardsPainted = 0;
		for (int board : boards) {
			if (boardsPainted + board <= mid) {
				boardsPainted += board;
			} else {
				painterCount++;
				if (painterCount > k || board > mid) {
					return false;
				}
				boardsPainted = board;
			}
		}
		return true;
	}

	public static int findLargestMinDistance(ArrayList<Integer> boards, int k) {
		int sum = boards.stream().reduce(0, Integer::sum);
		int start = 0;
		int end = sum;
		int ans = -1;

		while (start <= end) {
			int mid = start + (end - start) / 2;
			if (isPossible(boards, k, mid)) {
				ans = mid;
				end = mid - 1;
			} else {
				start = mid + 1;
			}
		}
		return ans;
	}
}
