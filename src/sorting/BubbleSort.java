package sorting;

/**
 * @author smagdum Problem -
 *         https://www.naukri.com/code360/problems/bubble-sort_980524?source=youtube&campaign=love_babbar_codestudio2&utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_codestudio2
 *         Video 17
 */
public class BubbleSort {
	public static void bubbleSort(int[] arr, int n) {
		boolean isSorted = true;
		for (int j = 0; j < n - 1; j++) {
			for (int i = 0; i < n - j - 1; i++) {
				if (arr[i] > arr[i + 1]) {
					int temp = arr[i];
					arr[i] = arr[i + 1];
					arr[i + 1] = temp;
					isSorted = false;
				}
			}
			if (isSorted) {
				break;
			}
		}
	}
}
