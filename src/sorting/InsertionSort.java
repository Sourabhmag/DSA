package sorting;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/insertion-sort_3155179?source=youtube&campaign=love_babbar_codestudio2&utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_codestudio2
 * Video 18
 */
public class InsertionSort {
	public static void insertionSort(int n, int[] arr) {

		for (int i = 1; i < n; i++) {
			int val = arr[i];
			int j = i - 1;
			while (j >= 0 && arr[j] > val) {
				arr[j + 1] = arr[j];
				j--;
			}
			arr[j + 1] = val;
		}
	}
}
