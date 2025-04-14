package binarySearch;

import java.util.ArrayList;
import java.util.List;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/find-k-closest-elements/
 */
public class FindKClosestElements {
	public List<Integer> findClosestElements(int[] arr, int k, int x) {
		int n = arr.length;
		List<Integer> res = new ArrayList<>();
		int start = 0;
		int end = n - k;
		while (start < end) {
			int mid = start + (end - start) / 2;
			if (x - arr[mid] > arr[mid + k] - x) {
				start = mid + 1;
			} else {
				end = mid;
			}
		}
		k = start + k;
		for (int i = start; i < k; i++) {
			res.add(arr[i]);
		}
		return res;
	}
}
