package sorting;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/max-chunks-to-make-sorted/
 */
public class MaxChunksToMakeSorted {
	public int maxChunksToSorted(int[] arr) {
		int n = arr.length;
		int max = Integer.MIN_VALUE;
		int count = 0;
		for (int i = 0; i < n; i++) {
			max = Math.max(arr[i], max);
			if (max == i) {
				count++;
			}
		}
		return count;
	}
}
