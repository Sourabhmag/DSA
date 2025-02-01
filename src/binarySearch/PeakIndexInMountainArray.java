package binarySearch;


/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/peak-index-in-a-mountain-array/
 * Input: arr = [0,10,5,2]
 * Output: 1
 * Note - Your task is to solve it in O(log(n)) time complexity.
 * Video 13
 */
public class PeakIndexInMountainArray {
	public int peakIndexInMountainArray(int[] arr) {
		int start = 0;
		int end = arr.length - 1;
		int mid = -1;
		while (start < end) {
			mid = start + (end - start) / 2;
			if (arr[mid] < arr[mid + 1]) {
				start = mid + 1;
			} else {
				end = mid;
			}
		}
		return start;
	}
}
