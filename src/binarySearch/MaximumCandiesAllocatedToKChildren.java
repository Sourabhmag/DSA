package binarySearch;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/maximum-candies-allocated-to-k-children/
 */
public class MaximumCandiesAllocatedToKChildren {
	public boolean isPossible(int candies[], long mid, long k) {
		long child = 0;
		for (long i : candies) {
			child += i / mid;
		}
		return child >= k;
	}

	public int maximumCandies(int[] candies, long k) {
		long sum = 0;
		for (int value : candies) {
			sum += value;
		}

		long start = 1, end = sum / k, ans = 0;
		while (start <= end) {
			long mid = start + (end - start) / 2;
			if (mid == 0)
				break;
			boolean pos = isPossible(candies, mid, k);
			if (pos) {
				ans = mid;
				start = mid + 1;
			} else {
				end = mid - 1;
			}
		}
		return (int) ans;
	}
}
