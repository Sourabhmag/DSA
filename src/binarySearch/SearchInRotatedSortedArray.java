package binarySearch;

import java.util.ArrayList;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/search-in-rotated-sorted-array_1082554?source=youtube&campaign=love_babbar_codestudio2&utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_codestudio2
 * Input: 'arr' = [12, 15, 18, 2, 4] , 'k' = 2
 * Output: 3
 * Explanation:
 * 			If 'arr' = [12, 15, 18, 2, 4] and 'k' = 2, then the position at which 'k' is present in the array is 3 (0-indexed).
 * Video 14
 */
public class SearchInRotatedSortedArray {
	public static int search(ArrayList<Integer> arr, int n, int k) {
		int pivote = getPivote(arr, n, k);
		System.out.print(pivote);
		if (arr.get(pivote) == k) {
			return pivote;
		} else if (arr.get(pivote) < k && k <= arr.get(n - 1)) {
			return binarySearch(arr, pivote, n - 1, k);
		} else {
			return binarySearch(arr, 0, pivote - 1, k);
		}
	}

	public static int getPivote(ArrayList<Integer> arr, int n, int k) {
		int start = 0;
		int end = n - 1;
		while (start < end) {
			int mid = start + (end - start) / 2;
			if (arr.get(mid) >= arr.get(0)) {
				start = mid + 1;
			} else {
				end = mid;
			}
		}
		return start;
	}

	public static int binarySearch(ArrayList<Integer> arr, int start, int end, int k) {
		while (start <= end) {
			int mid = start + (end - start) / 2;
			if (arr.get(mid) == k) {
				return mid;
			} else if (arr.get(mid) > k) {
				end = mid - 1;
			} else {
				start = mid + 1;
			}
		}
		return -1;
	}
}
