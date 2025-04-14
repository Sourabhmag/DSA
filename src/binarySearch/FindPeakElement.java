package binarySearch;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/find-peak-element/
 */
public class FindPeakElement {
	public int findPeakElement(int[] input) {
		int n = input.length;
		int start = 0;
		int end = n - 1;
		int mid = start + (end - start) / 2;

		while (start < end) {
			if (input[mid] < input[mid + 1]) {
				start = mid + 1;
			} else {
				end = mid;
			}
			mid = start + (end - start) / 2;
		}
		return mid;
	}
}
