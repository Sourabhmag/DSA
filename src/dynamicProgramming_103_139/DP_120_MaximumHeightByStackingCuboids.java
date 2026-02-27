package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/maximum-height-by-stacking-cuboids/
 * Video 120
 */
public class DP_120_MaximumHeightByStackingCuboids {
	public int maxHeight(int[][] cub) {
		for (int arr[] : cub) {
			Arrays.sort(arr);
		}

		Arrays.sort(cub, ((a, b) -> {
			if (a[0] == b[0]) {
				if (a[1] == b[1]) {
					return Integer.compare(a[2], b[2]);
				}
				return Integer.compare(a[1], b[1]);
			}
			return Integer.compare(a[0], b[0]);
		}));
		return lis(cub);
	}

	private int lis(int[][] cub) {
		int n = cub.length;
		int currRow[] = new int[n + 1];
		int nextRow[] = new int[n + 1];

		for (int curr = cub.length - 1; curr >= 0; curr--) {
			for (int prev = curr - 1; prev >= -1; prev--) {
				int incl = 0;
				if (prev == -1 || isSmaller(cub[curr], cub[prev])) {
					incl = cub[curr][2] + nextRow[curr + 1];
				}

				int excl = nextRow[prev + 1];
				currRow[prev + 1] = Math.max(incl, excl);
			}
			nextRow = currRow;
			currRow = new int[n + 1];
		}
		return nextRow[0];
	}

	private boolean isSmaller(int base[], int newBox[]) {
		return newBox[0] <= base[0] && newBox[1] <= base[1] && newBox[2] <= base[2];
	}
}
