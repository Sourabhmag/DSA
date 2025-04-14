package binarySearch;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/single-element-in-a-sorted-array/
 */
public class SingleElementInSortedArray {
	public int singleNonDuplicate(int[] input) {
		int n = input.length;
		int start = 0;
		int end = n - 1;
		int mid = start + (end - start) / 2;
		while (start < end) {
			if (mid < n - 1 && input[mid] == input[mid + 1]) {
				if (mid % 2 == 0) {
					start = mid + 1;
				} else {
					end = mid - 1;
				}
			} else if (mid > 0 && input[mid] == input[mid - 1]) {
				if (mid % 2 == 0) {
					end = mid - 1;
				} else {
					start = mid + 1;
				}
			} else {
				return input[mid];
			}
			mid = start + (end - start) / 2;
		}
		return input[mid];
	}
}
