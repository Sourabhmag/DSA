package binarySearch;

import java.util.ArrayList;


/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/first-and-last-position-of-an-element-in-sorted-array_1082549?source=youtube&campaign=love_babbar_codestudio2&utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_codestudio2
 * Input: 'arr' = [0,1,1,5] , 'k' = 1
 * Output: 1 2
 * Explanation:
 * 		If 'arr' = [0, 1, 1, 5] and 'k' = 1, then the first and last occurrence of 1 will be 1(0 - indexed) and 2.
 * Video 13
 */
public class FirstAndLastPositionOfAnElementInSortedArray {
	public static int[] firstAndLastPosition(ArrayList<Integer> arr, int n, int k) {
		// Write your code here.
		int first = binarySearch(arr, n, k, true);
		int last = binarySearch(arr, n, k, false);
		int result[] = { first, last };
		return result;
	}

	public static int binarySearch(ArrayList<Integer> arr, int n, int key, boolean isFirst) {
		int start = 0;
		int last = n - 1;
		int mid = start + (last - start) / 2;
		int ans = -1;
		while (start <= last) {
			mid = start + (last - start) / 2;
			if (arr.get(mid) == key) {
				ans = mid;
				if (isFirst) {
					last = mid - 1;
				} else {
					start = mid + 1;
				}
			} else if (arr.get(mid) < key) {
				start = mid + 1;
			} else {
				last = mid - 1;
			}
		}
		return ans;
	}
}
