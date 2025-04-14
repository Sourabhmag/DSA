package sorting;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/inversion-of-array-1587115620/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
 */
public class CountInversions {
	static int count = 0;

	public static void merge(int arr[], int s, int mid, int e) {
		int index1 = s;
		int index2 = mid + 1;
		while (index1 <= mid && index2 <= e) {
			if (arr[index1] <= arr[index2]) {
				index1++;
			} else {
				int value = arr[index2];
				int index = index2;

				while (index > index1) {
					arr[index] = arr[index - 1];
					index--;
					count++;
				}

				arr[index1] = value;
				mid++;
				index1++;
				index2++;
			}
		}
	}

	public static void solve(int arr[], int s, int e) {
		if (s < e) {
			int mid = s + (e - s) / 2;
			solve(arr, s, mid);
			solve(arr, mid + 1, e);
			merge(arr, s, mid, e);
		}
	}

	static int inversionCount(int arr[]) {
		solve(arr, 0, arr.length - 1);
		return count;
	}
}
