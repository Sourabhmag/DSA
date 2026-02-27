package greedy;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/minimum-platforms-1587115620/1?ref=bosscoder-academy-2.ghost.io
 */
public class MinimumPlatforms {
	static int findPlatform(int arr[], int dep[]) {
		Arrays.sort(arr);
		Arrays.sort(dep);

		int plat_needed = 1, result = 1;
		int i = 1, j = 0;
		int n = arr.length;

		while (i < n && j < n) {
			if (arr[i] <= dep[j]) {
				plat_needed++;
				i++;
			} else {
				plat_needed--;
				j++;
			}
			result = Math.max(result, plat_needed);
		}
		return result;
	}
}
