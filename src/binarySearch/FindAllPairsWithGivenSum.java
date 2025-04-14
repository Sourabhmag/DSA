package binarySearch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/find-all-pairs-whose-sum-is-x5808/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
 */
public class FindAllPairsWithGivenSum {
	class pair {
		long first, second;

		public pair(long first, long second) {
			this.first = first;
			this.second = second;
		}
	}

	public int binarySearch(int arr[], int n, int target, boolean isLeft) {
		int start = 0;
		int end = n - 1;
		int ans = -1;
		while (start <= end) {
			int mid = start + (end - start) / 2;
			if (arr[mid] == target) {
				ans = mid;
				if (isLeft) {
					end = mid - 1;
				} else {
					start = mid + 1;
				}
			} else if (arr[mid] > target) {
				end = mid - 1;
			} else {
				start = mid + 1;
			}
		}
		return ans;
	}

	public pair[] allPairs(int target, int arr1[], int arr2[]) {
		Arrays.sort(arr1);
		Arrays.sort(arr2);

		int n1 = arr1.length;
		int n2 = arr2.length;

		ArrayList<pair> list = new ArrayList<>();

		for (int i = 0; i < n2; i++) {
			int count = 0;
			int target1 = target - arr2[i];
			int leftIndex = binarySearch(arr1, n1, target1, true);
			int rightIndex = binarySearch(arr1, n1, target1, false);

			if (leftIndex != -1 && rightIndex != -1) {
				count += (rightIndex - leftIndex + 1);
			}
			for (int j = 0; j < count; j++) {
				list.add(new pair(target1, arr2[i]));
			}
		}
		Collections.sort(list, (a, b) -> Long.compare(a.first, b.first));
		pair[] arr = new pair[list.size()];
		for (int i = 0; i < list.size(); i++) {
			arr[i] = list.get(i);
		}
		return arr;
	}
}
