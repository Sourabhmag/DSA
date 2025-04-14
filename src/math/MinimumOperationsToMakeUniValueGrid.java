package math;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/minimum-operations-to-make-a-uni-value-grid/description/
 */
public class MinimumOperationsToMakeUniValueGrid {
	public int minOperations(int[][] grid, int x) {
		int m = grid.length;
		int n = grid[0].length;
		int l = m * n;
		if (l < 2) {
			return 0;
		}
		int remainder = grid[0][0] % x;
		int arr[] = new int[l];
		int ptr = 0;

		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				if (grid[i][j] % x != remainder) {
					return -1;
				}
				arr[ptr++] = grid[i][j];
			}
		}
		Arrays.sort(arr);
		int midIndex = (l - 1) / 2;
		int mid = arr[midIndex];
		int count = 0;
		for (int i = 0; i < l; i++) {
			if (i > midIndex) {
				count += ((arr[i] - mid) / x);
			} else {
				count += (mid - arr[i]) / x;
			}
		}

		return count;
	}
}
