package binarySearch;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/aggressive-cows_1082559?source=youtube&campaign=love_babbar_codestudio2&utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_codestudio2
 * Sample Input 1 :
 * 6 4
 * 0 3 4 7 10 9
 * Sample Output 1 :
 * 3
 * Explanation to Sample Input 1 :
 * The maximum possible minimum distance between any two cows will be 3 when 4 cows are placed at positions 
 * {0, 3, 7, 10}. Here distance between cows are 3, 4 and 3 respectively.
 * 
 * Video 15
 */
public class AggressiveCows {
	public static boolean isPossible(long mid, int[] time, int n) {
		int cowCount = 1;
		int lastPlaced = time[0];

		for (int i = 1; i < time.length; i++) {
			if (time[i] - lastPlaced >= mid) {
				cowCount++;
				if (cowCount == n) {
					return true;
				}
				lastPlaced = time[i];
			}
		}

		return false;
	}

	public static int aggressiveCows(int[] stalls, int k) {

		Arrays.sort(stalls);

		int start = 0;
		int end = stalls[stalls.length - 1];
		int mid = start + (end - start) / 2;
		int ans = 0;
		while (start <= end) {
			if (isPossible(mid, stalls, k)) {
				ans = mid;
				start = mid + 1;
			} else {
				end = mid - 1;
			}
			mid = start + (end - start) / 2;
		}
		return ans;
	}
}
