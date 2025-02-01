package binarySearch;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/ayush-and-ninja-test_1097574?source=youtube&campaign=love_babbar_codestudio2&utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_codestudio2
 * Sample Input 1:
 * 1
 * 3 5
 * 1 2 2 3 1
 * Sample Output 1:
 * 4
 * Explanation of sample input 1:
 * The ayush will read the chapter as follows,
 * Day 1 : 1 , 2         Time required : 3
 * Day 2 : 3             Time required : 2
 * Day 3 : 4 , 5         Time required : 4
 * So the maximum time in a day is 4.
 * 
 * Video 15
 */
public class AllocateBooks {
	public static boolean isPossible(long mid, int[] time, int n) {
		long sumChapters = 0;
		int days = 1;

		for (int i = 0; i < time.length; i++) {
			if (sumChapters + time[i] <= mid) {
				sumChapters += time[i];
			} else {
				days++;
				if (days > n || time[i] > mid) {
					return false;
				}
				sumChapters = time[i];
			}
		}

		return true;
	}

	public static long ayushGivesNinjatest(int n, int m, int[] time) {
		long sum = 0;
		for (int num : time) {
			sum += num;
		}

		long start = 0;
		long end = sum;
		long mid = start + (end - start) / 2;
		long ans = 0;
		while (start <= end) {
			if (isPossible(mid, time, n)) {
				ans = mid;
				end = mid - 1;
			} else {
				start = mid + 1;
			}
			mid = start + (end - start) / 2;
		}
		return ans;
	}
}
