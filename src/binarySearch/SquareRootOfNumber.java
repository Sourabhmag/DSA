package binarySearch;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/square-root_893351?source=youtube&campaign=love_babbar_codestudio2&utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_codestudio2
 * Input: ‘n’ = 7
 * Output: 2
 * Explanation:
 * 		The square root of the number 7 lies between 2 and 3, so the floor value is 2.
 * Video 14
 */
public class SquareRootOfNumber {
	public static int sqrtN(long N) {
		if (N == 0 || N == 1) {
			return (int) N;
		}

		long start = 0;
		long end = N - 1;
		long result = 0;
		while (start <= end) {
			long mid = start + (end - start) / 2;
			if (mid * mid == N) {
				return (int) mid;
			} else if (mid * mid < N) {
				start = mid + 1;
				if (result * result < mid * mid) {
					result = mid;
				}
			} else {
				end = mid - 1;
			}
		}
		return (int) result;
	}
}
